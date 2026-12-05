package dao;

import config.DatabaseConnection;
import dto.PersonDetailDTO;
import model.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.Optional;

public class PersonDAO {

    private static final String INSERT_SQL = """
            INSERT INTO "person" ("id", "game_uid", "nickname", "f_name", "s_name", "email", "birth_date", "nationality")
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

    private static final String FIND_DETAIL_SQL = """
            SELECT p."id", p."game_uid", p."nickname", p."f_name", p."s_name",
                   p."email", p."birth_date", c."name" AS "country_name"
            FROM "person" p
            JOIN "country" c ON c."alpha_code" = p."nationality"
            WHERE p."id" = ?
            """;

    private static final String UPDATE_SQL = """
            UPDATE "person"
            SET "game_uid" = ?,
                "nickname" = ?,
                "email" = ?
            WHERE "id" = ?
            """;

    private static final String DELETE_SQL = """
            DELETE FROM "person"
            WHERE "id" = ?
            """;

    private static final String NEXT_ID_SQL = """
            SELECT COALESCE(MAX("id"), 0) + 1
            FROM "person"
            """;

    public int nextId() throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(NEXT_ID_SQL);
             ResultSet resultSet = statement.executeQuery()) {
            resultSet.next();
            return resultSet.getInt(1);
        }
    }

    public int create(Person person) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_SQL)) {
            statement.setInt(1, person.getId());
            statement.setObject(2, person.getGameUid(), Types.BIGINT);
            statement.setString(3, person.getNickname());
            statement.setString(4, person.getFirstName());
            statement.setString(5, person.getLastName());
            statement.setString(6, person.getEmail());
            statement.setObject(7, person.getBirthDate());
            statement.setString(8, person.getNationality());
            return statement.executeUpdate();
        }
    }

    public Optional<PersonDetailDTO> findDetailById(int id) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_DETAIL_SQL)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return Optional.empty();
                }
                return Optional.of(new PersonDetailDTO(
                        resultSet.getInt("id"),
                        resultSet.getObject("game_uid", Long.class),
                        resultSet.getString("nickname"),
                        resultSet.getString("f_name"),
                        resultSet.getString("s_name"),
                        resultSet.getString("email"),
                        resultSet.getObject("birth_date", LocalDate.class),
                        resultSet.getString("country_name")
                ));
            }
        }
    }

    public int update(int id, Long gameUid, String nickname, String email) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_SQL)) {
            statement.setObject(1, gameUid, Types.BIGINT);
            statement.setString(2, nickname);
            statement.setString(3, email);
            statement.setInt(4, id);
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
