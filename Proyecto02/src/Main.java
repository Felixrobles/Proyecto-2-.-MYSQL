import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AlumnoDAO dao = new AlumnoDAO();

        int opcion;

        do {

            System.out.println("\nMENU PRINCIPAL");
            System.out.println("1. Ingreso de alumnos");
            System.out.println("2. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Carnet: ");
                    String carnet = sc.nextLine();

                    System.out.print("Nombres: ");
                    String nombres = sc.nextLine();

                    System.out.print("Apellidos: ");
                    String apellidos = sc.nextLine();

                    System.out.print("Seccion: ");
                    String seccion = sc.nextLine();

                    System.out.print("Nota: ");
                    double nota = sc.nextDouble();

                    Alumno alumno =
                            new Alumno(
                                    carnet,
                                    nombres,
                                    apellidos,
                                    seccion,
                                    nota
                            );

                    dao.insertarAlumno(alumno);

                    break;

                case 2:

                    System.out.println("Saliendo...");
                    break;

                default:

                    System.out.println("Opcion invalida");
            }

        } while (opcion != 2);
    }
}