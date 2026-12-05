package dao;

import config.DatabaseConnection;
import dto.RegisteredTeamDTO;
import dto.TournamentWinnerDTO;
import model.Tournament;
import model.TournamentTeam;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TournamentDAO {

    private static final String FIND_BY_ID_SQL = """
            SELECT "id", "name", "start_date", "end_date", "prizepool"
            FROM "tournament"
            WHERE "id" = ?
            """;

    private static final String REGISTER_SQL = """
            INSERT INTO "tournament_team" ("tournament_id", "team_id", "registration_date")
            VALUES (?, ?, ?)
            """;

    private static final String UNREGISTER_SQL = """
            DELETE FROM "tournament_team"
            WHERE "tournament_id" = ? AND "team_id" = ?
            """;

    private static final String FIND_REGISTERED_SQL = """
            SELECT tt."tournament_id", tt."team_id", t."name" AS "team_name",
                   tt."registration_date", p."f_name", p."s_name"
            FROM "tournament_team" tt
            JOIN "team" t ON t."id" = tt."team_id"
            JOIN "person" p ON p."id" = t."manager_id"
            WHERE tt."tournament_id" = ?
            ORDER BY tt."registration_date", t."name"
            """;

    private static final String FIND_WINNERS_SQL = """
            SELECT t."id" AS "tournament_id",
                   t."name" AS "tournament_name",
                   CASE
                       WHEN m."team1_score" > m."team2_score" THEN t1."id"
                       ELSE t2."id"
                   END AS "winner_team_id",
                   CASE
                       WHEN m."team1_score" > m."team2_score" THEN t1."name"
                       ELSE t2."name"
                   END AS "winner_team_name",
                   t."prizepool",
                   CASE
                       WHEN m."team1_score" > m."team2_score" THEN m."team1_score"
                       ELSE m."team2_score"
                   END AS "winner_score",
                   CASE
                       WHEN m."team1_score" > m."team2_score" THEN m."team2_score"
                       ELSE m."team1_score"
                   END AS "loser_score"
            FROM "tournament" t
            JOIN "match" m ON m."tournament_id" = t."id"
            JOIN "phase" r ON r."id" = m."phase_id"
            JOIN "team" t1 ON t1."id" = m."team1_id"
            JOIN "team" t2 ON t2."id" = m."team2_id"
            WHERE r."phase_order" = 1
              AND m."team1_score" IS NOT NULL
              AND m."team2_score" IS NOT NULL
              AND m."team1_score" <> m."team2_score"
            ORDER BY t."start_date"
            """;

    public Optional<Tournament> findById(int id) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BY_ID_SQL)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return Optional.empty();
                }
                return Optional.of(new Tournament(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getObject("start_date", LocalDate.class),
                        resultSet.getObject("end_date", LocalDate.class),
                        resultSet.getObject("prizepool", Integer.class)
                ));
            }
        }
    }

    public int registerTeam(TournamentTeam registration) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(REGISTER_SQL)) {
            statement.setInt(1, registration.getTournamentId());
            statement.setInt(2, registration.getTeamId());
            statement.setObject(3, registration.getRegistrationDate());
            return statement.executeUpdate();
        }
    }

    public int unregisterTeam(int tournamentId, int teamId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UNREGISTER_SQL)) {
            statement.setInt(1, tournamentId);
            statement.setInt(2, teamId);
            return statement.executeUpdate();
        }
    }

    public List<RegisteredTeamDTO> findRegisteredTeams(int tournamentId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_REGISTERED_SQL)) {
            statement.setInt(1, tournamentId);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<RegisteredTeamDTO> teams = new ArrayList<>();
                while (resultSet.next()) {
                    teams.add(new RegisteredTeamDTO(
                            resultSet.getInt("tournament_id"),
                            resultSet.getInt("team_id"),
                            resultSet.getString("team_name"),
                            resultSet.getObject("registration_date", LocalDate.class),
                            resultSet.getString("f_name"),
                            resultSet.getString("s_name")
                    ));
                }
                return teams;
            }
        }
    }

    public List<TournamentWinnerDTO> findWinners() throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_WINNERS_SQL);
             ResultSet resultSet = statement.executeQuery()) {
            List<TournamentWinnerDTO> winners = new ArrayList<>();
            while (resultSet.next()) {
                winners.add(new TournamentWinnerDTO(
                        resultSet.getInt("tournament_id"),
                        resultSet.getString("tournament_name"),
                        resultSet.getInt("winner_team_id"),
                        resultSet.getString("winner_team_name"),
                        resultSet.getObject("prizepool", Integer.class),
                        resultSet.getInt("winner_score"),
                        resultSet.getInt("loser_score")
                ));
            }
            return winners;
        }
    }
}
