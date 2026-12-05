CREATE OR REPLACE PROCEDURE transfer_player(
    p_person_id     INTEGER,
    p_team_id   INTEGER,
    p_transfer_date DATE DEFAULT CURRENT_DATE
)
    LANGUAGE plpgsql
AS $$
DECLARE
    v_game_uid          BIGINT;
    v_current_acq_id    INTEGER;
    v_current_team_id   INTEGER;
    v_current_acq_date  DATE;
    v_new_acq_id        INTEGER;
BEGIN
    -- 1. Ověření existence osoby a řádkový zámek proti souběžnému přestupu
    SELECT "game_uid"
    INTO v_game_uid
    FROM "person"
    WHERE "id" = p_person_id
        FOR UPDATE;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Osoba s ID % neexistuje.', p_person_id;
    END IF;

    -- 2. Ověření, že osoba je hráč (nikoliv pouze externí manažer)
    IF v_game_uid IS NULL THEN
        RAISE EXCEPTION 'Osoba s ID % nemá vyplněné game_uid (jde o externího manažera).', p_person_id;
    END IF;

    -- 3. Ověření existence cílového týmu
    IF NOT EXISTS (SELECT 1 FROM "team" WHERE "id" = p_team_id) THEN
        RAISE EXCEPTION 'Cílový tým s ID % neexistuje.', p_team_id;
    END IF;

    -- 4. Kontrola roster locku u cílového týmu
    IF EXISTS (
        SELECT 1
        FROM "tournament_team" tt
                 JOIN "tournament" t ON t."id" = tt."tournament_id"
        WHERE tt."team_id" = p_team_id
          AND p_transfer_date BETWEEN t."start_date" AND t."end_date"
    ) THEN
        RAISE EXCEPTION 'Cílový tým (ID %) má uzavřenou soupisku kvůli probíhajícímu turnaji.', p_team_id;
    END IF;

    -- 5. Zjištění aktuální aktivní smlouvy hráče (pokud nějakou má)
    SELECT "id", "team_id", "acquisition_date"
    INTO v_current_acq_id, v_current_team_id, v_current_acq_date
    FROM "acquisition"
    WHERE "person_id" = p_person_id
      AND "acquisition_end_date" IS NULL
        FOR UPDATE;

    -- 6. Validace odchozího týmu (pokud nejde o volného hráče)
    IF FOUND THEN
        IF v_current_team_id = p_team_id THEN
            RAISE EXCEPTION 'Hráč (ID %) už v cílovém týmu (ID %) aktuálně působí.', p_person_id, p_team_id;
        END IF;

        IF p_transfer_date <= v_current_acq_date THEN
            RAISE EXCEPTION 'Datum přestupu (%) musí být pozdější než začátek stávající smlouvy (%).',
                p_transfer_date, v_current_acq_date;
        END IF;

        IF EXISTS (
            SELECT 1
            FROM "tournament_team" tt
                     JOIN "tournament" t ON t."id" = tt."tournament_id"
            WHERE tt."team_id" = v_current_team_id
              AND p_transfer_date BETWEEN t."start_date" AND t."end_date"
        ) THEN
            RAISE EXCEPTION 'Původní tým (ID %) má uzavřenou soupisku kvůli probíhajícímu turnaji.', v_current_team_id;
        END IF;

        -- 7. Ukončení dosavadní smlouvy ke dni předcházejícímu přestupu
        UPDATE "acquisition"
        SET "acquisition_end_date" = p_transfer_date - 1
        WHERE "id" = v_current_acq_id;
    END IF;

    -- 8. Výpočet nového ID (v produkci nahradit za IDENTITY / SEQUENCE) a zápis nové smlouvy
    SELECT COALESCE(MAX("id"), 0) + 1
    INTO v_new_acq_id
    FROM "acquisition";

    INSERT INTO "acquisition" ("id", "person_id", "team_id", "acquisition_date", "acquisition_end_date")
    VALUES (v_new_acq_id, p_person_id, p_team_id, p_transfer_date, NULL);
END;
$$;