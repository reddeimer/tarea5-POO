import java.util.Scanner;

public class Estudiante {
    String nombre;
    String carrera;
    int edad;

    Scanner sc = new Scanner(System.in);

    public void registrarDatos() {
        System.out.println("Ingrese el nombre: ");
        nombre = sc.nextLine();

        System.out.println("Ingrese la carrera: ");
        carrera = sc.nextLine();

        System.out.println("Ingrese la edad: ");
        edad = sc.nextInt();
    }

    public void mostrarDatos() {
        System.out.println("----- DATOS DEL ESTUDIANTE -----");
        System.out.println("Nombre: " + nombre);
        System.out.println("Carrera: " + carrera);
        System.out.println("Edad: " + edad);
    }
}
