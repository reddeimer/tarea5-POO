import java.util.Scanner;

class PlanillaLuz {
    String nombre;
    double consumo;
    double costoKW;

    Scanner sc = new Scanner(System.in);

    // Ingreso de datos
    public void ingresarDatos() {
        System.out.print("Ingrese el nombre del cliente: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese el consumo (kW): ");
        consumo = sc.nextDouble();

        System.out.print("Ingrese el costo por kW: ");
        costoKW = sc.nextDouble();
    }

    // Subtotal = consumo * costo
    public double calcularSubtotal() {
        return consumo * costoKW;
    }

    // IVA = 15% del subtotal
    public double calcularIVA() {
        return calcularSubtotal() * 0.15;
    }

    // Total = subtotal + IVA
    public double calcularTotal() {
        return calcularSubtotal() + calcularIVA();
    }

    // Mostrar resultados
    public void mostrarPlanilla() {
        System.out.println("\n----------- PLANILLA DE LUZ -----------");
        System.out.println("Cliente: " + nombre);
        System.out.println("Subtotal: " + calcularSubtotal());
        System.out.println("IVA: " + calcularIVA());
        System.out.println("Total a pagar: " + calcularTotal());
        System.out.println("---------------------------------------");
    }
}