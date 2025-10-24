
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Paciente extends Persona {
    private String numeroHistoriaClinica;
    private String sexo;
    private String grupoSanguineo;
    private List<String> alergias;

    public Paciente() {
        alergias = new ArrayList<>();
    }

    public Paciente(String dni) {
        this();
        this.dni = dni;
    }

    @Override
    public void registrarDatos(Scanner sc) {
        System.out.println("== Registrar Paciente ==");
        super.registrarDatos(sc);

        while (true) {
            System.out.print("Número de historia clínica (numérico): ");
            String entrada = sc.nextLine().trim();
            try {

                Integer.parseInt(entrada);
                this.numeroHistoriaClinica = entrada;
                break;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Debe ingresar un número. Intente de nuevo.");
            }
        }
        System.out.print("Sexo: ");
        this.sexo = sc.nextLine().trim();
        System.out.print("Grupo sanguíneo: ");
        this.grupoSanguineo = sc.nextLine().trim();

        System.out.print("¿Tiene alergias? (s/n): ");
        String r = sc.nextLine().trim().toLowerCase();
        if (r.equals("s") || r.equals("si")) {
            while (true) {
                System.out.print("Nombre del medicamento al que es alérgico (o ENTER para terminar): ");
                String med = sc.nextLine().trim();
                if (med.isEmpty())
                    break;
                alergias.add(med);
            }
        }
        System.out.println("Paciente registrado.");
    }

    @Override
    public void imprimirDatosPersona(String encabezado) {
        super.imprimirDatosPersona(encabezado);
        System.out.println("Historia clínica: " + numeroHistoriaClinica);
        System.out.println("Sexo: " + sexo);
        System.out.println("Grupo sanguíneo: " + grupoSanguineo);
        System.out.print("Alergias: ");
        if (alergias.isEmpty()) {
            System.out.println("Ninguna");
        } else {
            System.out.println(String.join(", ", alergias));
        }
        System.out.println("---------------------------------");
    }

    public String getNumeroHistoriaClinica() {
        return numeroHistoriaClinica;
    }
}