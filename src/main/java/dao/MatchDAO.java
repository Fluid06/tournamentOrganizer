package dao;

import config.DatabaseConnection;
import dto.MatchDetailDTO;
import model.Match;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public class MatchDAO {

    private static final String INSERT_SQL = """
            INSERT INTO "match" ("id", "tournament_id", "phase_id", "team1_id", "team2_id",
                                 "team1_score", "team2_score", "date_time")
            VALUES (?, ?, ?, ?, ?, NULL, NULL, ?)
            """;

    private static final String FIND_BY_TOURNAMENT_SQL = """
            SELECT m."id", r."name" AS "phase_name", t1."name" AS "team1",
                   t2."name" AS "team2",
                   m."team1_score", m."team2_score", m."date_time"
            FROM "match" m
            JOIN "phase" r ON r."id" = m."phase_id"
            LEFT JOIN "team" t1 ON t1."id" = m."team1_id"
            LEFT JOIN "team" t2 ON t2."id" = m."team2_id"
            WHERE m."tournament_id" = ?
            ORDER BY r."phase_order" DESC, m."date_time" ASC
            """;

    private static final String UPDATE_SQL = """
            UPDATE "match"
            SET "team1_score" = ?,
                "team2_score" = ?
            WHERE "id" = ?
            """;

    private static final String DELETE_SQL = """
            DELETE FROM "match"
            WHERE "id" = ?
            """;

    private static final String NEXT_ID_SQL = """
            SELECT COALESCE(MAX("id"), 0) + 1
            FROM "match"
            """;

    public int nextId() throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(NEXT_ID_SQL);
             ResultSet resultSet = statement.executeQuery()) {
            resultSet.next();
            return resultSet.getInt(1);
        }
    }

    public int create(Match match) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_SQL)) {
            statement.setInt(1, match.getId());
            statement.setInt(2, match.getTournamentId());
            statement.setInt(3, match.getPhaseId());
            statement.setObject(4, match.getTeam1Id(), Types.INTEGER);
            statement.setObject(5, match.getTeam2Id(), Types.INTEGER);

            if (match.getDateTime() == null) {
                statement.setNull(6, Types.TIMESTAMP_WITH_TIMEZONE);
            } else {
                statement.setObject(6, match.getDateTime());
            }

            return statement.executeUpdate();
        }
    }

    public List<MatchDetailDTO> findByTournament(int tournamentId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BY_TOURNAMENT_SQL)) {
            statement.setInt(1, tournamentId);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<MatchDetailDTO> matches = new ArrayList<>();
                while (resultSet.next()) {
                    matches.add(new MatchDetailDTO(
                            resultSet.getInt("id"),
                            resultSet.getString("phase_name"),
                            resultSet.getString("team1"),
                            resultSet.getString("team2"),
                            resultSet.getObject("team1_score", Integer.class),
                            resultSet.getObject("team2_score", Integer.class),
                            resultSet.getObject("date_time", OffsetDateTime.class)
                    ));
                }
                return matches;
            }
        }
    }

    public int updateScores(int id, Integer team1Score, Integer team2Score) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_SQL)) {
            statement.setObject(1, team1Score, Types.INTEGER);
            statement.setObject(2, team2Score, Types.INTEGER);
            statement.setInt(3, id);
            return statement.executeUpdate();
        }
    }

    public int delete(int id) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_SQL)) {
            statement.setInt(1, id);
            return statement.executeUpdate();
        }
    }
}
