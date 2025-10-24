
import java.util.Scanner;

public class EmpleadoEventual extends Empleado {
    private double honorariosPorHora;
    private String fechaTerminoContrato;

    public EmpleadoEventual() {
    }

    @Override
    public void registrarDatos(Scanner sc) {
        System.out.println("== Registrar Empleado Eventual ==");
        super.registrarDatos(sc);
        while (true) {
            System.out.print("Honorarios por hora: ");
            String h = sc.nextLine().trim();
            try {
                this.honorariosPorHora = Double.parseDouble(h);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número válido.");
            }
        }
        System.out.print("Fecha término contrato (dd/mm/yyyy): ");
        this.fechaTerminoContrato = sc.nextLine().trim();
    }

    @Override
    public void imprimirDatosPersona(String encabezado) {
        super.imprimirDatosPersona(encabezado);
        System.out.println("Honorarios por hora: " + honorariosPorHora);
        System.out.println("Fecha término contrato: " + fechaTerminoContrato);
        System.out.println("---------------------------------");
    }
}