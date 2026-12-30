package com.incident.dao;

import com.incident.config.DatabaseConnection;
import com.incident.model.Role;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class RoleDAO {

    // 1. Insert a new role

    public boolean addRole(Role role) {

        String sql = "INSERT INTO roles (role_name, description) VALUES (?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, role.getRoleName());
            statement.setString(2, role.getDescription());

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {

                try (ResultSet resultSet = statement.getGeneratedKeys()) {

                    if (resultSet.next()) {
                        role.setRoleId(resultSet.getLong(1));
                        return true;
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }



    // 2. Find role by ID
    public Role getRoleById(long roleId) {

        String sql = "SELECT * FROM roles WHERE role_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, roleId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Role role = new Role();

                    role.setRoleId(resultSet.getLong("role_id"));
                    role.setRoleName(resultSet.getString("role_name"));
                    role.setDescription(resultSet.getString("description"));

                    return role;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


    // 3. Get all roles
    public List<Role> getAllRoles() {

        List<Role> roles = new ArrayList<>();

        String sql = "SELECT * FROM roles";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Role role = new Role();

                role.setRoleId(resultSet.getLong("role_id"));
                role.setRoleName(resultSet.getString("role_name"));
                role.setDescription(resultSet.getString("description"));

                roles.add(role);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return roles;
    }


    // 4. Update role
    public boolean updateRole(Role role) {

        String sql = "UPDATE roles SET role_name = ?, description = ? WHERE role_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, role.getRoleName());
            statement.setString(2, role.getDescription());
            statement.setLong(3, role.getRoleId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    // 5. Delete role
    public boolean deleteRole(long roleId) {

        String sql = "DELETE FROM roles WHERE role_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, roleId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}