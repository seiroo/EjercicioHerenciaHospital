
import java.util.Scanner;

public class Empleado extends Persona {
    protected String codigoEmpleado;
    protected double horasExtras;
    protected String fechaIngreso;
    protected String area;
    protected String cargo;

    public Empleado() {
    }

    @Override
    public void registrarDatos(Scanner sc) {
        System.out.println("== Registrar Empleado ==");
        super.registrarDatos(sc);
        System.out.print("Código de empleado: ");
        this.codigoEmpleado = sc.nextLine().trim();

        while (true) {
            System.out.print("Número de horas extras (ej: 0, 2.5): ");
            String h = sc.nextLine().trim();
            try {
                this.horasExtras = Double.parseDouble(h);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número para horas extras.");
            }
        }
        System.out.print("Fecha de ingreso (dd/mm/yyyy): ");
        this.fechaIngreso = sc.nextLine().trim();
        System.out.print("Área: ");
        this.area = sc.nextLine().trim();
        System.out.print("Cargo: ");
        this.cargo = sc.nextLine().trim();
    }

    @Override
    public void imprimirDatosPersona(String encabezado) {
        super.imprimirDatosPersona(encabezado);
        System.out.println("Código empleado: " + codigoEmpleado);
        System.out.println("Horas extras: " + horasExtras);
        System.out.println("Fecha ingreso: " + fechaIngreso);
        System.out.println("Área: " + area);
        System.out.println("Cargo: " + cargo);
    }

    public String getCodigoEmpleado() {
        return codigoEmpleado;
    }
}
