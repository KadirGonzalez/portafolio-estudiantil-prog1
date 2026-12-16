// Integrantes: Kadir González 8-1044-1802, Kenneth Lau 8-1047-1451
/*Fecha: 14 de septiembre de 2026
Grupo: 5
*/

public class PruebaVehiculo {

    public static void main(String[] args) {
        // Crear el primer objeto
        Vehiculo auto1 = new Vehiculo();
        auto1.marca = "Toyota";
        auto1.modelo = "Yaris Sedan";
        auto1.anio = 2026;
        auto1.precio = 18500.0;

        // Mostrar datos del primer auto
        System.out.println("Auto 1:");
        System.out.println("Marca: " + auto1.marca);
        System.out.println("Modelo: " + auto1.modelo);
        System.out.println("Anio: " + auto1.anio);
        System.out.println("Precio: $" + auto1.precio);
        System.out.println();

        // Crear el segundo objeto
        Vehiculo auto2 = new Vehiculo();
        auto2.marca = "Honda";
        auto2.modelo = "Civic";
        auto2.anio = 2025;
        auto2.precio = 23000.0;

        // Mostrar datos del segundo auto
        System.out.println("Auto 2:");
        System.out.println("Marca: " + auto2.marca);
        System.out.println("Modelo: " + auto2.modelo);
        System.out.println("Anio: " + auto2.anio);
        System.out.println("Precio: $" + auto2.precio);
        System.out.println();

        // Comparacion de precios
        if (auto1.precio > auto2.precio) {
            System.out.println("El auto mas caro es: " + auto1.marca + " " + auto1.modelo);
        } else if (auto2.precio > auto1.precio) {
            System.out.println("El auto mas caro es: " + auto2.marca + " " + auto2.modelo);
        } else {
            System.out.println("Ambos autos cuestan lo mismo.");
        }
    }
}
