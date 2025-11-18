public class Main {

    public static void main(String[] args) {
        // Crear equipos
        Equipo penarol = new Equipo("Peñarol", "Montevideo");
        Equipo nacional = new Equipo("Nacional", "Montevideo");

        // Guardarlos en un arreglo o lista
        Equipo[] equipos = { penarol, nacional };

        // Mostrar datos
        for (Equipo eq : equipos) {
            eq.mostrarDatos();
            System.out.println("------------------------");
        }
    }
}
