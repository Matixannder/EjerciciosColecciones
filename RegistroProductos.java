// ### Paso 1
//
// Crear un `ArrayList<String>` para almacenar productos.
//
// ### Paso 2
//
// Preguntar al usuario cuántos productos desea registrar.
//
// ### Paso 3
//
// Solicitar cada producto y agregarlo a la lista.
//
//         ### Paso 4
//
// Mostrar todos los productos registrados.
//
// ### Paso 5
//
// Mostrar cuántos productos fueron ingresados.

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;


public class RegistroProductos {
    public static void main(String[] args) {
        System.out.println("Hola, este programa te ayudara a almacenar productos. Por favor introduce cuantos productos" +
                " quieres almacenar");

        int amountOfProducts;
        var scanner = new Scanner(System.in);
        while (true) {
            System.out.print("> ");
            try {
                amountOfProducts = scanner.nextInt();
                scanner.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Por favor, introduce un numero entero mayor a 0");
                scanner.nextLine();
            }
        }


        var productsList = new ArrayList<String>(amountOfProducts);
        for (int i = 0; i < amountOfProducts; i++) {
            try {
                System.out.printf("Introduce el producto (%d de %d): ", i + 1, amountOfProducts);
                productsList.add(scanner.nextLine());
            } catch (IllegalStateException e) {
                System.out.println("Cancelado, adios");
                scanner.close();
                return;
            }
        }

        scanner.close();

        System.out.println(String.format("Ingresaste %d productos: " , amountOfProducts) + productsList.toString());
    }
}
