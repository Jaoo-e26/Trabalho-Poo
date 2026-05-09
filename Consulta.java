public class Consulta {

    private final String data;
    private final Paciente paciente;
    private final Profissional profissional;

    public Consulta(String data, Paciente paciente, Profissional profissional) {

        this.data = data;
        this.paciente = paciente;
        this.profissional = profissional;

    }

    public String getData() {
        return data;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public Profissional getProfissional() {
        return profissional;
    }

}