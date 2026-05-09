public class Paciente {

    private final String nome;
    private final String cpf;
    private String email;
    private String telefone;
    private String endereco;
    private boolean ativo;

    public Paciente(String nome, String cpf) {

        this.nome = nome;
        this.cpf = cpf;
        this.ativo = true;

    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

}