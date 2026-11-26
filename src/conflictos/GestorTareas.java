package conflictos;

public class GestorTareas {
    public static String obtenerEstado(int tareasPendientes) {

    	if (tareasPendientes == 0) {
            return "No hay tareas pendientes";
        } else if (tareasPendientes > 10) {
            return "ATENCIÓN: acumulación de tareas";
        } else {
            return "Total de tareas: " + tareasPendientes;
        }
    }


    public static void main(String[] args) {
    		System.out.println(obtenerEstado(0));
        System.out.println(obtenerEstado(5));
        System.out.println(obtenerEstado(10));
        System.out.println(obtenerEstado(15));
    }
}