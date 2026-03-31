import java.util.ArrayList;
import java.util.Scanner;

public class DemoVeterinaria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<PacienteMascota> listaPacientes = new ArrayList<>();

        System.out.println("=== SISTEMA DE REGISTRO - VETERINARIA ===");
        System.out.println("Por favor, ingrese un paciente para cada especie.");

        // Ingreso obligatorio de pacientes para cada especie
        listaPacientes.add(registrarPaciente(scanner, Especie.CANINO));
        listaPacientes.add(registrarPaciente(scanner, Especie.FELINO));
        listaPacientes.add(registrarPaciente(scanner, Especie.EXOTICO));

        int opcion;
        // Menú cíclico
        do {
            System.out.println("\n--- Menú Principal ---");
            System.out.println("1. Listar Pacientes");
            System.out.println("2. Días Para Vacuna");
            System.out.println("3. Actualizar Nombre Red");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar la linea
            switch (opcion) {
                case 1:
                    System.out.println("\n--- Lista de Pacientes ---");
                    for (PacienteMascota paciente : listaPacientes) {
                        System.out.println(paciente.toString());
                    }
                    break;
                case 2:
                    System.out.println("\n--- Días Restantes para Vacunación ---");
                    for (PacienteMascota paciente : listaPacientes) {
                        paciente.diasParaVacuna();
                    }
                    break;
                case 3:
                    PacienteMascota.actualizarNombreRed("Letirinaria");
                    System.out.println("\nEl nombre de la red ha sido actualizado a 'Letirinaria'.");
                    break;
                case 4:
                    System.out.println("\nSaliendo del sistema...");
                    break;
                default:
                    System.out.println("\nOpción no válida. Intente nuevamente.");
            }
        } while (opcion != 4);

        scanner.close();
    }

    private static PacienteMascota registrarPaciente(Scanner scanner, Especie especie) {
        System.out.println("\n--- Registro de Paciente: " + especie + " ---");

        System.out.print("Nombre de la mascota: ");
        String nombre = scanner.nextLine();

        System.out.print("Peso ideal (kg): ");
        double peso = scanner.nextDouble();
        scanner.nextLine(); // Limpia la linea

        System.out.print("Nombre del dueño: ");
        String dueño = scanner.nextLine();

        return new PacienteMascota(nombre, especie, peso, dueño);
    }
}