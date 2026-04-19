import java.util.Scanner;

class Calificacion {
    String nombre;
    double nota1, nota2, nota3;

    Scanner sc = new Scanner(System.in);

    public void ingresarDatos() {
        System.out.print("Ingrese el nombre del estudiante: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese nota 1: ");
        nota1 = sc.nextDouble();

        System.out.print("Ingrese nota 2: ");
        nota2 = sc.nextDouble();

        System.out.print("Ingrese nota 3: ");
        nota3 = sc.nextDouble();
    }

    public double calcularPromedio() {
        return (nota1 + nota2 + nota3) / 3;
    }

    public String obtenerEstado() {
        double promedio = calcularPromedio();

        if (promedio >= 7) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }
    }

    public void mostrarReporte() {
        double promedio = calcularPromedio();
        String estado = obtenerEstado();

        System.out.println("\n-------- REPORTE ACADÉMICO --------");
        System.out.println("Nombre: " + nombre);
        System.out.println("Promedio final: " + promedio);
        System.out.println("Estado: " + estado);
        System.out.println("-----------------------------------");
    }
}