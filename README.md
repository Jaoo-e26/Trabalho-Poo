# Sistema Clínica - Projeto Poo*

Projeto desenvolvido em Java para gerenciamento básico de uma clínica médica.

## 📚 Descrição

O sistema foi criado com o objetivo de simular o funcionamento básico de uma clínica, permitindo o gerenciamento de:

- Pacientes
- Profissionais
- Consultas
- Atendimentos
- Pagamentos
- Relatórios

O projeto foi desenvolvido utilizando conceitos básicos de:

- Programação Orientada a Objetos (POO)
- Arrays
- Estruturas condicionais
- Estruturas de repetição
- Menus interativos no terminal

---

# 🛠️ Tecnologias utilizadas

- Java
- IDE online / VS Code / IntelliJ

---

4. Função de cada classe
Main.java
É o ponto de entrada do programa.
Ele cria um objeto da classe SistemaClinica e chama o método iniciar().


SistemaClinica.java
É a classe central do sistema.
Ela contém:
O menu principal;
Os submenus;
Os arrays que armazenam os dados;
Os contadores de pacientes, profissionais, consultas, atendimentos e pagamentos;
Métodos para registrar, listar, buscar e cancelar informações.


Paciente.java
Representa um paciente da clínica.
A classe armazena informações como:
Nome;
CPF;
E-mail;
Telefone;
Endereço;
Status ativo ou inativo.
O paciente é criado com nome e CPF.


Profissional.java
Representa um profissional da clínica.
A classe armazena:
Nome;
Especialidade.
Essas informações são usadas nos atendimentos e consultas.

Consulta.java
Representa uma consulta agendada.
A classe armazena:
Data da consulta;
Paciente;
Profissional.
A consulta relaciona um paciente a um profissional em uma data específica.


Atendimento.java
Representa um atendimento realizado na clínica.
A classe armazena:
Paciente;
Profissional;
Data;
Descrição do atendimento;
Status do atendimento.


Pagamento.java
Representa um pagamento feito por um paciente.
A classe armazena:
Paciente;
Valor;
Forma de pagamento;
Status do pagamento;
Data do pagamento.

5. Menu de pacientes
O menu de pacientes permite:
Cadastrar paciente mínimo;
Cadastrar paciente completo;
Complementar cadastro;
Desativar paciente;
Listar pacientes;
Buscar paciente por CPF.

6. Menu de atendimentos
O menu de atendimentos permite:
Registrar atendimento;
Cancelar atendimento;
Listar atendimentos.
Para registrar um atendimento, o sistema solicita:
CPF do paciente;
Profissional responsável;
Data;
Descrição ou observações.

7. Menu de pagamentos
O menu de pagamentos permite:
Registrar pagamento;
Cancelar pagamento;
Listar pagamentos.
Para registrar um pagamento, o sistema solicita:
CPF do paciente;
Valor;
Forma de pagamento;
Data do pagamento.

9. Armazenamento dos dados
Os dados são armazenados em arrays com tamanho fixo.
O array guarda os pacientes, e o contador qtdPacientes indica quantos pacientes já foram cadastrados.
Esse mesmo padrão é usado para profissionais, consultas, atendimentos e pagamentos.
10. Entrada de dados
O sistema usa a classe Scanner para ler as informações digitadas pelo usuário no terminal.
Com isso, o sistema consegue ler textos, números inteiros e valores decimais digitados pelo usuário.

11. Controle de fluxo
O sistema usa estruturas condicionais e de repetição.
São utilizados:
while, para manter os menus funcionando;
if/else, para verificar opções;
switch, para controlar o menu principal;
for, para percorrer arrays.

# 📁 Estrutura do projeto

```text
SistemaClinica.java
Paciente.java
Profissional.java
Consulta.java
Atendimento.java
Pagamento.java
Main.java




