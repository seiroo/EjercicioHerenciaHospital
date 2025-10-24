
public class CitaMedica {
    private Paciente paciente;
    private Medico medico;
    private String fecha;
    private String hora;
    private String servicio;

    public CitaMedica(Paciente paciente, Medico medico, String fecha, String hora, String servicio) {
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.hora = hora;
        this.servicio = servicio;
    }

    public void imprimirCita() {
        System.out.println("---- CITA MÉDICA ----");
        System.out.println("Paciente: " + paciente.getNombre() + " " + paciente.getApellido() + " (DNI: "
                + paciente.getDni() + ")");
        System.out.println(
                "Médico: " + medico.getNombre() + " " + medico.getApellido() + " (DNI: " + medico.getDni() + ")");
        System.out.println(
                "Especialidad: " + medico.getEspecialidad() + " | Consultorio: " + medico.getNumeroConsultorio());
        System.out.println("Servicio: " + servicio);
        System.out.println("Fecha: " + fecha + " | Hora: " + hora);
        System.out.println("---------------------");
    }
}