BEGIN;

-- Volitelné vyčištění tabulek před opětovným spuštěním skriptu:
-- TRUNCATE TABLE "match", "tournament_team", "acquisition", "team", "person", "country", "phase", "tournament" CASCADE;

-- ============================================================================
-- 1. ČÍSELNÍK STÁTŮ (country)
-- (JPN a NOR záměrně nemají žádného hráče pro testování vnějších spojení)
-- ============================================================================
INSERT INTO "country" ("alpha_code", "name") VALUES
('CZE', 'Czechia'),
('SVK', 'Slovakia'),
('USA', 'United States'),
('CAN', 'Canada'),
('GBR', 'United Kingdom'),
('FRA', 'France'),
('ESP', 'Spain'),
('DEU', 'Germany'),
('SWE', 'Sweden'),
('POL', 'Poland'),
('AUS', 'Australia'),
('BRA', 'Brazil'),
('KOR', 'South Korea'),
('JPN', 'Japan'),
('NOR', 'Norway');

-- ============================================================================
-- 2. FÁZE TURNAJE (phase)
-- (phase_order: 1 = nejvyšší fáze / finále, vyšší číslo = nižší kolo pavouka)
-- ============================================================================
INSERT INTO "phase" ("id", "name", "phase_order") VALUES
(1, 'Final', 1),
(2, 'Semifinal', 2),
(3, 'Quarterfinal', 3),
(4, 'Round of 16', 4),
(5, 'Round of 32', 5);

-- ============================================================================
-- 3. OSOBY: MANAŽEŘI A HRÁČI (person)
-- ============================================================================
INSERT INTO "person" ("id", "game_uid", "nickname", "f_name", "s_name", "email", "birth_date", "nationality") VALUES
-- Externí manažeři (game_uid a nickname jsou NULL)
(1,  NULL, NULL, 'Hector', 'Rodriguez', 'hecz@opticgaming.com', '1980-02-12', 'USA'),      -- Řídí 2 týmy (ID 1 a 11)
(2,  NULL, NULL, 'James', 'Crowder', 'crowder@atlantafaze.com', '1994-05-19', 'USA'),      -- Řídí tým 2
(3,  NULL, NULL, 'Adamou', 'Adam', 'adamou@torontoultra.gg', '1991-11-04', 'CAN'),         -- Řídí tým 3
(4,  NULL, NULL, 'Viktor', 'Kovář', 'viktor.kovar@esport.cz', '1989-07-23', 'CZE'),        -- Řídí 2 týmy (ID 9 a 10)
(5,  NULL, NULL, 'Matthew', 'Haag', 'nadeshot@100thieves.com', '1992-08-03', 'USA'),       -- Řídí tým 5
(6,  NULL, NULL, 'Lukáš', 'Novák', 'lukas.novak@progaming.sk', '1990-03-15', 'SVK'),       -- Manažer bez přiřazeného týmu

-- Tým 1: OpTic Texas (Manažer: 1)
(7,  781002345101, 'Shotzzy', 'Anthony', 'Cuevas-Castro', 'shotzzy@optic.gg', '2001-07-04', 'USA'),
(8,  781002345102, 'Dashy', 'Brandon', 'Otell', 'dashy@optic.gg', '1999-04-19', 'CAN'),
(9,  781002345103, 'Kenny', 'Kenneth', 'Williams', 'kenny@optic.gg', '1999-09-21', 'USA'),
(10, 781002345104, 'Pred', 'Amer', 'Zulbeari', 'pred@optic.gg', '2001-09-12', 'AUS'),

-- Tým 2: Atlanta FaZe (Manažer: 2)
(11, 781002345201, 'Simp', 'Chris', 'Lehr', 'simp@faze.gg', '2001-02-06', 'USA'),
(12, 781002345202, 'aBeZy', 'Tyler', 'Pharris', 'abezy@faze.gg', '1999-11-03', 'USA'),
(13, 781002345203, 'Cellium', 'McArthur', 'Jovel', 'cellium@faze.gg', '2000-12-23', 'USA'),
(14, 781002345204, 'Drazah', 'Zack', 'Jordan', 'drazah@faze.gg', '2001-05-29', 'USA'),

-- Tým 3: Toronto Ultra (Manažer: 3)
(15, 781002345301, 'CleanX', 'Tobias', 'Juul Jønsson', 'cleanx@ultra.gg', '2000-02-14', 'SWE'),
(16, 781002345302, 'Insight', 'Jamie', 'Craven', 'insight@ultra.gg', '2000-04-28', 'GBR'),
(17, 781002345303, 'Scrap', 'Thomas', 'Ernst', 'scrap@ultra.gg', '2002-06-11', 'USA'),
(18, 781002345304, 'Envoy', 'Dylan', 'Hannon', 'envoy@ultra.gg', '1999-12-05', 'USA'),

-- Tým 4: New York Subliners (Hrající kapitán/manažer: 19)
(19, 781002345401, 'HyDra', 'Paco', 'Rusiewiez', 'hydra@subliners.gg', '2001-12-09', 'FRA'),
(20, 781002345402, 'KiSMET', 'Matthew', 'Tinsley', 'kismet@subliners.gg', '1999-08-18', 'USA'),
(21, 781002345403, 'Skyz', 'Cesar', 'Bueno', 'skyz@subliners.gg', '2000-03-22', 'USA'),
(22, 781002345404, 'Sib', 'Daunte', 'Gray', 'sib@subliners.gg', '2002-01-30', 'USA'),

-- Tým 5: Los Angeles Thieves (Manažer: 5)
(23, 781002345501, 'Ghosty', 'Daniel', 'Rothe', 'ghosty@lathieves.gg', '2001-10-14', 'USA'),
(24, 781002345502, 'JoeDeceives', 'Joseph', 'Romero', 'joe@lathieves.gg', '2003-04-02', 'USA'),
(25, 781002345503, 'Kremp', 'Kyle', 'Haworth', 'kremp@lathieves.gg', '2002-07-19', 'USA'),
(26, 781002345504, 'Nastie', 'Byron', 'Plumridge', 'nastie@lathieves.gg', '2000-11-27', 'GBR'),

-- Tým 6: Miami Heretics (Hrající kapitán/manažer: 27)
(27, 781002345601, 'MetTalZ', 'Adrian', 'Serrano', 'mettalz@heretics.es', '2000-05-08', 'ESP'),
(28, 781002345602, 'Lucky', 'Alejandro', 'López', 'lucky@heretics.es', '1998-09-14', 'ESP'),
(29, 781002345603, 'Vikul', 'Javier', 'Milagro', 'vikul@heretics.es', '2001-03-03', 'ESP'),
(30, 781002345604, 'ReeaL', 'José', 'Castillo', 'reeal@heretics.es', '2003-08-25', 'ESP'),

-- Tým 7: Boston Breach (Hrající kapitán/manažer: 31)
(31, 781002345701, 'SlasheR', 'Austin', 'Liddicoat', 'slasher@breach.gg', '1994-09-08', 'USA'),
(32, 781002345702, 'Priestahh', 'Preston', 'Greiner', 'priestahh@breach.gg', '1998-06-23', 'USA'),
(33, 781002345703, 'Snoopy', 'Eric', 'Pérez', 'snoopy@breach.gg', '2004-01-12', 'USA'),
(34, 781002345704, 'Beans', 'Ben', 'McMellon', 'beans@breach.gg', '2000-09-30', 'GBR'),

-- Tým 8: Paris Gentle Mates (Hrající kapitán/manažer: 35)
(35, 781002345801, 'Breszy', 'Paul', 'Breszynski', 'breszy@gentlemates.fr', '1999-07-11', 'FRA'),
(36, 781002345802, 'Lynz', 'Thomas', 'Gregorio', 'lynz@gentlemates.fr', '2003-02-17', 'FRA'),
(37, 781002345803, 'Cobra', 'Kévin', 'Barbe', 'cobra@gentlemates.fr', '2001-06-05', 'FRA'),
(38, 781002345804, 'Abuzah', 'Jordan', 'François', 'abuzah@gentlemates.fr', '2000-10-21', 'DEU'),

-- Tým 9: Ostrava Ravens (Manažer: 4)
(39, 781002345901, 'VortexCZ', 'Tomáš', 'Dvořák', 'tomas.dvorak@ravens.cz', '2004-04-12', 'CZE'),
(40, 781002345902, 'Blazej', 'Jakub', 'Blažek', 'jakub.blazek@ravens.cz', '2005-01-29', 'CZE'),
(41, 781002345903, 'MoravaKing', 'Ondřej', 'Šimek', 'ondrej.simek@ravens.cz', '2003-09-15', 'CZE'),
(42, 781002345904, 'Silesian', 'Marek', 'Polák', 'marek.polak@ravens.cz', '2004-11-08', 'POL'),

-- Tým 10: Prague Lions (Manažer: 4)
(43, 781002346001, 'Bohemia', 'Filip', 'Král', 'filip.kral@lions.cz', '2002-05-20', 'CZE'),
(44, 781002346002, 'Vltava', 'Matěj', 'Černý', 'matej.cerny@lions.cz', '2003-08-14', 'CZE'),
(45, 781002346003, 'FalconSK', 'Martin', 'Kováč', 'martin.kovac@lions.cz', '2001-12-01', 'SVK'),
(46, 781002346004, 'ShadowCZ', 'David', 'Veselý', 'david.vesely@lions.cz', '2004-02-19', 'CZE'),

-- Tým 11: Berlin Legion (Manažer: 1)
(47, 781002346101, 'Panzer', 'Lukas', 'Weber', 'lukas.weber@legion.de', '2000-03-10', 'DEU'),
(48, 781002346102, 'BlitzDE', 'Maximilian', 'Bauer', 'max.bauer@legion.de', '2001-07-22', 'DEU'),
(49, 781002346103, 'Husarz', 'Piotr', 'Kowalski', 'piotr.kowalski@legion.de', '2002-10-05', 'POL'),
(50, 781002346104, 'Nordic', 'Erik', 'Lindqvist', 'erik.lindqvist@legion.de', '2001-01-18', 'SWE'),

-- Tým 12: Bratislava Wolves (Hrající kapitán/manažer: 51) - Tým bez účasti v turnajích
(51, 781002346201, 'Tatran', 'Michal', 'Horváth', 'michal.horvath@wolves.sk', '2002-06-30', 'SVK'),
(52, 781002346202, 'Dunaj', 'Peter', 'Varga', 'peter.varga@wolves.sk', '2003-04-11', 'SVK'),
(53, 781002346203, 'Nitran', 'Ján', 'Tóth', 'jan.toth@wolves.sk', '2004-09-25', 'SVK'),
(54, 781002346204, 'Kriváň', 'Marek', 'Baláž', 'marek.balaz@wolves.sk', '2003-11-17', 'SVK'),

-- Volní hráči / veteráni bez aktuálního týmu
(55, 781002349901, 'Scump', 'Seth', 'Abner', 'scump@retired.gg', '1995-06-30', 'USA'),
(56, 781002349902, 'FreeAgentKR', 'Min-su', 'Kim', 'minsu.kim@esport.kr', '2005-05-05', 'KOR'),
(57, 781002349903, 'SambaBR', 'Lucas', 'Silva', 'lucas.silva@esport.br', '2004-08-12', 'BRA');

-- ============================================================================
-- 4. TÝMY (team)
-- ============================================================================
INSERT INTO "team" ("id", "name", "manager_id") VALUES
(1,  'OpTic Texas', 1),
(2,  'Atlanta FaZe', 2),
(3,  'Toronto Ultra', 3),
(4,  'New York Subliners', 19),
(5,  'Los Angeles Thieves', 5),
(6,  'Miami Heretics', 27),
(7,  'Boston Breach', 31),
(8,  'Paris Gentle Mates', 35),
(9,  'Ostrava Ravens', 4),
(10, 'Prague Lions', 4),
(11, 'Berlin Legion', 1),
(12, 'Bratislava Wolves', 51);

-- ============================================================================
-- 5. SMLOUVY A PŘESTUPY HRÁČŮ (acquisition)
-- ============================================================================
INSERT INTO "acquisition" ("id", "person_id", "team_id", "acquisition_date", "acquisition_end_date") VALUES
-- Historické ukončené smlouvy (přestupy mezi týmy a ukončené kariéry)
(1,  55, 1,  '2021-01-01', '2024-06-30'), -- Scump ukončil kariéru v OpTic
(2,  14, 5,  '2022-09-01', '2024-08-15'), -- Drazah hrál dříve za LA Thieves (před přestupem do FaZe)
(3,  18, 5,  '2022-09-01', '2024-08-20'), -- Envoy hrál dříve za LA Thieves (před přestupem do Ultra)
(4,  39, 10, '2024-01-10', '2025-06-30'), -- VortexCZ začínal v Prague Lions (před přestupem do Ostrava Ravens)
(5,  42, 11, '2024-03-01', '2025-08-31'), -- Silesian hrál v Berlin Legion (před přestupem do Ostrava Ravens)
(6,  57, 6,  '2025-01-01', '2025-12-31'), -- SambaBR hostoval v Miami Heretics

-- Aktivní soupiska Týmu 1 (OpTic Texas)
(7,  7,  1,  '2023-09-01', NULL),
(8,  8,  1,  '2022-01-15', NULL),
(9,  9,  1,  '2024-09-01', NULL),
(10, 10, 1,  '2024-09-01', NULL),

-- Aktivní soupiska Týmu 2 (Atlanta FaZe)
(11, 11, 2,  '2021-10-01', NULL),
(12, 12, 2,  '2021-10-01', NULL),
(13, 13, 2,  '2021-10-01', NULL),
(14, 14, 2,  '2024-08-16', NULL),

-- Aktivní soupiska Týmu 3 (Toronto Ultra)
(15, 15, 3,  '2022-05-01', NULL),
(16, 16, 3,  '2022-05-01', NULL),
(17, 17, 3,  '2023-01-10', NULL),
(18, 18, 3,  '2024-08-21', NULL),

-- Aktivní soupiska Týmu 4 (New York Subliners)
(19, 19, 4,  '2022-08-01', NULL),
(20, 20, 4,  '2023-02-01', NULL),
(21, 21, 4,  '2023-02-01', NULL),
(22, 22, 4,  '2024-09-10', NULL),

-- Aktivní soupiska Týmu 5 (Los Angeles Thieves)
(23, 23, 5,  '2024-09-01', NULL),
(24, 24, 5,  '2024-09-01', NULL),
(25, 25, 5,  '2025-01-15', NULL),
(26, 26, 5,  '2025-01-15', NULL),

-- Aktivní soupiska Týmu 6 (Miami Heretics)
(27, 27, 6,  '2024-01-01', NULL),
(28, 28, 6,  '2024-01-01', NULL),
(29, 29, 6,  '2024-01-01', NULL),
(30, 30, 6,  '2025-01-01', NULL),

-- Aktivní soupiska Týmu 7 (Boston Breach)
(31, 31, 7,  '2024-02-01', NULL),
(32, 32, 7,  '2024-02-01', NULL),
(33, 33, 7,  '2024-06-01', NULL),
(34, 34, 7,  '2025-01-10', NULL),

-- Aktivní soupiska Týmu 8 (Paris Gentle Mates)
(35, 35, 8,  '2025-01-01', NULL),
(36, 36, 8,  '2025-01-01', NULL),
(37, 37, 8,  '2025-01-01', NULL),
(38, 38, 8,  '2025-01-01', NULL),

-- Aktivní soupiska Týmu 9 (Ostrava Ravens)
(39, 39, 9,  '2025-07-01', NULL),
(40, 40, 9,  '2025-01-15', NULL),
(41, 41, 9,  '2025-01-15', NULL),
(42, 42, 9,  '2025-09-01', NULL),

-- Aktivní soupiska Týmu 10 (Prague Lions)
(43, 43, 10, '2024-05-01', NULL),
(44, 44, 10, '2024-05-01', NULL),
(45, 45, 10, '2025-02-01', NULL),
(46, 46, 10, '2025-07-01', NULL),

-- Aktivní soupiska Týmu 11 (Berlin Legion)
(47, 47, 11, '2024-10-01', NULL),
(48, 48, 11, '2024-10-01', NULL),
(49, 49, 11, '2025-01-01', NULL),
(50, 50, 11, '2025-09-01', NULL),

-- Aktivní soupiska Týmu 12 (Bratislava Wolves)
(51, 51, 12, '2025-03-01', NULL),
(52, 52, 12, '2025-03-01', NULL),
(53, 53, 12, '2025-03-01', NULL),
(54, 54, 12, '2025-03-01', NULL);

-- ============================================================================
-- 6. TURNAJE (tournament)
-- ============================================================================
INSERT INTO "tournament" ("id", "name", "start_date", "end_date", "prizepool") VALUES
-- Již proběhlé turnaje
(1, 'CDL Major I Madrid 2026',          '2026-01-22', '2026-01-25', 500000),
(2, 'Central Europe CoD Cup 2026',      '2026-05-15', '2026-05-17', 50000),
(3, 'Call of Duty Championship 2026',   '2026-08-13', '2026-08-16', 2000000),
-- Právě probíhající turnaj (listopad 2026 - prosinec 2026)
(4, 'Ostrava Winter Invitational 2026', '2026-11-13', '2026-12-13', 100000),
-- Budoucí turnaje
(5, 'CDL Kickoff Classic 2027',         '2027-01-15', '2027-01-17', 250000),
(6, 'European Summer Masters 2027',     '2027-06-04', '2027-06-06', 150000);

-- ============================================================================
-- 7. REGISTRACE TÝMŮ DO TURNAJŮ (tournament_team)
-- ============================================================================
INSERT INTO "tournament_team" ("tournament_id", "team_id", "registration_date") VALUES
-- Turnaj 1: CDL Major I Madrid 2026 (8 týmů: 1..8)
(1, 1, '2025-12-10'), (1, 2, '2025-12-10'), (1, 3, '2025-12-11'), (1, 4, '2025-12-12'),
(1, 5, '2025-12-14'), (1, 6, '2025-12-15'), (1, 7, '2025-12-18'), (1, 8, '2025-12-20'),

-- Turnaj 2: Central Europe CoD Cup 2026 (7 týmů: 4, 6, 7, 8, 9, 10, 11 -> lichý počet, 1 volný los)
(2, 4, '2026-04-01'), (2, 6, '2026-04-02'), (2, 7, '2026-04-05'), (2, 8, '2026-04-06'),
(2, 9, '2026-04-01'), (2, 10, '2026-04-03'), (2, 11, '2026-04-08'),

-- Turnaj 3: Call of Duty Championship 2026 (8 týmů: 1, 2, 3, 4, 5, 6, 8, 9)
(3, 1, '2026-07-01'), (3, 2, '2026-07-01'), (3, 3, '2026-07-02'), (3, 4, '2026-07-02'),
(3, 5, '2026-07-05'), (3, 6, '2026-07-08'), (3, 8, '2026-07-10'), (3, 9, '2026-07-12'),

-- Turnaj 4: Ostrava Winter Invitational 2026 (Právě probíhá - 8 týmů: 1, 2, 3, 4, 8, 9, 10, 11)
(4, 1, '2026-10-05'), (4, 2, '2026-10-06'), (4, 3, '2026-10-08'), (4, 4, '2026-10-10'),
(4, 8, '2026-10-12'), (4, 9, '2026-10-01'), (4, 10, '2026-10-02'), (4, 11, '2026-10-15'),

-- Turnaj 5: CDL Kickoff Classic 2027 (Budoucí, uzavřená registrace 8 týmů: 1..8)
(5, 1, '2026-11-01'), (5, 2, '2026-11-01'), (5, 3, '2026-11-02'), (5, 4, '2026-11-03'),
(5, 5, '2026-11-05'), (5, 6, '2026-11-06'), (5, 7, '2026-11-08'), (5, 8, '2026-11-10'),

-- Turnaj 6: European Summer Masters 2027 (Budoucí, zatím přihlášeny jen 4 týmy)
(6, 6, '2026-11-10'), (6, 8, '2026-11-11'), (6, 9, '2026-11-12'), (6, 10, '2026-11-12');

-- ============================================================================
-- 8. ZÁPASY (match)
-- ============================================================================
INSERT INTO "match" ("id", "tournament_id", "phase_id", "team1_id", "team2_id", "team1_score", "team2_score", "date_time") VALUES
-- ----------------------------------------------------------------------------
-- TURNAJ 1: CDL Major I Madrid 2026 (Ukončený - Vítěz: OpTic Texas)
-- ----------------------------------------------------------------------------
-- Čtvrtfinále (phase_id = 3)
(1,  1, 3, 1, 8, 3, 0, '2026-01-23 15:00:00+01'),
(2,  1, 3, 4, 5, 3, 2, '2026-01-23 17:00:00+01'),
(3,  1, 3, 2, 7, 3, 1, '2026-01-23 19:00:00+01'),
(4,  1, 3, 3, 6, 3, 2, '2026-01-23 21:00:00+01'),
-- Semifinále (phase_id = 2)
(5,  1, 2, 1, 4, 3, 1, '2026-01-24 17:00:00+01'),
(6,  1, 2, 2, 3, 3, 2, '2026-01-24 19:30:00+01'),
-- Finále (phase_id = 1, Best-of-7)
(7,  1, 1, 1, 2, 4, 2, '2026-01-25 19:00:00+01'),

-- ----------------------------------------------------------------------------
-- TURNAJ 2: Central Europe CoD Cup 2026 (Ukončený - 7 týmů, Vítěz: Ostrava Ravens)
-- Ukázka neúplného pavouka: Ostrava Ravens (ID 9) měl v QF volný los (bye).
-- New York Subliners (ID 4) odehráli 3 zápasy se součtem skóre 3+3+3 = 9.
-- Ostrava Ravens (ID 9) odehráli jen 2 zápasy se součtem skóre 3+4 = 7, ale vyhráli finále!
-- ----------------------------------------------------------------------------
-- Čtvrtfinále (phase_id = 3) - pouze 3 zápasy, tým 9 postoupil přímo
(8,  2, 3, 6,  11, 3, 1, '2026-05-15 16:00:00+02'),
(9,  2, 3, 10, 7,  3, 2, '2026-05-15 18:00:00+02'),
(10, 2, 3, 4,  8,  3, 0, '2026-05-15 20:00:00+02'),
-- Semifinále (phase_id = 2)
(11, 2, 2, 9,  6,  3, 2, '2026-05-16 17:00:00+02'),
(12, 2, 2, 10, 4,  1, 3, '2026-05-16 19:30:00+02'),
-- Finále (phase_id = 1, Best-of-7)
(13, 2, 1, 9,  4,  4, 3, '2026-05-17 18:00:00+02'),

-- ----------------------------------------------------------------------------
-- TURNAJ 3: Call of Duty Championship 2026 (Ukončený - Vítěz: Atlanta FaZe)
-- ----------------------------------------------------------------------------
-- Čtvrtfinále (phase_id = 3)
(14, 3, 3, 1, 9, 3, 1, '2026-08-14 18:00:00+02'),
(15, 3, 3, 4, 5, 2, 3, '2026-08-14 20:00:00+02'),
(16, 3, 3, 2, 8, 3, 0, '2026-08-14 22:00:00+02'),
(17, 3, 3, 3, 6, 3, 1, '2026-08-15 00:00:00+02'),
-- Semifinále (phase_id = 2)
(18, 3, 2, 1, 5, 2, 3, '2026-08-15 19:00:00+02'),
(19, 3, 2, 2, 3, 3, 1, '2026-08-15 21:30:00+02'),
-- Finále (phase_id = 1, Best-of-7)
(20, 3, 1, 5, 2, 1, 4, '2026-08-16 21:00:00+02'),

-- ----------------------------------------------------------------------------
-- TURNAJ 4: Ostrava Winter Invitational 2026 (PRÁVĚ PROBÍHÁ: 13.–15. 11. 2026)
-- ----------------------------------------------------------------------------
-- Čtvrtfinále (phase_id = 3, odehráno včera 13. 11.)
(21, 4, 3, 9, 11, 3, 1, '2026-11-13 14:00:00+01'),
(22, 4, 3, 1, 10, 3, 0, '2026-11-13 16:00:00+01'),
(23, 4, 3, 2, 8,  3, 2, '2026-11-13 18:00:00+01'),
(24, 4, 3, 3, 4,  1, 3, '2026-11-13 20:00:00+01'),
-- Semifinále (phase_id = 2, dnes 14. 11. - první dohráno, druhé se teprve hraje)
(25, 4, 2, 9, 1,  3, 2, '2026-11-14 14:00:00+01'),
(26, 4, 2, 2, 4,  NULL, NULL, '2026-11-14 19:00:00+01'),
-- Finále (phase_id = 1, zítra 15. 11. - Ostrava Ravens čeká na vítěze zápasu č. 26)
(27, 4, 1, 9, NULL, NULL, NULL, '2026-11-15 18:00:00+01'),

-- ----------------------------------------------------------------------------
-- TURNAJ 5: CDL Kickoff Classic 2027 (BUDOUCÍ: 15.–17. 1. 2027)
-- Čtvrtfinále jsou rozlosována, semifinále a finále mají předpřipravené sloty
-- ----------------------------------------------------------------------------
-- Čtvrtfinále (phase_id = 3)
(28, 5, 3, 1, 7, NULL, NULL, '2027-01-15 16:00:00+01'),
(29, 5, 3, 3, 5, NULL, NULL, '2027-01-15 18:00:00+01'),
(30, 5, 3, 2, 8, NULL, NULL, '2027-01-15 20:00:00+01'),
(31, 5, 3, 4, 6, NULL, NULL, '2027-01-15 22:00:00+01'),
-- Semifinále (phase_id = 2)
(32, 5, 2, NULL, NULL, NULL, NULL, '2027-01-16 18:00:00+01'),
(33, 5, 2, NULL, NULL, NULL, NULL, '2027-01-16 20:30:00+01'),
-- Finále (phase_id = 1)
(34, 5, 1, NULL, NULL, NULL, NULL, '2027-01-17 20:00:00+01');

COMMIT;