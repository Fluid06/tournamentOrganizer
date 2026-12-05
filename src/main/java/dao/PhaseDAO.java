package dao;

import config.DatabaseConnection;
import model.Phase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PhaseDAO {

    private static final String FIND_ALL_SQL = """
            SELECT "id", "name", "phase_order"
            FROM "phase"
            ORDER BY "phase_order"
            """;

    private static final String FIND_BY_ID_SQL = """
            SELECT "id", "name", "phase_order"
            FROM "phase"
            WHERE "id" = ?
            """;

    public List<Phase> findAll() throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_ALL_SQL);
             ResultSet resultSet = statement.executeQuery()) {
            List<Phase> phases = new ArrayList<>();
            while (resultSet.next()) {
                phases.add(map(resultSet));
            }
            return phases;
        }
    }

    public Optional<Phase> findById(int id) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BY_ID_SQL)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(map(resultSet));
                }
                return Optional.empty();
            }
        }
    }

    private Phase map(ResultSet resultSet) throws SQLException {
        return new Phase(
                resultSet.getInt("id"),
                resultSet.getString("name"),
                resultSet.getInt("phase_order")
        );
    }
}
