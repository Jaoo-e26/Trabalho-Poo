// Aqui eu criei a classe Atendimento que representa um atendimento médico realizado na clínica
// Ela relaciona um paciente com um profissional em uma data específica
// Pensei nisso porque um atendimento sempre envolve essas duas partes obrigatoriamente
public class Atendimento {

    // Aqui eu criei um enum para representar os possíveis status de um atendimento
    // Usei enum pelo mesmo motivo da classe Pagamento que é garantir valores fixos e seguros
    // Um atendimento pode ter sido realizado, cancelado ou estar aguardando ser feito
    public enum StatusAtendimento {
        REALIZADO, CANCELADO, AGUARDANDO
    }

    // Abaixo estão os atributos da classe Atendimento
    // Usei final nos atributos que não devem ser alterados depois que o atendimento for criado

    // Aqui guardo o paciente que foi atendido
    private final Paciente paciente;

    // Aqui guardo o profissional que realizou o atendimento
    private final Profissional profissional;

    // Aqui guardo a data em que o atendimento aconteceu
    private final String data;

    // Aqui guardo a descrição ou observações do atendimento
    // Não é final porque pode ser necessário corrigir ou complementar a descrição depois
    private String descricao;

    // Aqui guardo o status do atendimento e também não é final
    // porque ele pode mudar como por exemplo quando um atendimento é cancelado
    private StatusAtendimento status;

    // Aqui está o construtor que recebe todos os dados necessários para registrar um atendimento
    // Decidi que o status inicial sempre vai ser REALIZADO porque quando registramos
    // um atendimento no sistema ele já aconteceu naquele momento
    public Atendimento(Paciente paciente, Profissional profissional, String data, String descricao) {
        this.paciente = paciente;
        this.profissional = profissional;
        this.data = data;
        this.descricao = descricao;
        // Aqui defino o status como REALIZADO automaticamente no momento da criação do objeto
        this.status = StatusAtendimento.REALIZADO;
    }

    // Abaixo estão os getters que permitem acessar os atributos de fora da classe
    // Eles são necessários por causa do encapsulamento já que os atributos são private

    public Paciente getPaciente()           { return paciente; }
    public Profissional getProfissional()   { return profissional; }
    public String getData()                 { return data; }
    public String getDescricao()            { return descricao; }
    public StatusAtendimento getStatus()    { return status; }

    // Aqui estão os setters apenas para os atributos que podem ser alterados depois da criação
    // A descrição pode ser alterada caso o profissional queira complementar as observações
    public void setDescricao(String d)      { this.descricao = d; }

    // O status pode ser alterado por exemplo quando um atendimento precisar ser cancelado
    public void setStatus(StatusAtendimento s) { this.status = s; }
}
