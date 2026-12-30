
package com.incident.app;

import com.incident.dao.UserDAO;
import com.incident.model.User;

import java.util.List;

public class UserDaoRunner {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        // CREATE
        System.out.println("========== CREATE ==========");

        User user = new User();

        user.setRoleId(2); // Existing EMPLOYEE role
        user.setFullName("Test Employee");
        user.setEmail("test.employee.dao@example.com");

        // Dummy value for DAO testing only.
        // Real application must use a secure password hash.
        user.setPasswordHash("TEST_HASH_NOT_FOR_LOGIN");

        user.setPhone("9876543210");
        user.setActive(true);

        boolean inserted = userDAO.addUser(user);

        if (!inserted) {
            System.out.println("User insertion failed.");
            return;
        }

        long userId = user.getUserId();

        System.out.println("User inserted successfully!");
        System.out.println("Generated ID: " + userId);


        // READ BY ID
        System.out.println("\n========== READ BY ID ==========");

        User fetchedUser = userDAO.getUserById(userId);

        if (fetchedUser != null) {
            System.out.println("Name: " + fetchedUser.getFullName());
            System.out.println("Email: " + fetchedUser.getEmail());
        }


        // READ BY EMAIL
        System.out.println("\n========== READ BY EMAIL ==========");

        User emailUser =
                userDAO.getUserByEmail("test.employee.dao@example.com");

        System.out.println(emailUser != null
                ? "Email lookup successful!"
                : "User not found!");


        // UPDATE
        System.out.println("\n========== UPDATE ==========");

        user.setFullName("Updated Test Employee");
        user.setPhone("9999999999");

        boolean updated = userDAO.updateUser(user);

        System.out.println("Update successful: " + updated);


        // READ ALL
        System.out.println("\n========== READ ALL ==========");

        List<User> users = userDAO.getAllUsers();

        for (User currentUser : users) {
            System.out.println(
                    currentUser.getUserId() + " | "
                            + currentUser.getFullName() + " | "
                            + currentUser.getEmail()
            );
        }


        // DELETE
        System.out.println("\n========== DELETE ==========");

        boolean deleted = userDAO.deleteUser(userId);

        System.out.println("Delete successful: " + deleted);


        // VERIFY DELETE
        System.out.println("\n========== DELETE VERIFICATION ==========");

        User deletedUser = userDAO.getUserById(userId);

        System.out.println(deletedUser == null
                ? "Test user successfully deleted!"
                : "Test user still exists!");
    }
}

