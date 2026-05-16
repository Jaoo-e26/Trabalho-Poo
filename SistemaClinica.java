import java.util.Scanner;

// Aqui eu removi os generics <Pagamento e Profissional> que estavam na declaração da classe
// Eu precisei remover porque o Java estava confundindo os nomes dos generics com os nomes
// das classes concretas que eu criei e isso causaria erro de compilação
public class SistemaClinica {
    //Abaixo, é apenas para ler o que o usuário digitar.
    public Scanner scanner = new Scanner(System.in);
    //Abaixo, criei um array de pacientes. Basicamente, a quantidade de pacientes que o sistema consegue armazenar.
    public Paciente[] pacientes = new Paciente[100];
    //Abaixo, uma variável que guarda quantos pacientes foram cadastrados até agora.
    public int qtdPacientes = 0;
    //Abaixo, um array que armazena até 50 profissionais.
    public Profissional[] profissionais = new Profissional[50];
    //Abaixo, uma variável que guarda quantos profissionais foram cadastrados
    public int qtdProfissionais = 0;
    //Abaixo, um array para armazenar até 200 consultas.
    public Consulta[] consultas = new Consulta[200];
    //Abaixo, uma variável que armazena a quantidade de consultas
    public int qtdConsultas = 0;
    //Abaixo, um array para armazenar até 200 pagamentos.
    public Pagamento[] pagamentos = new Pagamento[200];
    //Abaixo, uma variável que armazena a quantidade de pagamentos.
    public int qtdPagamentos = 0;
    //Abaixo, um array para armazenar até 200 atendimentos.
    public Atendimento[] atendimentos = new Atendimento[200];
    //Abaixo, uma variável que armazena a quantidade de atendimentos registrados.
    public int qtdAtendimentos = 0;


    public void iniciar() {
        //Abaixo, uma variável que armazena o número digitado pelo usuário. O avalor inicial é -1 para ser diferente de 0
        //Diferente de 0, porque o loop while logo abaixo vai funcionar enquanto essa variável opcao for diferente de 0
        int opcao = -1;
        //Abaixo, o loop while mantém o sistema funcionando enquanto o usuário não escolher a opcao 0
        while (opcao != 0) {

            System.out.println("\n===== CLÍNICA VIDAPLENA =====");

            System.out.println("1. Pacientes");

            System.out.println("2. Profissionais");

            System.out.println("3. Consultas");

            System.out.println("4. Atendimentos");

            System.out.println("5. Pagamentos");

            System.out.println("6. Relatórios");

            System.out.println("0. Encerrar");

            System.out.print("Escolha uma opção: ");
            //Abaixo, serve pra ler o número que o usuário digitou e armazena na variável opcao
            opcao = scanner.nextInt();
            //Abaixo, usei pra evitar que o Java "pule" a leitura por causa da quebra de linha gerada quando o usuário aperta Enter
            scanner.nextLine();
            //As condicionais abaixo são para verificar qual o número digitado.
            if (opcao == 1) {

                menuPacientes();

            } else if (opcao == 2) {

                menuProfissionais();

            } else if (opcao == 3) {

                menuConsultas();

            } else if (opcao == 4) {

                menuAtendimentos();

            } else if (opcao == 5) {

                menuPagamentos();

            } else if (opcao == 6) {

                menuRelatorios();

            } else if (opcao == 0) {

                System.out.println("Sistema encerrado.");

            } else {

                System.out.println("Opção inválida.");

            }

        }

    }

    private void menuRelatorios() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'menuRelatorios'");
    }

    // Aqui está o submenu de pagamentos que segue a mesma lógica dos outros menus do sistema
    // Ele exibe as opções disponíveis e redireciona para o método correspondente
    private void menuPagamentos() {
        //Mesma lógica do iniciar()
        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== PAGAMENTOS =====");

            System.out.println("1. Registrar pagamento");

            System.out.println("2. Cancelar pagamento");

            System.out.println("3. Listar pagamentos");

            System.out.println("0. Voltar");

            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            scanner.nextLine();

            if (opcao == 1) {

                registrarPagamento();

            } else if (opcao == 2) {

                cancelarPagamento();

            } else if (opcao == 3) {

                listarPagamentos();

            } else if (opcao == 0) {

                System.out.println("Voltando ao menu principal...");

            } else {

                System.out.println("Opção inválida.");

            }

        }

    }

    // Aqui está o método que registra um pagamento no sistema
    // Primeiro busco o paciente pelo CPF para garantir que ele existe antes de registrar qualquer coisa
    // Depois peço o valor e a forma de pagamento e crio um objeto da classe Pagamento
    private void registrarPagamento() {

        System.out.print("CPF do paciente: ");
        String cpf = scanner.nextLine();

        // Aqui uso o método auxiliar para buscar o paciente pelo CPF que ele digitou
        Paciente paciente = buscarPacientePorCpf(cpf);

        // Aqui verifico se o paciente foi encontrado antes de continuar
        // Se não foi encontrado não faz sentido registrar um pagamento para ele
        if (paciente == null) {
            System.out.println("Paciente não encontrado.");
            return;
        }

        System.out.print("Valor (ex: 150.00): R$ ");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Forma de pagamento:");
        System.out.println("1. Dinheiro");
        System.out.println("2. Cartão de Crédito");
        System.out.println("3. Cartão de Débito");
        System.out.println("4. PIX");
        System.out.print("Escolha: ");
        int forma = scanner.nextInt();
        scanner.nextLine();

        // Aqui uso uma variável para guardar a forma de pagamento escolhida
        // Decidi usar o enum FormaPagamento que está dentro da classe Pagamento
        Pagamento.FormaPagamento formaPagamento;

        // Aqui uso um switch para associar o número digitado à forma de pagamento correta
        switch (forma) {
            case 1: formaPagamento = Pagamento.FormaPagamento.DINHEIRO;       break;
            case 2: formaPagamento = Pagamento.FormaPagamento.CARTAO_CREDITO; break;
            case 3: formaPagamento = Pagamento.FormaPagamento.CARTAO_DEBITO;  break;
            case 4: formaPagamento = Pagamento.FormaPagamento.PIX;            break;
            default:
                // Aqui trato o caso de o usuário digitar um número inválido
                // Decidi registrar como Dinheiro por padrão para não bloquear o fluxo
                System.out.println("Forma inválida. Registrando como Dinheiro.");
                formaPagamento = Pagamento.FormaPagamento.DINHEIRO;
        }

        System.out.print("Data do pagamento (dd/mm/aaaa): ");
        String data = scanner.nextLine();

        // Aqui crio o objeto Pagamento e armazeno no array na posição atual
        // Depois incremento o contador para a próxima posição ficar disponível
        pagamentos[qtdPagamentos] = new Pagamento(paciente, valor, formaPagamento, data);
        qtdPagamentos++;

        System.out.printf("Pagamento de R$ %.2f registrado com sucesso.%n", valor);

    }

    // Aqui está o método que cancela um pagamento já registrado
    // Primeiro listo os pagamentos do paciente e depois peço que ele escolha qual cancelar
    private void cancelarPagamento() {

        // Aqui verifico se existe algum pagamento registrado antes de continuar
        // Não faria sentido tentar cancelar se o array estiver vazio
        if (qtdPagamentos == 0) {
            System.out.println("Nenhum pagamento registrado.");
            return;
        }

        System.out.print("CPF do paciente: ");
        String cpf = scanner.nextLine();

        // Aqui uso uma variável para controlar se encontrei algum pagamento do paciente
        boolean encontrou = false;

        System.out.println("Pagamentos do paciente:");

        // Aqui percorro todo o array de pagamentos procurando os do paciente informado
        for (int i = 0; i < qtdPagamentos; i++) {
            Pagamento p = pagamentos[i];
            if (p.getPaciente().getCpf().equals(cpf)) {
                System.out.printf((i + 1) + ". [%s] R$ %.2f - %s - %s%n",
                        p.getStatus(), p.getValor(), p.getFormaPagamento(), p.getData());
                encontrou = true;
            }
        }

        // Aqui verifico se foi encontrado algum pagamento para esse CPF
        if (!encontrou) {
            System.out.println("Nenhum pagamento encontrado para esse CPF.");
            return;
        }

        System.out.print("Número do pagamento a cancelar: ");
        int idx = scanner.nextInt() - 1;
        scanner.nextLine();

        // Aqui verifico se o índice digitado é válido dentro do array
        if (idx < 0 || idx >= qtdPagamentos) {
            System.out.println("Índice inválido.");
            return;
        }

        // Aqui altero o status do pagamento para CANCELADO usando o setter da classe Pagamento
        pagamentos[idx].setStatus(Pagamento.StatusPagamento.CANCELADO);
        System.out.println("Pagamento cancelado.");

    }

    // Aqui está o método que lista todos os pagamentos registrados no sistema
    private void listarPagamentos() {

        // Aqui verifico se existe algum pagamento antes de tentar listar
        if (qtdPagamentos == 0) {
            System.out.println("Nenhum pagamento registrado.");
            return;
        }

        System.out.println("\n--- Lista de Pagamentos ---");

        // Aqui percorro o array até o limite de pagamentos cadastrados e exibo cada um
        for (int i = 0; i < qtdPagamentos; i++) {
            Pagamento p = pagamentos[i];
            System.out.printf((i + 1) + ". Paciente: %s | R$ %.2f | %s | %s | Data: %s%n",
                    p.getPaciente().getNome(), p.getValor(),
                    p.getFormaPagamento(), p.getStatus(), p.getData());
        }

    }

    // Aqui está o submenu de atendimentos que segue a mesma lógica dos outros menus
    private void menuAtendimentos() {
        //Mesma lógica do iniciar()
        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== ATENDIMENTOS =====");

            System.out.println("1. Registrar atendimento");

            System.out.println("2. Cancelar atendimento");

            System.out.println("3. Listar atendimentos");

            System.out.println("0. Voltar");

            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            scanner.nextLine();

            if (opcao == 1) {

                registrarAtendimento();

            } else if (opcao == 2) {

                cancelarAtendimento();

            } else if (opcao == 3) {

                listarAtendimentos();

            } else if (opcao == 0) {

                System.out.println("Voltando ao menu principal...");

            } else {

                System.out.println("Opção inválida.");

            }

        }

    }

    // Aqui está o método que registra um atendimento no sistema
    // Um atendimento sempre precisa de um paciente e de um profissional
    // Por isso verifico os dois antes de prosseguir com o registro
    private void registrarAtendimento() {

        // Aqui verifico se existe ao menos um profissional cadastrado
        // Sem profissional não é possível registrar um atendimento
        if (qtdProfissionais == 0) {
            System.out.println("Nenhum profissional cadastrado.");
            return;
        }

        System.out.print("CPF do paciente: ");
        String cpf = scanner.nextLine();

        // Aqui uso o método auxiliar para buscar o paciente pelo CPF
        Paciente paciente = buscarPacientePorCpf(cpf);

        // Aqui verifico se o paciente foi encontrado
        if (paciente == null) {
            System.out.println("Paciente não encontrado.");
            return;
        }

        // Aqui verifico se o paciente está ativo porque pacientes inativos não devem ser atendidos
        if (!paciente.isAtivo()) {
            System.out.println("Paciente inativo.");
            return;
        }

        // Aqui listo todos os profissionais cadastrados para o usuário escolher
        System.out.println("Profissionais disponíveis:");
        for (int i = 0; i < qtdProfissionais; i++) {
            System.out.println((i + 1) + ". " + profissionais[i].getNome()
                    + " - " + profissionais[i].getEspecialidade());
        }

        System.out.print("Escolha o número do profissional: ");
        // Aqui subtraio 1 do número digitado porque o array começa no índice 0
        // mas mostrei a lista começando do número 1 para o usuário
        int idx = scanner.nextInt() - 1;
        scanner.nextLine();

        // Aqui verifico se o índice escolhido é válido dentro do array de profissionais
        if (idx < 0 || idx >= qtdProfissionais) {
            System.out.println("Profissional inválido.");
            return;
        }

        System.out.print("Data do atendimento (dd/mm/aaaa): ");
        String data = scanner.nextLine();

        System.out.print("Descrição / observações: ");
        String descricao = scanner.nextLine();

        // Aqui crio o objeto Atendimento com todas as informações coletadas
        // e armazeno no array na posição atual incrementando o contador depois
        atendimentos[qtdAtendimentos] = new Atendimento(paciente, profissionais[idx], data, descricao);
        qtdAtendimentos++;

        System.out.println("Atendimento registrado com sucesso.");

    }

    // Aqui está o método que cancela um atendimento já registrado
    // A lógica é parecida com o cancelarPagamento mas trabalha com o array de atendimentos
    private void cancelarAtendimento() {

        // Aqui verifico se existe algum atendimento antes de continuar
        if (qtdAtendimentos == 0) {
            System.out.println("Nenhum atendimento registrado.");
            return;
        }

        System.out.print("CPF do paciente: ");
        String cpf = scanner.nextLine();

        // Aqui uso uma variável para controlar se encontrei algum atendimento do paciente
        boolean encontrou = false;

        System.out.println("Atendimentos do paciente:");

        // Aqui percorro o array de atendimentos procurando os que pertencem ao CPF informado
        for (int i = 0; i < qtdAtendimentos; i++) {
            Atendimento a = atendimentos[i];
            if (a.getPaciente().getCpf().equals(cpf)) {
                System.out.println((i + 1) + ". [" + a.getStatus() + "] "
                        + a.getData() + " - " + a.getProfissional().getNome()
                        + " - " + a.getDescricao());
                encontrou = true;
            }
        }

        // Aqui verifico se foi encontrado algum atendimento para esse CPF
        if (!encontrou) {
            System.out.println("Nenhum atendimento encontrado para esse CPF.");
            return;
        }

        System.out.print("Número do atendimento a cancelar: ");
        int idx = scanner.nextInt() - 1;
        scanner.nextLine();

        // Aqui verifico se o índice digitado é válido
        if (idx < 0 || idx >= qtdAtendimentos) {
            System.out.println("Índice inválido.");
            return;
        }

        // Aqui altero o status do atendimento para CANCELADO usando o setter da classe Atendimento
        atendimentos[idx].setStatus(Atendimento.StatusAtendimento.CANCELADO);
        System.out.println("Atendimento cancelado.");

    }

    // Aqui está o método que lista todos os atendimentos registrados no sistema
    private void listarAtendimentos() {

        // Aqui verifico se existe algum atendimento antes de tentar listar
        if (qtdAtendimentos == 0) {
            System.out.println("Nenhum atendimento registrado.");
            return;
        }

        System.out.println("\n--- Lista de Atendimentos ---");

        // Aqui percorro o array até o limite de atendimentos cadastrados e exibo cada um
        for (int i = 0; i < qtdAtendimentos; i++) {
            Atendimento a = atendimentos[i];
            System.out.println((i + 1) + ". Paciente: " + a.getPaciente().getNome()
                    + " | Profissional: " + a.getProfissional().getNome()
                    + " | Data: " + a.getData()
                    + " | Status: " + a.getStatus()
                    + " | Obs: " + a.getDescricao());
        }

    }

    private void menuConsultas() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'menuConsultas'");
    }

    private void menuProfissionais() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'menuProfissionais'");
    }

    //Aqui, começa o submenu de pacientes.
    public void menuPacientes() {
        //Mesma lógica do iniciar()
        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== PACIENTES =====");

            System.out.println("1. Cadastrar paciente mínimo");

            System.out.println("2. Cadastrar paciente completo");

            System.out.println("3. Complementar cadastro");

            System.out.println("4. Desativar paciente");

            System.out.println("5. Listar pacientes");

            System.out.println("6. Buscar paciente por CPF");

            System.out.println("0. Voltar");

            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            scanner.nextLine();

            if (opcao == 1) {

                cadastrarPacienteMinimo();

            } else if (opcao == 2) {

                cadastrarPacienteMinimo();

            } else if (opcao == 3) {

                complementarPaciente();

            } else if (opcao == 4) {

                desativarPaciente();

            } else if (opcao == 5) {

                menuPacientes();

            } else if (opcao == 6) {

                buscarPacienteNoMenu();

            } else if (opcao == 0) {

                System.out.println("Voltando ao menu principal...");

            } else {

                System.out.println("Opção inválida.");

            }

        }

    }

    private void buscarPacienteNoMenu() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPacienteNoMenu'");
    }

    private void complementarPaciente() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'complementarPaciente'");
    }

    private void cadastrarPacienteMinimo() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cadastrarPacienteMinimo'");
    }

    private void desativarPaciente() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'desativarPaciente'");
    }

    // Aqui está o método auxiliar que busca um paciente pelo CPF dentro do array de pacientes
    // Decidi criar esse método separado porque ele é usado tanto em pagamentos quanto em atendimentos
    // Então em vez de repetir o mesmo código nos dois lugares eu centralizei aqui
    public Paciente buscarPacientePorCpf(String cpf) {
        // Aqui percorro o array de pacientes comparando o CPF de cada um com o CPF informado
        for (int i = 0; i < qtdPacientes; i++) {
            if (pacientes[i].getCpf().equals(cpf)) {
                // Aqui retorno o paciente assim que encontrar para não continuar percorrendo o array
                return pacientes[i];
            }
        }
        // Aqui retorno null caso nenhum paciente com esse CPF seja encontrado
        return null;
    }

    public Pagamento[] getPagamentos() {
        return pagamentos;
    }

    public Profissional[] getProfissionais() {
        return profissionais;
    }

    public void setProfissionais(Profissional[] profissionais) {
        this.profissionais = profissionais;
    }
}
