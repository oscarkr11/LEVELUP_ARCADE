package view;

import dao.UsuarioDAO;
import model.Usuario;

import java.util.Scanner;

public class LoginView {

    public Usuario login() {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== LOGIN =====");

        System.out.print("Usuario: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        UsuarioDAO dao = new UsuarioDAO();
        Usuario usuario = dao.autenticar(username, password);

        if (usuario != null) {

            System.out.println("Login correcto");
            System.out.println("Rol: " + usuario.getRol());

        } else {

            System.out.println("Usuario o password incorrectos");
        }

        return usuario;
    }
}
