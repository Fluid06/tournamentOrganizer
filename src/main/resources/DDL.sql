CREATE TABLE "tournament" (
  "id" integer PRIMARY KEY,
  "name" varchar(255) NOT NULL,
  "start_date" date,
  "end_date" date,
  "prizepool" integer,
  CONSTRAINT "chk_tournament_dates" CHECK (end_date >= start_date)
);

CREATE TABLE "match" (
  "id" integer PRIMARY KEY,
  "tournament_id" integer NOT NULL,
  "phase_id" integer NOT NULL,
  "team1_id" integer,
  "team2_id" integer,
  "team1_score" integer,
  "team2_score" integer,
  "date_time" timestamptz,
  CONSTRAINT "chk_distinct_teams" CHECK (match.team1_id <> match.team2_id)
);

CREATE TABLE "phase" (
  "id" integer PRIMARY KEY,
  "name" varchar(100) UNIQUE NOT NULL,
  "phase_order" integer UNIQUE NOT NULL
);

CREATE TABLE "team" (
  "id" integer PRIMARY KEY,
  "name" varchar(255) UNIQUE NOT NULL,
  "manager_id" integer NOT NULL
);

CREATE TABLE "person" (
  "id" integer PRIMARY KEY,
  "game_uid" bigint UNIQUE,
  "nickname" varchar(255),
  "f_name" varchar(255),
  "s_name" varchar(255),
  "email" varchar(255) UNIQUE NOT NULL,
  "birth_date" date NOT NULL,
  "nationality" varchar(3) NOT NULL
);

CREATE TABLE "country" (
  "alpha_code" varchar(3) PRIMARY KEY,
  "name" varchar(255) UNIQUE NOT NULL
);

CREATE TABLE "acquisition" (
  "id" integer PRIMARY KEY,
  "person_id" integer NOT NULL,
  "team_id" integer NOT NULL,
  "acquisition_date" date NOT NULL,
  "acquisition_end_date" date,
  CONSTRAINT "chk_acquisition_dates" CHECK (acquisition_end_date >= acquisition_date)
);

CREATE TABLE "tournament_team" (
  "tournament_id" integer NOT NULL,
  "team_id" integer NOT NULL,
  "registration_date" date NOT NULL,
  PRIMARY KEY ("tournament_id", "team_id")
);

ALTER TABLE "match" ADD FOREIGN KEY ("tournament_id") REFERENCES "tournament" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "match" ADD FOREIGN KEY ("phase_id") REFERENCES "phase" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "team" ADD FOREIGN KEY ("manager_id") REFERENCES "person" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "person" ADD FOREIGN KEY ("nationality") REFERENCES "country" ("alpha_code") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "acquisition" ADD FOREIGN KEY ("person_id") REFERENCES "person" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "acquisition" ADD FOREIGN KEY ("team_id") REFERENCES "team" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "tournament_team" ADD FOREIGN KEY ("tournament_id") REFERENCES "tournament" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "tournament_team" ADD FOREIGN KEY ("team_id") REFERENCES "team" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "match" ADD FOREIGN KEY ("tournament_id", "team1_id") REFERENCES "tournament_team" ("tournament_id", "team_id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "match" ADD FOREIGN KEY ("tournament_id", "team2_id") REFERENCES "tournament_team" ("tournament_id", "team_id") DEFERRABLE INITIALLY IMMEDIATE;
