package ArrayList.Casa.Proyecto;

public class Main {
    public static void main(String[] args) {
        Proyecto p1 = new Proyecto("A01", "Aplicacion Bancaria", 15000);
        Proyecto p2 = new Proyecto("A02", "Sistema Inventario", 8500);
        Proyecto p3 = new Proyecto("A03", "Plataforma Educativa", 22000);
        Proyecto p4 = new Proyecto("A04", "Tienda en Linea", 12000);

        EmpresaSoftware empresa = new EmpresaSoftware("TechSolutions");
        empresa.agregarProyecto(p1);
        empresa.agregarProyecto(p2);
        empresa.agregarProyecto(p3);
        empresa.agregarProyecto(p4);

        System.out.println(empresa.mostrarProyectos());
        System.out.println("Presupuesto total: " + empresa.calcularPresupuestoTotal());

        Proyecto encontrado = empresa.buscarProyecto("A02");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        Proyecto noEncontrado = empresa.buscarProyecto("A99");
        if (noEncontrado != null) {
            System.out.println(noEncontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        System.out.println("\nEliminado: " + empresa.eliminarProyecto("A02"));
        System.out.println("Presupuesto total: " + empresa.calcularPresupuestoTotal());

        Proyecto mayor = empresa.obtenerProyectoMayorPresupuesto();
        if (mayor != null) {
            System.out.println(mayor.mostrarInformacion());
        }
    }
}