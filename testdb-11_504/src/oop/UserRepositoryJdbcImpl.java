package oop;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepositoryJdbcImpl implements UserRepository {

    private Connection connection;

    private static final String SQL_SELECT_FROM_DRIVERS = "select id, first_name, last_name, age from drivers";

    public UserRepositoryJdbcImpl(Connection connection) {
        this.connection = connection;
    }

    private static final String SQL_INSERT_USERS_TO_DRIVERS = """
        insert into drivers (first_name, last_name, age) values
            ('Сергей', 'Морозов', 42),
            ('Елена', 'Волкова', 31),
            ('Дмитрий', 'Соколов', 27),
            ('Мария', 'Лебедева', 24),
            ('Алексей', 'Новиков', 38),
            ('Ольга', 'Егорова', 33)
        """;

    private static final String SQL_SELECT_FROM_DRIVERS_BY_AGE = "select id, first_name, last_name, age from drivers where age > ";
    @Override
    public List<User> findAll() throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(SQL_SELECT_FROM_DRIVERS);

        List<User> result = new ArrayList<>();

        while (resultSet.next()) {
            User user = new User(
                    resultSet.getLong(1),
                    resultSet.getString(2),
                    resultSet.getString("last_name"),
                    resultSet.getInt("age")
            );
            result.add(user);
        }
        return result;
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.empty();
    }

    public void saveWithStatement() {
        try {
            Statement statement = connection.createStatement();
            int rows = statement.executeUpdate(SQL_INSERT_USERS_TO_DRIVERS);
            System.out.println(rows);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
    @Override
    public void save(User entity) {


    }

    @Override
    public void update(User entity) {

    }

    @Override
    public void remove(User entity) {

    }

    @Override
    public void removeById(Long id) {

    }

    @Override
    public List<User> findAllByAge(Integer age) {
        List<User> list = new ArrayList<>();
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(SQL_SELECT_FROM_DRIVERS_BY_AGE + age);
            while(resultSet.next()) {
                User user = new User(
                        resultSet.getLong(1),
                        resultSet.getString(2),
                        resultSet.getString("last_name"),
                        resultSet.getInt("age")
                );
                list.add(user);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }
}
