
import java.util.Scanner;

public class Medico extends EmpleadoPlanilla {
    private String especialidad;
    private String numeroConsultorio;

    public Medico() {
    }

    @Override
    public void registrarDatos(Scanner sc) {
        System.out.println("== Registrar Médico ==");
        super.registrarDatos(sc);
        System.out.print("Especialidad: ");
        this.especialidad = sc.nextLine().trim();
        System.out.print("Número de consultorio: ");
        this.numeroConsultorio = sc.nextLine().trim();
    }

    @Override
    public void imprimirDatosPersona(String encabezado) {
        super.imprimirDatosPersona(encabezado);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Consultorio: " + numeroConsultorio);
        System.out.println("---------------------------------");
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getNumeroConsultorio() {
        return numeroConsultorio;
    }
}
