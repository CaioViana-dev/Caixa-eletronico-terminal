# 💰 Caixa Eletrônico em Java

Projeto de um **caixa eletrônico desenvolvido em Java**, criado como prática dos conceitos fundamentais da linguagem e como exercício de organização de uma aplicação em múltiplas classes.

O sistema funciona pelo terminal e permite realizar operações bancárias básicas, como depósitos e saques, consultar o saldo e visualizar o histórico de transações.

Um dos principais objetivos do projeto foi ir além da execução em memória: o sistema possui **persistência em arquivos `.txt`**, permitindo salvar e recuperar o saldo e o histórico mesmo depois que o programa é encerrado.

---

## 📌 Funcionalidades

### 💵 Operações bancárias

* Realizar depósitos
* Realizar saques
* Consultar saldo
* Exibir histórico de transações
* Encerrar o programa salvando os dados

### 🔒 Validações

O sistema possui validações para evitar operações inválidas, incluindo:

* Entrada de opções do menu que não sejam números inteiros
* Opções inexistentes no menu
* Valores de depósito inválidos
* Valores de saque inválidos
* Tentativa de saque acima do saldo disponível
* Tentativa de saque com valor igual ou menor que zero

### 💾 Persistência de dados

O sistema utiliza arquivos de texto para manter os dados entre diferentes execuções.

São utilizados dois arquivos:

```text
Historico.txt
Saldo.txt
```

Ao iniciar o programa, os dados salvos anteriormente são carregados. Ao selecionar a opção **Salvar e sair**, o saldo e o histórico atual são gravados novamente nos arquivos.

---

## 🧱 Estrutura do projeto

O projeto foi dividido em classes de acordo com suas responsabilidades:

### `Main`

Responsável pelo fluxo principal da aplicação.

* Criação dos objetos
* Importação dos dados
* Exibição e controle do menu
* Direcionamento das opções escolhidas
* Salvamento dos dados ao encerrar o programa

### `Menu`

Responsável pela interação com o usuário através do terminal.

* Exibição das opções
* Leitura das opções escolhidas
* Entrada dos valores de depósito
* Entrada dos valores de saque
* Validação do tipo dos dados utilizando `Scanner`

### `Conta`

Responsável pelas informações e regras relacionadas à conta.

* Armazenamento do saldo
* Realização de depósitos
* Realização de saques
* Validação de saldo disponível
* Armazenamento do histórico de operações
* Exibição do saldo
* Exibição do histórico

O histórico é armazenado utilizando:

```java
List<String> historico = new ArrayList<>();
```

### `PersistenciaHistorico`

Responsável pela persistência dos dados da aplicação.

Utiliza:

* `BufferedWriter`
* `BufferedReader`
* `FileWriter`
* `FileReader`
* `IOException`

A classe possui métodos para:

* Salvar o histórico
* Importar o histórico
* Salvar o saldo
* Importar o saldo

---

## 🔄 Funcionamento da persistência

O fluxo de salvamento funciona da seguinte maneira:

```text
ArrayList
    ↓
BufferedWriter
    ↓
Historico.txt
```

Para o saldo:

```text
double
    ↓
String.valueOf()
    ↓
BufferedWriter
    ↓
Saldo.txt
```

Na inicialização, o processo é invertido:

```text
Historico.txt
    ↓
BufferedReader
    ↓
ArrayList
```

E para o saldo:

```text
Saldo.txt
    ↓
BufferedReader
    ↓
String
    ↓
Double.parseDouble()
    ↓
double
```

Dessa forma, os dados continuam disponíveis após o encerramento da aplicação.

---

## 🛠️ Tecnologias e recursos utilizados

* **Java**
* `Scanner`
* `ArrayList`
* `List`
* `BufferedReader`
* `BufferedWriter`
* `FileReader`
* `FileWriter`
* `try-catch`
* `IOException`
* `switch`
* `while`
* Métodos com parâmetros
* Métodos com retorno
* Classes e objetos

---

## 📚 Conceitos praticados

Durante o desenvolvimento foram praticados conceitos importantes da linguagem Java, principalmente:

### Classes e objetos

O projeto utiliza diferentes classes para separar as responsabilidades da aplicação.

```java
Conta conta = new Conta();
Menu menu = new Menu();
PersistenciaHistorico persistencia = new PersistenciaHistorico();
```

### Métodos com parâmetros

As operações recebem os valores necessários através de parâmetros.

```java
conta.Depositar(menu.Depositar());
conta.Sacar(menu.Sacar());
```

### Métodos com retorno

O menu retorna a opção escolhida pelo usuário:

```java
selecionar = menu.ExibirMenu();
```

Da mesma forma, o saldo armazenado no arquivo é recuperado através do retorno de um método:

```java
conta.saldo = persistencia.ImportarSaldo();
```

### Coleções

O histórico utiliza uma `List` implementada através de `ArrayList`:

```java
List<String> historico = new ArrayList<>();
```

### Tratamento de exceções

As operações de leitura e escrita de arquivos utilizam `try-catch` para tratar possíveis erros de I/O.

### Manipulação de arquivos

O projeto pratica leitura e escrita persistente utilizando as classes da API `java.io`.

---

## ▶️ Como executar

Clone o repositório:

```bash
git clone <URL_DO_REPOSITORIO>
```

Entre na pasta do projeto:

```bash
cd <NOME_DO_PROJETO>
```

Compile e execute a classe `Main` utilizando uma IDE ou o compilador Java.

Ao executar pela primeira vez, caso os arquivos de persistência ainda não existam, o programa utilizará os valores iniciais definidos na aplicação.

---

## 📋 Exemplo de utilização

Ao iniciar o programa:

```text
==========================================
Seja bem-vindo(a)! Selecione uma opção!

1. Depositar
2. Sacar
3. Verificar saldo
4. Exibir histórico de operações
5. Salvar e sair
==========================================
```

Após realizar algumas operações, o histórico poderá apresentar:

```text
Depósito: 500.0
Saque: 200.0
Depósito: 100.0
```

Ao selecionar **Salvar e sair**, essas informações são armazenadas em `Historico.txt` e o saldo atual é armazenado em `Saldo.txt`.

Ao executar o programa novamente, os dados são carregados automaticamente.

---

## 🎯 Objetivo do projeto

O objetivo principal foi transformar conceitos estudados em Java em uma aplicação funcional, praticando não apenas a sintaxe da linguagem, mas também a organização do código, comunicação entre classes, validação de entradas, tratamento de exceções e persistência de dados.

O projeto também serviu como exercício para compreender na prática a diferença entre **dados mantidos em memória durante a execução** e **dados persistidos para serem recuperados posteriormente**.

---

## 🚧 Próximos passos

Algumas melhorias que podem ser implementadas futuramente:

* Encapsular os atributos da classe `Conta`
* Melhorar o tratamento de erros de leitura dos arquivos
* Utilizar `try-with-resources` para gerenciamento dos arquivos
* Melhorar a formatação dos valores monetários
* Criar uma estrutura própria para representar cada transação
* Adicionar data e horário às operações
* Implementar múltiplas contas
* Adicionar autenticação
* Substituir a persistência em `.txt` por um banco de dados
* Criar uma interface gráfica

---

## 📖 Contexto

Este projeto faz parte da minha prática de programação em **Java**, com foco em aplicar os conteúdos estudados na faculdade através da construção de projetos próprios.

A ideia foi começar com uma aplicação relativamente simples e ir adicionando funcionalidades conforme novos conceitos eram aprendidos, evoluindo gradualmente a estrutura e a organização do código.
