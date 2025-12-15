import java.util.Scanner;

class Datos {
    public String nombre;
    public int edad;
    public float altura;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Datos datos = new Datos();
        System.out.println("Ingresa tu nombre: \n");
        datos.nombre = scanner.nextLine();

        System.out.println("Ingresa tu edad: \n");
        datos.edad = scanner.nextInt();

        System.out.println("Ingresa tu altura: \n");
        datos.altura = scanner.nextFloat();

        // mostramos los datos
        System.out.println("Datos:");
        datos.mostrarDatos();
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura);
    }
}
