import java.util.Scanner;

class Pedido {
    String cliente, plato;
    double precio;
    int cantidad;

    Scanner sc = new Scanner(System.in);

    public void ingresarDatos() {
        System.out.print("Ingrese el cliente: ");
        cliente = sc.nextLine();

        System.out.print("Ingrese el plato: ");
        plato = sc.nextLine();

        System.out.print("Ingrese el precio: ");
        precio = sc.nextDouble();

        System.out.print("Ingrese la cantidad: ");
        cantidad = sc.nextInt();
    }

    public double calcularSubtotal() {
        return precio * cantidad;
    }

    public double calcularDescuento() {
        if (calcularSubtotal() > 25) {
            return calcularSubtotal() * 0.10;
        }
        return 0;
    }

    public double calcularTotalFinal() {
        return calcularSubtotal() - calcularDescuento();
    }

    public void mostrarCuenta() {
        System.out.println("\n------------- CUENTA DEL PEDIDO -------------");
        System.out.println("Cliente: " + cliente);
        System.out.println("Plato: " + plato);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Subtotal: " + calcularSubtotal());
        System.out.println("Descuento: " + calcularDescuento());
        System.out.println("Total final: " + calcularTotalFinal());
    }
}
