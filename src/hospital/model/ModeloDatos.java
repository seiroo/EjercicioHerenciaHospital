
import java.util.*;

public class ModeloDatos {

    private Map<String, Paciente> mapaPacientes;
    private Map<String, EmpleadoEventual> mapaEmpleadosEventuales;
    private Map<String, EmpleadoPlanilla> mapaEmpleadosPlanilla;
    private Map<String, Medico> mapaMedicos;
    private List<CitaMedica> listaCitas;

    public ModeloDatos() {
        mapaPacientes = new HashMap<>();
        mapaEmpleadosEventuales = new HashMap<>();
        mapaEmpleadosPlanilla = new HashMap<>();
        mapaMedicos = new HashMap<>();
        listaCitas = new ArrayList<>();
    }

    public boolean registrarPaciente(Paciente p) {
        if (p == null || p.getDni() == null)
            return false;
        if (mapaPacientes.containsKey(p.getDni()))
            return false;
        mapaPacientes.put(p.getDni(), p);
        return true;
    }

    public boolean registrarEmpleadoEventual(EmpleadoEventual e) {
        if (e == null || e.getDni() == null)
            return false;
        if (mapaEmpleadosEventuales.containsKey(e.getDni()))
            return false;
        mapaEmpleadosEventuales.put(e.getDni(), e);
        return true;
    }

    public boolean registrarEmpleadoPlanilla(EmpleadoPlanilla e) {
        if (e == null || e.getDni() == null)
            return false;
        if (mapaEmpleadosPlanilla.containsKey(e.getDni()))
            return false;
        mapaEmpleadosPlanilla.put(e.getDni(), e);
        return true;
    }

    public boolean registrarMedico(Medico m) {
        if (m == null || m.getDni() == null)
            return false;
        if (mapaMedicos.containsKey(m.getDni()))
            return false;

        mapaMedicos.put(m.getDni(), m);
        mapaEmpleadosPlanilla.put(m.getDni(), m);
        return true;
    }

    public void registrarCita(CitaMedica c) {
        if (c != null)
            listaCitas.add(c);
    }

    public Paciente consultarPaciente(String dni) {
        return mapaPacientes.get(dni);
    }

    public EmpleadoEventual consultarEmpleadoEventual(String dni) {
        return mapaEmpleadosEventuales.get(dni);
    }

    public EmpleadoPlanilla consultarEmpleadoPlanilla(String dni) {
        return mapaEmpleadosPlanilla.get(dni);
    }

    public Medico consultarMedico(String dni) {
        return mapaMedicos.get(dni);
    }

    public void imprimirPacientes() {
        if (mapaPacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
            return;
        }
        System.out.println("==== LISTA DE PACIENTES ====");
        for (Paciente p : mapaPacientes.values()) {
            p.imprimirDatosPersona("Paciente:");
        }
    }

    public void imprimirEmpleadosEventuales() {
        if (mapaEmpleadosEventuales.isEmpty()) {
            System.out.println("No hay empleados eventuales registrados.");
            return;
        }
        System.out.println("==== EMPLEADOS EVENTUALES ====");
        for (EmpleadoEventual e : mapaEmpleadosEventuales.values()) {
            e.imprimirDatosPersona("Empleado eventual:");
        }
    }

    public void imprimirEmpleadosPlanillaIncluyeMedicos() {
        if (mapaEmpleadosPlanilla.isEmpty()) {
            System.out.println("No hay empleados por planilla registrados.");
            return;
        }
        System.out.println("==== EMPLEADOS POR PLANILLA ====");
        for (EmpleadoPlanilla e : mapaEmpleadosPlanilla.values()) {

            if (e instanceof Medico) {
                System.out.println("---- MÉDICO (también aparece como empleado por planilla) ----");
                ((Medico) e).imprimirDatosPersona("Médico:");
            } else {
                e.imprimirDatosPersona("Empleado por planilla:");
            }
        }
    }

    public void imprimirMedicos() {
        if (mapaMedicos.isEmpty()) {
            System.out.println("No hay médicos registrados.");
            return;
        }
        System.out.println("==== MÉDICOS ====");
        for (Medico m : mapaMedicos.values()) {
            m.imprimirDatosPersona("Médico:");
        }
    }

    public void imprimirCitas() {
        if (listaCitas.isEmpty()) {
            System.out.println("No hay citas registradas.");
            return;
        }
        System.out.println("==== CITAS MÉDICAS ====");
        for (CitaMedica c : listaCitas) {
            c.imprimirCita();
        }
    }

    public Map<String, Paciente> getMapaPacientes() {
        return mapaPacientes;
    }

    public Map<String, EmpleadoEventual> getMapaEmpleadosEventuales() {
        return mapaEmpleadosEventuales;
    }

    public Map<String, EmpleadoPlanilla> getMapaEmpleadosPlanilla() {
        return mapaEmpleadosPlanilla;
    }

    public Map<String, Medico> getMapaMedicos() {
        return mapaMedicos;
    }

    public List<CitaMedica> getListaCitas() {
        return listaCitas;
    }
}