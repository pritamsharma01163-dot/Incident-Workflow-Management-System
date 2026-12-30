
package com.incident.app;

import com.incident.dao.RoleDAO;
import com.incident.model.Role;

import java.util.List;

public class RoleDaoRunner {

    public static void main(String[] args) {

        RoleDAO roleDAO = new RoleDAO();

        // 1. CREATE - Insert a new role
        System.out.println("========== CREATE ==========");

        Role role = new Role();

        role.setRoleName("TEST_SUPPORT_ENGINEER");
        role.setDescription("Temporary role for DAO testing");

        boolean inserted = roleDAO.addRole(role);

        if (!inserted) {
            System.out.println("Role insertion failed.");
            return;
        }

        long roleId = role.getRoleId();

        System.out.println("Role inserted successfully!");
        System.out.println("Generated Role ID: " + roleId);


        // 2. READ - Find role by ID
        System.out.println("\n========== READ ==========");

        Role fetchedRole = roleDAO.getRoleById(roleId);

        if (fetchedRole != null) {
            System.out.println("Role ID: " + fetchedRole.getRoleId());
            System.out.println("Role Name: " + fetchedRole.getRoleName());
            System.out.println("Description: " + fetchedRole.getDescription());
        } else {
            System.out.println("Role not found.");
        }


        // 3. UPDATE - Update existing role
        System.out.println("\n========== UPDATE ==========");

        role.setRoleName("TEST_TEAM_LEADER");
        role.setDescription("Updated temporary role for DAO testing");

        boolean updated = roleDAO.updateRole(role);

        System.out.println("Update successful: " + updated);


        // Verify updated data
        Role updatedRole = roleDAO.getRoleById(roleId);

        if (updatedRole != null) {
            System.out.println("Updated Role Name: "
                    + updatedRole.getRoleName());
            System.out.println("Updated Description: "
                    + updatedRole.getDescription());
        }


        // 4. READ ALL - Fetch all roles
        System.out.println("\n========== READ ALL ==========");

        List<Role> roles = roleDAO.getAllRoles();

        for (Role currentRole : roles) {
            System.out.println(
                    currentRole.getRoleId() + " | "
                            + currentRole.getRoleName() + " | "
                            + currentRole.getDescription()
            );
        }


        // 5. DELETE - Delete temporary test role
        System.out.println("\n========== DELETE ==========");

        boolean deleted = roleDAO.deleteRole(roleId);

        System.out.println("Delete successful: " + deleted);


        // Verify deletion
        System.out.println("\n========== DELETE VERIFICATION ==========");

        Role deletedRole = roleDAO.getRoleById(roleId);

        if (deletedRole == null) {
            System.out.println("Test role successfully deleted.");
        } else {
            System.out.println("Test role still exists.");
        }
    }
}
