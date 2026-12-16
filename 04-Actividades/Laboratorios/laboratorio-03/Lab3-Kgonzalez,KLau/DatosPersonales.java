
// Integrantes: Kadir González 8-1044-1802, Kenneth Lau 8-1047-1451
/*Fecha: 14 de septiembre de 2026
Grupo: 5
*/

public class DatosPersonales {

    public static void main(String[] args) {
        // Tareas 2 y 3: Variables y constante
        String nombre = "Kadir González / Kenneth Lau";
        int edad = 19;
        double estatura = 1.75;
        boolean esInscrito = true;
        char inicial = 'K';
        final double PI = 3.1416;

        // Tarea 4: Impresion de datos
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Estatura: " + estatura + " m");
        System.out.println("Inscrito: " + esInscrito);
        System.out.println("Inicial: " + inicial);
        System.out.println("PI: " + PI);
        System.out.println();

        // Tarea 5: Operaciones aritmeticas
        int num1 = 15;
        int num2 = 4;

        int suma = num1 + num2;
        int resta = num1 - num2;
        int mult = num1 * num2;
        double div = (double) num1 / num2;
        int mod = num1 % num2;

        System.out.println("Suma (+): " + suma);
        System.out.println("Resta (-): " + resta);
        System.out.println("Multiplicacion (*): " + mult);
        System.out.println("Division (/): " + div);
        System.out.println("Modulo (%): " + mod);
        System.out.println();

        // Tarea 6: Operador relacional y logico
        boolean resultado = (num1 > num2) && (num1 != 0);
        System.out.println("Resultado (num1 > num2 && num1 != 0): " + resultado);
    }
}