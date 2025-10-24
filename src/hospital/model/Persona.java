import java.util.Objects;

public abstract class Persona {
    protected String dni;
    protected String nombre;
    protected String apellido;
    protected String fechaNacimiento;
    protected String direccion;
    protected String ciudad;

    public Persona() {
    }

    public Persona(String dni, String nombre, String apellido, String fechaNacimiento, String direccion,
            String ciudad) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.ciudad = ciudad;
    }

    public void imprimirDatosPersona(String encabezado) {
        System.out.println(encabezado);
        System.out.println("DNI: " + dni);
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Fecha de nacimiento: " + fechaNacimiento);
        System.out.println("Dirección: " + direccion);
        System.out.println("Ciudad: " + ciudad);
    }

    public void registrarDatos(java.util.Scanner sc) {
        System.out.print("DNI: ");
        this.dni = sc.nextLine().trim();
        System.out.print("Nombre: ");
        this.nombre = sc.nextLine().trim();
        System.out.print("Apellido: ");
        this.apellido = sc.nextLine().trim();
        System.out.print("Fecha de nacimiento (dd/mm/yyyy): ");
        this.fechaNacimiento = sc.nextLine().trim();
        System.out.print("Dirección: ");
        this.direccion = sc.nextLine().trim();
        System.out.print("Ciudad: ");
        this.ciudad = sc.nextLine().trim();
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Persona))
            return false;
        Persona persona = (Persona) o;
        return Objects.equals(dni, persona.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni);
    }
}