package Herencia.Casa.Empleado;

public class Main {
    public static void main(String[] args) {
        Empleado e1 = new Programador("A01", "Belen", 1510, "Java");
        Empleado e2 = new Tester("A02", "Mario", 1300, "Automatizadas");
        Empleado e3 = new Disenador("A03", "Valeska", 1200, "Figma");
        Empleado e4 = new ArquitectoSoftware("A04", "Paco", 2250, 3);

        EmpresaSoftware empresa = new EmpresaSoftware();
        empresa.agregarEmpleado(e1);
        empresa.agregarEmpleado(e2);
        empresa.agregarEmpleado(e3);
        empresa.agregarEmpleado(e4);

        System.out.println(empresa.mostrarEmpleados());
        System.out.println("Total bonos: " + empresa.calcularTotalBonos());
    }
}
