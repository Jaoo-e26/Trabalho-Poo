public class Profissional {

    private final String nome;
    private final String especialidade;

    public Profissional(String nome, String especialidade) {

        this.nome = nome;
        this.especialidade = especialidade;

    }

    public String getNome() {
        return nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

}