package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {
    public UserDaoJDBCImpl() {

    }

    public void createUsersTable() {
        try (Connection connection = Util.getConnection();
             Statement stmt = connection.createStatement()) {

            String sql = "CREATE TABLE IF NOT EXISTS users " +
                    "(id BIGINT PRIMARY KEY AUTO_INCREMENT, " +
                    "name VARCHAR(45) NOT NULL, " +
                    "lastName VARCHAR(45) NOT NULL," +
                    "age TINYINT)";

            stmt.executeUpdate(sql);
            System.out.println("Таблица создана");

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка создания таблицы users: ", e);
        }
    }

    public void dropUsersTable() {
        try (Connection connection = Util.getConnection();
             Statement stmt = connection.createStatement()) {

            String sql = "DROP TABLE IF EXISTS users";

            stmt.executeUpdate(sql);
            System.out.println("Таблица удалена");

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка удаления таблицы users: ", e);
        }
    }

    public void saveUser(String name, String lastName, byte age) {
        String sql = "INSERT INTO users (name, lastName, age) VALUES (?, ?, ?)";

        try (Connection connection = Util.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, lastName);
            ps.setByte(3, age);

            ps.executeUpdate();
            System.out.println("Пользователь добавлен");

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка добавления пользователя: ", e);
        }
    }

    public void removeUserById(long id) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection connection = Util.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, id);

            ps.executeUpdate();
            System.out.println("Пользователь с id=" + id + " удалён");

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка удаления пользователя: ", e);
        }

    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection connection = Util.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setName(rs.getString("name"));
                user.setLastName(rs.getString("lastName"));
                user.setAge(rs.getByte("age"));

                users.add(user);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка получения всех пользователей: ", e);
        }

        return users;
    }

    public void cleanUsersTable() {
        String sql = "DELETE FROM users";

        try (Connection connection = Util.getConnection();
             Statement stmt = connection.createStatement();) {

            stmt.executeUpdate(sql);
            System.out.println("Таблица очищена");

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка очистки таблицы users: ", e);
        }
    }
}
