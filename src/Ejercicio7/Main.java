package Ejercicio7;

public class Main {
    void main() {
        Producto p = new Producto("PRD-105", "Disco SSD 1TB", "Almacenamiento", 89.50, 12, 8);

        p.setPrecio(95);
        p.setStock(5);

        p.setStock(-3);

        p.mostrarReporte();
    }
}
