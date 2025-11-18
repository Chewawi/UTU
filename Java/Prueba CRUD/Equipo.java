public class Equipo {

    private String nombre;
    private String localidad;

    public Equipo() {}

    public Equipo(String nombre, String localidad) {
        this.nombre = nombre;
        this.localidad = localidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public void mostrarDatos() {
        System.out.println("Equipo: " + nombre);
        System.out.println("Localidad: " + localidad);
    }
}
