package Arreglos.Casa.Tarea;

public class Main {
    public static void main(String[] args) {
        Tarea[] tareas = new Tarea[6];
        tareas[0] = new Tarea("A01", "Diseño BD", 8, true);
        tareas[1] = new Tarea("A02", "Login", 6, true);
        tareas[2] = new Tarea("A03", "CRUD Usuarios", 12, false);
        tareas[3] = new Tarea("A04", "Reportes PDF", 10, false);
        tareas[4] = new Tarea("A05", "Pruebas unitarias", 5, true);
        tareas[5] = new Tarea("A06", "Despliegue", 4, false);

        AnalizadorTarea analizador = new AnalizadorTarea(tareas);

        System.out.println("Completadas: " + analizador.contarCompletadas());
        System.out.println("Horas totales: " + analizador.calcularHorasTotales());
        System.out.println("Porcentaje completadas: " + analizador.calcularPorcentajeCompletadas() + "%");

        Tarea encontrada = analizador.buscarPorCodigo("A03");
        if (encontrada != null) {
            System.out.println(encontrada.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrada.");
        }

        Tarea noEncontrada = analizador.buscarPorCodigo("A99");
        if (noEncontrada != null) {
            System.out.println(noEncontrada.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrada.");
        }

        Tarea mayor = analizador.obtenerTareaMayorDuracion();
        if (mayor != null) {
            System.out.println(mayor.mostrarInformacion());
        }
    }
}
