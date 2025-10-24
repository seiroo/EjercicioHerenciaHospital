
import java.util.Scanner;

public class Procesos {
    private ModeloDatos miModelo;
    private Scanner sc;

    public Procesos() {
        miModelo = new ModeloDatos();
        sc = new Scanner(System.in);
        mostrarMenu();
    }

    private void mostrarMenu() {
        while (true) {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Registrar Paciente");
            System.out.println("2. Registrar Empleado");
            System.out.println("3. Registrar Médico");
            System.out.println("4. Registrar Cita Médica");
            System.out.println("5. Imprimir Pacientes");
            System.out.println("6. Imprimir Empleados Eventuales");
            System.out.println("7. Imprimir Empleados por Planilla (incluye Médicos)");
            System.out.println("8. Imprimir Médicos");
            System.out.println("9. Imprimir Citas Médicas");
            System.out.println("10. Consultar persona por DNI");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            String op = sc.nextLine().trim();
            switch (op) {
                case "1":
                    registrarPaciente();
                    break;
                case "2":
                    registrarEmpleado();
                    break;
                case "3":
                    registrarMedico();
                    break;
                case "4":
                    registrarCita();
                    break;
                case "5":
                    miModelo.imprimirPacientes();
                    break;
                case "6":
                    miModelo.imprimirEmpleadosEventuales();
                    break;
                case "7":
                    miModelo.imprimirEmpleadosPlanillaIncluyeMedicos();
                    break;
                case "8":
                    miModelo.imprimirMedicos();
                    break;
                case "9":
                    miModelo.imprimirCitas();
                    break;
                case "10":
                    consultarPorDNI();
                    break;
                case "0":
                    System.out.println("Saliendo. ¡Hasta luego!");
                    sc.close();
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void registrarPaciente() {
        Paciente p = new Paciente();
        p.registrarDatos(sc);
        boolean ok = miModelo.registrarPaciente(p);
        if (!ok) {
            System.out.println("No se pudo registrar: ya existe un paciente con ese DNI.");
        } else {
            System.out.println("Paciente registrado correctamente.");
        }
    }

    private void registrarEmpleado() {
        System.out.println("Tipo de empleado: 1) Eventual  2) Por Planilla");
        System.out.print("Seleccione: ");
        String t = sc.nextLine().trim();
        if (t.equals("1")) {
            EmpleadoEventual ee = new EmpleadoEventual();
            ee.registrarDatos(sc);
            boolean ok = miModelo.registrarEmpleadoEventual(ee);
            if (!ok)
                System.out.println("No se pudo registrar: ya existe un empleado eventual con ese DNI.");
            else
                System.out.println("Empleado eventual registrado.");
        } else if (t.equals("2")) {
            EmpleadoPlanilla ep = new EmpleadoPlanilla();
            ep.registrarDatos(sc);
            boolean ok = miModelo.registrarEmpleadoPlanilla(ep);
            if (!ok)
                System.out.println("No se pudo registrar: ya existe un empleado por planilla con ese DNI.");
            else
                System.out.println("Empleado por planilla registrado.");
        } else {
            System.out.println("Opción inválida.");
        }
    }

    private void registrarMedico() {
        Medico m = new Medico();
        m.registrarDatos(sc);
        boolean ok = miModelo.registrarMedico(m);
        if (!ok) {
            System.out.println("No se pudo registrar: ya existe un médico con ese DNI.");
        } else {
            System.out.println("Médico registrado correctamente.");
        }
    }

    private void registrarCita() {
        System.out.println("== Registrar Cita Médica ==");
        System.out.print("DNI del paciente: ");
        String dniPaciente = sc.nextLine().trim();
        Paciente p = miModelo.consultarPaciente(dniPaciente);
        if (p == null) {
            System.out.println("Paciente no encontrado. Debe registrar al paciente primero.");
            return;
        }
        System.out.print("DNI del médico: ");
        String dniMedico = sc.nextLine().trim();
        Medico m = miModelo.consultarMedico(dniMedico);
        if (m == null) {
            System.out.println("Médico no encontrado. Debe registrar al médico primero.");
            return;
        }
        System.out.print("Servicio: ");
        String servicio = sc.nextLine().trim();
        System.out.print("Fecha (dd/mm/yyyy): ");
        String fecha = sc.nextLine().trim();
        System.out.print("Hora (HH:MM): ");
        String hora = sc.nextLine().trim();

        CitaMedica cita = new CitaMedica(p, m, fecha, hora, servicio);
        miModelo.registrarCita(cita);
        System.out.println("Cita registrada.");
    }

    private void consultarPorDNI() {
        System.out.print("Ingrese DNI a consultar: ");
        String dni = sc.nextLine().trim();

        Paciente p = miModelo.consultarPaciente(dni);
        if (p != null) {
            p.imprimirDatosPersona("Paciente encontrado:");
            return;
        }
        EmpleadoEventual ee = miModelo.consultarEmpleadoEventual(dni);
        if (ee != null) {
            ee.imprimirDatosPersona("Empleado eventual encontrado:");
            return;
        }
        EmpleadoPlanilla ep = miModelo.consultarEmpleadoPlanilla(dni);
        if (ep != null) {

            if (ep instanceof Medico) {
                ((Medico) ep).imprimirDatosPersona("Médico (por planilla) encontrado:");
            } else {
                ep.imprimirDatosPersona("Empleado por planilla encontrado:");
            }
            return;
        }
        System.out.println("No se encontró ninguna persona con ese DNI.");
    }

    public static void main(String[] args) {
        new Procesos();
    }
}