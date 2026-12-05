package dao;

import config.DatabaseConnection;
import dto.TeamWithManagerDTO;
import model.Team;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class TeamDAO {

    private static final String INSERT_SQL = """
            INSERT INTO "team" ("id", "name", "manager_id")
            VALUES (?, ?, ?)
            """;

    private static final String FIND_WITH_MANAGER_SQL = """
            SELECT t."id", t."name" AS "team_name", p."f_name", p."s_name",
                   p."nickname", p."email" AS "manager_email"
            FROM "team" t
            JOIN "person" p ON p."id" = t."manager_id"
            WHERE t."id" = ?
            """;

    private static final String UPDATE_SQL = """
            UPDATE "team"
            SET "name" = ?,
                "manager_id" = ?
            WHERE "id" = ?
            """;

    private static final String DELETE_SQL = """
            DELETE FROM "team"
            WHERE "id" = ?
            """;

    private static final String NEXT_ID_SQL = """
            SELECT COALESCE(MAX("id"), 0) + 1
            FROM "team"
            """;

    public int nextId() throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(NEXT_ID_SQL);
             ResultSet resultSet = statement.executeQuery()) {
            resultSet.next();
            return resultSet.getInt(1);
        }
    }

    public int create(Team team) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_SQL)) {
            statement.setInt(1, team.getId());
            statement.setString(2, team.getName());
            statement.setInt(3, team.getManagerId());
            return statement.executeUpdate();
        }
    }

    public Optional<TeamWithManagerDTO> findWithManager(int id) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_WITH_MANAGER_SQL)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return Optional.empty();
                }
                return Optional.of(new TeamWithManagerDTO(
                        resultSet.getInt("id"),
                        resultSet.getString("team_name"),
                        resultSet.getString("f_name"),
                        resultSet.getString("s_name"),
                        resultSet.getString("nickname"),
                        resultSet.getString("manager_email")
                ));
            }
        }
    }

    public int update(int id, String name, int managerId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_SQL)) {
            statement.setString(1, name);
            statement.setInt(2, managerId);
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
