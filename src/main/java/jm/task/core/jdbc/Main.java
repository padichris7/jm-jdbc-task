package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDao;
import jm.task.core.jdbc.dao.UserDaoHibernateImpl;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;
import jm.task.core.jdbc.util.Util;
import org.hibernate.SessionFactory;

import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws SQLException {
        // реализуйте алгоритм здесь
        UserService userService = new UserServiceImpl();

        try {
            userService.createUsersTable();

            userService.saveUser("Кристина", "Забалуева", (byte) 24);
            userService.saveUser("Дмитрий", "Мищенко", (byte) 29);
            userService.saveUser("Ева", "Маслова", (byte) 24);

            List<User> users = userService.getAllUsers();
            for (User user : users) {
                System.out.println(user);
            }

            if (!users.isEmpty()) {
                Long idToDelete = users.get(0).getId();
                userService.removeUserById(idToDelete);
            }

            userService.cleanUsersTable();
            userService.dropUsersTable();
        } finally {
            Util.shutdown();
        }
    }
}
