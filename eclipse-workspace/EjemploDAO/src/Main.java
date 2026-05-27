import model.Usuario;
import view.LoginView;
import view.MenuPrincipal;

public class Main {

    public static void main(String[] args) {

        LoginView login = new LoginView();

        Usuario usuario = login.login();

        if (usuario != null) {

            MenuPrincipal menu = new MenuPrincipal(usuario);
            menu.mostrarMenu();

        } else {

            System.out.println("Acceso denegado");
        }
    }
}
