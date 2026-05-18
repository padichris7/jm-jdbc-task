package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import java.util.List;


public class UserDaoHibernateImpl implements UserDao {

    private final SessionFactory sessionFactory;

    public UserDaoHibernateImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }


    @Override
    public void createUsersTable() {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            String sql = "CREATE TABLE IF NOT EXISTS users " +
                    "(id  BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR (45) NOT NULL , " +
                    "lastname VARCHAR (45) NOT NULL , " +
                    "age TINYINT NOT NULL )";

            session.createNativeQuery(sql).executeUpdate();
            transaction.commit();
            System.out.println("Таблица создана успешно!");
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) {
                transaction.rollback();
                System.out.println("Транзакция откачена из‑за ошибки создания таблицы");
            }
            throw new RuntimeException("Не удалось создать таблицу: " + e.getMessage(), e);
        }
    }

    @Override
    public void dropUsersTable() {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession();) {
            transaction = session.beginTransaction();

            String sql = "DROP TABLE IF EXISTS users";

            session.createNativeQuery(sql).executeUpdate();
            transaction.commit();
            System.out.println("Таблица удалена!");
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) {
                transaction.rollback();
                System.out.println("Транзакция откачена из‑за ошибки удаления таблицы");
            }
            throw new RuntimeException("Не удалось удалить таблицу: " + e.getMessage(), e);
        }
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession();) {
            transaction = session.beginTransaction();

            User user = new User(name, lastName, age);
            session.persist(user);

            transaction.commit();
            System.out.println("Пользователь добавлен с ID: " + user.getId());
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) {
                transaction.rollback();
                System.out.println("Транзакция откачена из‑за ошибки добавления пользователя");
            }
            throw new RuntimeException("Ошибка добавления пользователя: " + e.getMessage(), e);
        }
    }

    @Override
    public void removeUserById(long id) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession();) {
            transaction = session.beginTransaction();

            User user = session.get(User.class, id);
            if (user != null) {
                session.delete(user);
                System.out.println("Пользователь с ID " + id + " удалён");
            } else {
                System.out.println("Пользователь с ID " + id + " не найден");
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) {
                transaction.rollback();
                System.out.println("Транзакция откачена из‑за ошибки удаления пользователя с ID " + id);
            }
            throw new RuntimeException("Ошибка удаления пользователя с ID " + id + ": " + e.getMessage(), e);
        }
    }

    @Override
    public List<User> getAllUsers() {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            List<User> users = session.createQuery("FROM User", User.class).list();

            transaction.commit();
            return users;
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) {
                transaction.rollback();
                System.out.println("Транзакция откачена из‑за ошибки получения списка пользователей ");
            }
            throw new RuntimeException("Ошибка получения списка пользователей: " + e.getMessage(), e);
        }
    }

    @Override
    public void cleanUsersTable() {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            int deletedCount = session.createQuery("DELETE FROM User").executeUpdate();

            transaction.commit();
            System.out.println("Очистка таблицы: удалено записей — " + deletedCount);
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) {
                transaction.rollback();
                System.out.println("Транзакция откачена из‑за ошибки очистки таблицы");
            }
            throw new RuntimeException("Ошибка очистки таблицы пользователей: " + e.getMessage(), e);
        }
    }
}
