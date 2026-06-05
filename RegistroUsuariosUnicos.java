import java.util.HashMap;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Scanner;

public class RegistroUsuariosUnicos {
    public static void main(String[] args) {
        System.out.println("Hola, este programa es para registrar usuarios unicos. Por favor introduce cuantos usuarios regstraras");
        System.out.print("> ");

        int amountUsers;
        var scanner = new Scanner(System.in);

        while (true) {
            try {
                amountUsers = scanner.nextInt();
                scanner.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Por favor introduce un numero entero mayor a 0");
            }
        }

        var usersSet = new HashSet<String>(amountUsers);
        int i = 0;
        while (i < amountUsers) {
            System.out.printf("Introduce el usuario %d (quedan %d): ", i+1, amountUsers);

            String user = scanner.nextLine();
            if (usersSet.contains(user)) {
                System.out.printf("Usuario %s ya existe en el registro\n", user);
                continue;
            } else {
                usersSet.add(user);
            }
            i++;
        }
        
        scanner.close();

        System.out.printf("Ingresaste %d usuarios: %s\n", amountUsers, usersSet.toString());
    }
}
