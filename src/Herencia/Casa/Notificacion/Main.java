package Herencia.Casa.Notificacion;

public class Main {
    public static void main(String[] args) {
        Notificacion n1 = new NotificacionEmail("Jose@demo.com", "Su reporte está listo", "Reporte mensual");
        Notificacion n2 = new NotificacionSMS("Jose", "Código de verificación: 4189", "0998131147");
        Notificacion n3 = new NotificacionPush("Valeska", "Tienes una nueva tarea asignada", "AppProyectos");
        Notificacion n4 = new NotificacionSlack("Pedro", "Despliegue completado", "desarrollo");

        GestorNotificaciones gestor = new GestorNotificaciones();
        gestor.agregarNotificacion(n1);
        gestor.agregarNotificacion(n2);
        gestor.agregarNotificacion(n3);
        gestor.agregarNotificacion(n4);

        System.out.println(gestor.listarNotificaciones());
    }
}
