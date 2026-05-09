import java.util.Scanner;

public class SistemaClinica<Pagamento, Profissional> {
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

    private void menuPagamentos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'menuPagamentos'");
    }

    private void menuAtendimentos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'menuAtendimentos'");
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