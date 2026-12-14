import Modelos.Nota;
import Modelos.Usuario;
import dao.AsignaturaDAO;
import dao.EstudianteDAO;
import dao.NotaDAO;
import dao.UsuarioDAO;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        UsuarioDAO usuarios = new UsuarioDAO();
        while (true) {
            System.out.println("\n--- INSTITUTO ---");
            System.out.println("1. Iniciar sesion | 2. Salir");
            String opcion = teclado.nextLine();
            if (opcion.equals("2")) {
                break;
            }
            if (!opcion.equals("1")) {
                continue;
            }
            System.out.print("Usuario: ");
            String nombre = teclado.nextLine();
            System.out.print("Contrasena: ");
            String clave = teclado.nextLine();
            try {
                Usuario actual = usuarios.login(nombre, clave);
                if (actual == null) {
                    System.out.println("Credenciales incorrectas");
                } else if (actual.getPerfil().equals("ESTUDIANTE")) {
                    menuEstudiante(teclado, actual);
                } else if (actual.getPerfil().equals("PROFESOR")) {
                    menuProfesor(teclado, actual);
                }
            } catch (SQLException e) {
                System.out.println("Error de base de datos: " + e.getMessage());
            }
        }
        teclado.close();
    }

    public static void menuEstudiante(Scanner t, Usuario u) {
        NotaDAO notas = new NotaDAO();
        while (true) {
            System.out.println("\nESTUDIANTE: " + u.getUsuario());
            System.out.println("1. Mis notas | 2. Cerrar sesion");
            String op = t.nextLine();
            if (op.equals("2")) {
                return;
            }
            try {
                if (op.equals("1")) {
                    notas.consultarMisNotas(u);
                } else {
                    System.out.println("Opcion incorrecta");
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void menuProfesor(Scanner t, Usuario u) {
        NotaDAO notas = new NotaDAO();
        EstudianteDAO estudiantes = new EstudianteDAO();
        AsignaturaDAO asignaturas = new AsignaturaDAO();
        while (true) {
            System.out.println("\nPROFESOR: " + u.getUsuario());
            System.out.println("1. Estudiantes | 2. Asignaturas");
            System.out.println("3. Registrar nota | 4. Ver notas | 5. Salir");
            String op = t.nextLine();
            try {
                switch (op) {
                    case "1":
                        estudiantes.consultarEstudiantes();
                        break;
                    case "2":
                        asignaturas.consultarAsignaturas();
                        break;
                    case "3":
                        estudiantes.consultarEstudiantes();
                        System.out.print("ID estudiante: ");
                        int e = Integer.parseInt(t.nextLine());
                        asignaturas.consultarAsignaturas();
                        System.out.print("ID asignatura: ");
                        int a = Integer.parseInt(t.nextLine());
                        System.out.print("Nota (usar punto decimal): ");
                        double n = Double.parseDouble(t.nextLine());
                        notas.insertarNota(new Nota(e, a, n), u);
                        break;
                    case "4":
                        notas.consultarTodasNotas(u);
                        break;
                    case "5":
                        return;
                    default:
                        System.out.println("Opcion incorrecta");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido");
            } catch (SQLException e) {
                System.out.println("Error SQL: " + e.getMessage());
            }
        }
    }
}
