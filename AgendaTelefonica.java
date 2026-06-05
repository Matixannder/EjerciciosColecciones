import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AgendaTelefonica {

    public static void main(String[] args) {
        System.out.println("Este programa es para guardar contactos (nombre y telefono), ingresa la cantidad "
                + "de contactos que deseas guardar");

        System.out.print("> ");

        Scanner scanner = new Scanner(System.in);

        int amountContacts;
        while (true) {
            try {
                amountContacts = scanner.nextInt();
                scanner.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Please, introduce a number");
            }
        }

        var contacts = new HashMap<String, String>(amountContacts);

        for (int i = 0; i < amountContacts; i++) {
            System.out.printf("Introduce el nombre del contacto %d: ", i+1);
            String name = scanner.nextLine();
            System.out.printf("Introduce el numero del contacto %d: ", i+1);
            String phone = scanner.nextLine();

            contacts.put(name, phone);
        }

        System.out.printf("Guardaste %d contactos: %s\n", amountContacts, contacts.toString());

        System.out.println("Para ver el numero de un contacto, ingresa su nombre (ingresa '.u' para mostrar todos los contactos)");
        while (true) {
            System.out.print("(Presiona Ctrl+c para salir) > ");
            String input = scanner.nextLine();
            if (input.equals(".u")) {
                System.out.println(contacts.keySet());
            } else if (contacts.containsKey(input)) {
                System.out.printf("El numero asociado al contacto '%s' es %s\n", input, contacts.get(input));
            } else {
                System.out.printf("Contacto '%s' no existe\n", input);
            }
        }
    }
}
