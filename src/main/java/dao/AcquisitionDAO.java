package dao;

import config.DatabaseConnection;
import dto.AcquisitionHistoryDTO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AcquisitionDAO {

    private static final String TRANSFER_SQL = "CALL transfer_player(?, ?, ?)";

    private static final String HISTORY_SQL = """
            SELECT a."id", a."person_id", a."team_id", t."name" AS "team_name",
                   a."acquisition_date", a."acquisition_end_date"
            FROM "acquisition" a
            JOIN "team" t ON t."id" = a."team_id"
            WHERE a."person_id" = ?
            ORDER BY a."acquisition_date", a."id"
            """;

    private static final String DELETE_SQL = """
            DELETE FROM "acquisition"
            WHERE "id" = ?
            """;

    public void transferPlayer(int personId, int teamId, LocalDate transferDate) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (CallableStatement statement = connection.prepareCall(TRANSFER_SQL)) {
                statement.setInt(1, personId);
                statement.setInt(2, teamId);
                statement.setObject(3, transferDate);
                statement.execute();
                connection.commit();
            } catch (SQLException exception) {
                rollback(connection, exception);
                throw exception;
            }
        }
    }

    public List<AcquisitionHistoryDTO> findHistoryByPerson(int personId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(HISTORY_SQL)) {
            statement.setInt(1, personId);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<AcquisitionHistoryDTO> history = new ArrayList<>();
                while (resultSet.next()) {
                    history.add(new AcquisitionHistoryDTO(
                        resultSet.getInt("id"),
                        resultSet.getInt("person_id"),
                        resultSet.getInt("team_id"),
                        resultSet.getString("team_name"),
                        resultSet.getObject("acquisition_date", LocalDate.class),
                        resultSet.getObject("acquisition_end_date", LocalDate.class)
                    ));
                }
                return history;
            }
        }
    }

    public int deleteById(int id) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_SQL)) {
            statement.setInt(1, id);
            return statement.executeUpdate();
        }
    }

    private void rollback(Connection connection, SQLException original) {
        try {
            connection.rollback();
        } catch (SQLException rollbackException) {
            original.addSuppressed(rollbackException);
        }
    }
}
