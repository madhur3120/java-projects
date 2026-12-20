package com.example.app.oops;

public class InheritanceDemo {

    public static void main(String[] args) {
        System.out.println("=== INHERITANCE DEMO ===");
        System.out.println("Inheritance = Child class acquires fields & methods of parent class\n");

        // --- Basic inheritance ---
        User regularUser = new User("alice@dev.io");
        AdminUser admin = new AdminUser("admin@dev.io");
        SuperAdminUser superAdmin = new SuperAdminUser("super@dev.io", "ALL_SYSTEMS");

        System.out.println(regularUser.getEmail() + " -> role: " + regularUser.getRole());
        System.out.println(admin.getEmail() + " -> role: " + admin.getRole());
        System.out.println(superAdmin.getEmail() + " -> role: " + superAdmin.getRole()
                + ", scope: " + superAdmin.getScope());

        // --- IS-A relationship ---
        System.out.println("\n--- IS-A Relationship ---");
        System.out.println("AdminUser IS-A User: " + (admin instanceof User));
        System.out.println("SuperAdminUser IS-A AdminUser: " + (superAdmin instanceof AdminUser));
        System.out.println("SuperAdminUser IS-A User: " + (superAdmin instanceof User));
        System.out.println("User IS-A AdminUser: " + (regularUser instanceof AdminUser));

        // --- Using parent reference to hold child object ---
        System.out.println("\n--- Parent reference holding child object ---");
        User userRef = new AdminUser("manager@dev.io");
        System.out.println(userRef.getEmail() + " -> role: " + userRef.getRole()); // calls AdminUser's getRole()

        // --- Constructor chaining with super ---
        System.out.println("\n--- Constructor chain ---");
        new SuperAdminUser("demo@dev.io", "PAYMENTS");
    }
}

class User {
    protected String email;

    public User(String email) {
        System.out.println("  User constructor called for: " + email);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return "USER";
    }
}

class AdminUser extends User {
    public AdminUser(String email) {
        super(email); // must call parent constructor first
        System.out.println("  AdminUser constructor called");
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }
}

class SuperAdminUser extends AdminUser {
    private String scope;

    public SuperAdminUser(String email, String scope) {
        super(email); // chains: SuperAdmin -> Admin -> User
        this.scope = scope;
        System.out.println("  SuperAdminUser constructor called, scope: " + scope);
    }

    @Override
    public String getRole() {
        return "SUPER_ADMIN";
    }

    public String getScope() {
        return scope;
    }
}
