import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TextEditor editor = new TextEditor();
        History history = new History();

        int option;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Escribir texto");
            System.out.println("2. Guardar estado");
            System.out.println("3. Deshacer");
            System.out.println("4. Ver texto");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            option = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (option) {
                case 1:
                    System.out.print("Escribe texto: ");
                    String text = scanner.nextLine();
                    editor.write(text);
                    break;

                case 2:
                    history.push(editor.save());
                    System.out.println("Estado guardado.");
                    break;

                case 3:
                    TextMemento memento = history.pop();
                    if (memento != null) {
                        editor.restore(memento);
                        System.out.println("Deshecho.");
                    } else {
                        System.out.println("No hay estados guardados.");
                    }
                    break;

                case 4:
                    System.out.println("Texto actual: " + editor.getContent());
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (option != 5);

        scanner.close();
    }
}