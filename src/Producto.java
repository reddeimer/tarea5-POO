import java.util.Scanner;

class Producto {
    String nombre;
    double precio;
    int cantidad;
    double total;

    Scanner sc = new Scanner(System.in);

    public void ingresarDatos() {
        System.out.print("Ingrese el nombre del producto: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese el precio: ");
        precio = sc.nextDouble();

        System.out.print("Ingrese la cantidad: ");
        cantidad = sc.nextInt();
    }

    public void mostrarFactura() {
        total = precio * cantidad;

        double descuento = 0;

        if (total > 1000) {
            descuento = total * 0.10;
            total = total - descuento;
        }

        System.out.println("\n----------- FACTURA -----------\n");
        System.out.println("Producto: " + nombre);
        System.out.println("Precio unitario: " + precio);
        System.out.println("Cantidad: " + cantidad);

        if (descuento > 0) {
            System.out.println("Descuento aplicado: " + descuento);
        }

        System.out.println("\nTotal a pagar: " + total);
    }}