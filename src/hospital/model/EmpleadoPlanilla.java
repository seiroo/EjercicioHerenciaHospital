
import java.util.Scanner;

public class EmpleadoPlanilla extends Empleado {
    private double salarioMensual;
    private double porcentajeAdicionalHoraExtra;

    public EmpleadoPlanilla() {
    }

    @Override
    public void registrarDatos(Scanner sc) {
        System.out.println("== Registrar Empleado por Planilla ==");
        super.registrarDatos(sc);
        while (true) {
            System.out.print("Salario mensual: ");
            String s = sc.nextLine().trim();
            try {
                this.salarioMensual = Double.parseDouble(s);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número para salario.");
            }
        }
        while (true) {
            System.out.print("Porcentaje adicional por hora extra (ej: 0.25 para 25%): ");
            String p = sc.nextLine().trim();
            try {
                this.porcentajeAdicionalHoraExtra = Double.parseDouble(p);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número decimal.");
            }
        }
    }

    @Override
    public void imprimirDatosPersona(String encabezado) {
        super.imprimirDatosPersona(encabezado);
        System.out.println("Salario mensual: " + salarioMensual);
        System.out.println("Porcentaje adicional por hora extra: " + porcentajeAdicionalHoraExtra);
        System.out.println("---------------------------------");
    }
}