package dao;

import config.DatabaseConnection;
import model.Country;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CountryDAO {

    private static final String FIND_ALL_SQL = """
            SELECT "alpha_code", "name"
            FROM "country"
            ORDER BY "alpha_code"
            """;

    private static final String FIND_BY_ID_SQL = """
            SELECT "alpha_code", "name"
            FROM "country"
            WHERE "alpha_code" = ?
            """;

    public List<Country> findAll() throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_ALL_SQL);
             ResultSet resultSet = statement.executeQuery()) {
            List<Country> countries = new ArrayList<>();
            while (resultSet.next()) {
                countries.add(map(resultSet));
            }
            return countries;
        }
    }

    public Optional<Country> findById(String alphaCode) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BY_ID_SQL)) {
            statement.setString(1, alphaCode);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(map(resultSet));
                }
                return Optional.empty();
            }
        }
    }

    private Country map(ResultSet resultSet) throws SQLException {
        return new Country(
                resultSet.getString("alpha_code"),
                resultSet.getString("name")
        );
    }
}
