package com.Proyecto_repository;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();

        try {
            // Crear usuario
            userService.createUser("John Doe", "john.doe@example.com");
            System.out.println("Usuario creado exitosamente.");

            // Buscar usuario por ID
            UserDTO user = userService.getUserById(1);
            if (user != null) {
                System.out.println("ID: "    + user.getId());
                System.out.println("Nombre: " + user.getName());
                System.out.println("Email: "  + user.getEmail());
            } else {
                System.out.println("Usuario no encontrado.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (InvalidUserDataException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}