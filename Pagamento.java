// Aqui eu criei a classe Pagamento que vai representar um pagamento feito por um paciente
// Ela guarda informações como o valor pago e a forma de pagamento escolhida
public class Pagamento {

    // Aqui eu criei um enum para representar as formas de pagamento possíveis
    // Usei enum porque assim eu evito erros de digitação que aconteceriam se eu usasse String
    // Por exemplo se eu usasse String alguém poderia digitar "dinheiro" ou "Dinheiro" e seria diferente
    // Com enum isso não acontece porque os valores são fixos e definidos aqui
    public enum FormaPagamento {
        DINHEIRO, CARTAO_CREDITO, CARTAO_DEBITO, PIX
    }

    // Aqui eu criei outro enum para representar o status do pagamento
    // Um pagamento pode estar pago, pendente ou cancelado
    // Também usei enum pelo mesmo motivo anterior que é evitar erros com Strings soltas
    public enum StatusPagamento {
        PAGO, PENDENTE, CANCELADO
    }

    // Abaixo estão os atributos da classe
    // Usei final nos atributos que não devem mudar depois que o pagamento for criado
    // Por exemplo o paciente e o valor não podem ser alterados depois do registro

    // Aqui guardo o paciente que realizou o pagamento
    private final Paciente paciente;

    // Aqui guardo o valor do pagamento
    private final double valor;

    // Aqui guardo a forma de pagamento escolhida pelo paciente
    private final FormaPagamento formaPagamento;

    // Aqui guardo o status do pagamento e ele não é final porque pode ser alterado depois
    // Por exemplo um pagamento pode ser cancelado depois de ser registrado
    private StatusPagamento status;

    // Aqui guardo a data em que o pagamento foi realizado
    private final String data;

    // Aqui está o construtor da classe
    // Ele recebe os dados necessários para criar um pagamento
    // Decidi que o status inicial sempre vai ser PAGO porque quando registramos um pagamento
    // ele já foi efetuado naquele momento pelo paciente
    public Pagamento(Paciente paciente, double valor, FormaPagamento formaPagamento, String data) {
        this.paciente = paciente;
        this.valor = valor;
        this.formaPagamento = formaPagamento;
        this.data = data;
        // Aqui defino o status como PAGO automaticamente no momento da criação
        this.status = StatusPagamento.PAGO;
    }

    // Abaixo estão os métodos getters que servem para acessar os atributos de fora da classe
    // Eles são necessários porque os atributos foram declarados como private
    // Isso é o conceito de encapsulamento que aprendi em aula

    public Paciente getPaciente()             { return paciente; }
    public double getValor()                  { return valor; }
    public FormaPagamento getFormaPagamento() { return formaPagamento; }
    public StatusPagamento getStatus()        { return status; }
    public String getData()                   { return data; }

    // Aqui está o único setter da classe que é o do status
    // Ele existe porque o status pode mudar depois do registro
    // Por exemplo quando um pagamento precisa ser cancelado
    public void setStatus(StatusPagamento s)  { this.status = s; }
}
