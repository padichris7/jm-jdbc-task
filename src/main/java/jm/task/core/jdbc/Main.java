package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDao;
import jm.task.core.jdbc.dao.UserDaoHibernateImpl;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import org.hibernate.SessionFactory;

import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws SQLException {
        // реализуйте алгоритм здесь
        Util.testConnection();
        SessionFactory sessionFactory = Util.getSessionFactory();
        UserDao userDao = new UserDaoHibernateImpl(sessionFactory);

        try {
            userDao.createUsersTable();

            userDao.saveUser("Кристина", "Забалуева", (byte) 24);
            userDao.saveUser("Дмитрий", "Мищенко", (byte) 29);
            userDao.saveUser("Ева", "Маслова", (byte) 24);

            List<User> users = userDao.getAllUsers();
            for (User user : users) {
                System.out.println(user);
            }

            if (!users.isEmpty()) {
                Long idToDelete = users.get(0).getId();
                userDao.removeUserById(idToDelete);
            }

            userDao.cleanUsersTable();
            userDao.dropUsersTable();
        } finally {
            Util.shutdown();
        }
    }
}
