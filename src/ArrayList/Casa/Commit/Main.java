package ArrayList.Casa.Commit;

public class Main {
    public static void main(String[] args) {
        Repositorio repo = new Repositorio("ProyectoFinal");

        repo.registrarCommit("A01", "Paco", "Estructura inicial");
        repo.registrarCommit("A02", "Luciana", "Modelo de usuarios");
        repo.registrarCommit("A03", "Susana", "Validación de login");
        repo.registrarCommit("A04", "Caleb", "Conexión BD");
        repo.registrarCommit("A05", "Belen", "Corrección de errores");
        repo.registrarCommit("A06", "Alejandro", "Interfaz principal");
        repo.registrarCommit("A02", "Pedro", "Commit duplicado");

        System.out.println(repo.mostrarHistorial());
        System.out.println("Commits de Ana: " + repo.contarPorAutor("Ana"));

        Commit encontrado = repo.buscarPorCodigo("C04");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        Commit noEncontrado = repo.buscarPorCodigo("C99");
        if (noEncontrado != null) {
            System.out.println(noEncontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        System.out.println("\nÚltimo eliminado: " + repo.eliminarUltimoCommit());
        System.out.println(repo.mostrarHistorial());
    }
}
