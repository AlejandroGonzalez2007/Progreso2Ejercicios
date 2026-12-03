package ArrayList.Casa.Tarea;

public class Main {
    public static void main(String[] args) {
        Sprint sprint = new Sprint("Sprint 1");

        sprint.crearTarea("A01", "Configurar proyecto", 3);
        sprint.crearTarea("A02", "Crear base de datos", 6);
        sprint.crearTarea("A03", "Módulo de login", 8);
        sprint.crearTarea("A04", "Reportes", 5);
        sprint.crearTarea("A05", "Pruebas finales", 4);
        sprint.crearTarea("A01", "Duplicada", 2);

        sprint.completarTarea("A01");
        sprint.completarTarea("A02");

        System.out.println(sprint.mostrarTareas());
        System.out.println("Completadas: " + sprint.contarCompletadas());
        System.out.println("Horas pendientes: " + sprint.calcularHorasPendientes());

        Tarea encontrada = sprint.buscarTarea("A03");
        if (encontrada != null) {
            System.out.println(encontrada.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrada.");
        }

        Tarea noEncontrada = sprint.buscarTarea("A99");
        if (noEncontrada != null) {
            System.out.println(noEncontrada.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrada.");
        }
    }
}
