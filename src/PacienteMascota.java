import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PacienteMascota {
    // Atributos de instancia
    private String nombreMascota;
    private Especie especie;
    private double pesoIdeal;
    private String nombreDueño;
    private LocalDate fechaProximaVacuna;

    // Atributo de clase (static)
    private static String nombreRedVeterinaria = "VetPlus";

    // Constructor
    public PacienteMascota(String nombreMascota, Especie especie, double pesoIdeal, String nombreDueño) {
        this.nombreMascota = nombreMascota;
        this.especie = especie;
        this.pesoIdeal = pesoIdeal;
        this.nombreDueño = nombreDueño;
        asignarFechaVacuna(); // Asignamos la fecha automáticamente al crear el paciente
    }

    // Establecer la fecha segun paciente
    private void asignarFechaVacuna() {
        switch (this.especie) {
            case CANINO:
                this.fechaProximaVacuna = LocalDate.of(2026, 4, 15);
                break;
            case FELINO:
                this.fechaProximaVacuna = LocalDate.of(2026, 5, 10);
                break;
            case EXOTICO:
                this.fechaProximaVacuna = LocalDate.of(2026, 6, 5);
                break;
        }
    }

    // Comportamientos requeridos
    public void diasParaVacuna() {
        LocalDate hoy = LocalDate.now();
        // Calculamos los días restantes desde la fecha actual hasta la fecha programada
        long diasRestantes = ChronoUnit.DAYS.between(hoy, this.fechaProximaVacuna);
        System.out.println("Faltan " + diasRestantes + " días para la vacuna de " + nombreMascota + " (" + especie + ").");
    }

    public static void actualizarNombreRed(String nuevoNombre) {
        nombreRedVeterinaria = nuevoNombre;
    }

    // Método toString para facilitar el listado de pacientes
    @Override
    public String toString() {
        return String.format("Paciente: %s | Especie: %s | Peso Ideal: %.2f kg | Dueño: %s | Red: %s",
                nombreMascota, especie, pesoIdeal, nombreDueño, nombreRedVeterinaria);
    }
}