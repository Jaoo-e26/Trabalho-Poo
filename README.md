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

## 4. Função de cada classe

### Main.java

É o ponto de entrada do programa.

Essa classe cria um objeto da classe `SistemaClinica` e chama o método `iniciar()`, responsável por executar o sistema.

---

### SistemaClinica.java

É a classe central do sistema.

Ela contém:

- Menu principal;
- Submenus;
- Arrays responsáveis pelo armazenamento dos dados;
- Contadores de pacientes, profissionais, consultas, atendimentos e pagamentos;
- Métodos para registrar, listar, buscar e cancelar informações.

Essa classe concentra a maior parte da lógica de funcionamento do sistema.

---

### Paciente.java

Representa um paciente da clínica.

A classe armazena informações como:

- Nome;
- CPF;
- E-mail;
- Telefone;
- Endereço;
- Status ativo ou inativo.

O paciente é criado inicialmente com nome e CPF, podendo ter seu cadastro complementado posteriormente.

---

### Profissional.java

Representa um profissional da clínica.

A classe armazena:

- Nome;
- Especialidade.

Essas informações são utilizadas no cadastro de consultas e atendimentos.

---

### Consulta.java

Representa uma consulta agendada.

A classe armazena:

- Data da consulta;
- Paciente;
- Profissional.

A consulta relaciona um paciente a um profissional em uma data específica.

---

### Atendimento.java

Representa um atendimento realizado na clínica.

A classe armazena:

- Paciente;
- Profissional;
- Data;
- Descrição do atendimento;
- Status do atendimento.

---

### Pagamento.java

Representa um pagamento feito por um paciente.

A classe armazena:

- Paciente;
- Valor;
- Forma de pagamento;
- Status do pagamento;
- Data do pagamento.

---

## 5. Menu de pacientes

O menu de pacientes permite realizar as principais operações relacionadas ao cadastro e gerenciamento dos pacientes da clínica.

As opções disponíveis são:

- Cadastrar paciente mínimo;
- Cadastrar paciente completo;
- Complementar cadastro;
- Desativar paciente;
- Listar pacientes;
- Buscar paciente por CPF.

---

## 6. Menu de atendimentos

O menu de atendimentos permite registrar, cancelar e listar os atendimentos realizados na clínica.

As opções disponíveis são:

- Registrar atendimento;
- Cancelar atendimento;
- Listar atendimentos.

Para registrar um atendimento, o sistema solicita:

- CPF do paciente;
- Profissional responsável;
- Data;
- Descrição ou observações do atendimento.

---

## 7. Menu de pagamentos

O menu de pagamentos permite registrar, cancelar e listar os pagamentos feitos pelos pacientes.

As opções disponíveis são:

- Registrar pagamento;
- Cancelar pagamento;
- Listar pagamentos.

Para registrar um pagamento, o sistema solicita:

- CPF do paciente;
- Valor;
- Forma de pagamento;
- Data do pagamento.

---

## 9. Armazenamento dos dados

Os dados do sistema são armazenados em arrays com tamanho fixo.

Por exemplo, o array de pacientes guarda os pacientes cadastrados, enquanto o contador `qtdPacientes` indica quantos pacientes já foram registrados no sistema.

Esse mesmo padrão é utilizado para:

- Profissionais;
- Consultas;
- Atendimentos;
- Pagamentos.

Cada conjunto de dados possui seu próprio array e seu respectivo contador.

---

## 10. Entrada de dados

O sistema utiliza a classe `Scanner` para ler as informações digitadas pelo usuário no terminal.

Com isso, o programa consegue receber diferentes tipos de dados, como:

- Textos;
- Números inteiros;
- Valores decimais.

A entrada de dados pelo terminal permite que o usuário interaja com os menus e cadastre informações no sistema.

---

## 11. Controle de fluxo

O sistema utiliza estruturas condicionais e de repetição para controlar seu funcionamento.

São utilizadas as seguintes estruturas:

- `while`, para manter os menus funcionando até que o usuário escolha sair;
- `if/else`, para verificar condições e validar opções;
- `switch`, para controlar as opções do menu principal;
- `for`, para percorrer os arrays e listar ou buscar informações.

Essas estruturas permitem que o sistema execute diferentes ações conforme as escolhas feitas pelo usuário.

# 📁 Estrutura do projeto

```text
SistemaClinica.java
Paciente.java
Profissional.java
Consulta.java
Atendimento.java
Pagamento.java
Main.java




