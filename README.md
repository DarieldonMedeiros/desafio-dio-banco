# 🏦 Sistema Bancário - Desafio DIO

Este projeto implementa um sistema bancário simples em Java, desenvolvido como parte do desafio da Digital Innovation One (DIO). O sistema demonstra conceitos fundamentais de Programação Orientada a Objetos (POO), incluindo herança, polimorfismo, encapsulamento e interfaces.

## 📋 Funcionalidades

- **Gestão de Clientes**: Criação e gerenciamento de clientes do banco
- **Contas Bancárias**: Suporte a dois tipos de conta:
  - Conta Corrente
  - Conta Poupança
- **Operações Financeiras**:
  - Depósito
  - Saque
  - Transferência entre contas
- **Gestão do Banco**: Cadastro e listagem de contas
- **Extratos**: Impressão de extratos personalizados por tipo de conta

## 🏗️ Arquitetura do Sistema

### Diagrama de Classes

```bash
IConta (interface)
    ↑
Conta (classe abstrata)
    ↑
    ├── ContaCorrente
    └── ContaPoupanca

Cliente
Banco
Main
```

### Estrutura do Projeto

```bash
src/
├── IConta.java          # Interface com operações bancárias
├── Conta.java           # Classe abstrata base
├── ContaCorrente.java   # Implementação de conta corrente
├── ContaPoupanca.java   # Implementação de conta poupança
├── Cliente.java         # Entidade cliente
├── Banco.java           # Gestão do banco e contas
└── Main.java            # Classe principal com exemplo de uso
```

## 🔧 Tecnologias Utilizadas

- **Java** - Linguagem de programação
- **POO** - Paradigma de programação orientada a objetos
- **IntelliJ IDEA** - Ambiente de desenvolvimento (baseado no arquivo .iml)

## 📚 Conceitos Demonstrados

### 1. **Herança**

- `ContaCorrente` e `ContaPoupanca` herdam de `Conta`
- Reutilização de código comum através da classe pai

### 2. **Polimorfismo**

- Método `imprimirExtrato()` implementado diferentemente em cada tipo de conta
- Interface `IConta` permite tratamento uniforme de diferentes tipos de conta

### 3. **Encapsulamento**

- Atributos privados com métodos getters/setters
- Controle de acesso através de modificadores de visibilidade

### 4. **Abstração**

- Classe `Conta` abstrata define comportamento comum
- Interface `IConta` define contrato para operações bancárias

### 5. **Composição**

- Classe `Banco` contém uma lista de `Conta`
- Classe `Conta` possui referência para `Cliente`

## 🚀 Como Executar

### Pré-requisitos

- Java Development Kit (JDK) 8 ou superior
- IDE Java (IntelliJ IDEA, Eclipse, VS Code, etc.)

### Execução

1. Clone ou baixe o projeto
2. Abra o projeto em sua IDE Java
3. Compile o projeto
4. Execute a classe `Main.java`

### Exemplo de Saída

```bash
=== Extrato da conta corrente: ===
Titular: Rebeca
Agência: 1
Conta: 1
Saldo: R$90,00

=== Extrato da conta poupança: ===
Titular: Darieldon
Agência: 1
Conta: 2
Saldo: R$10,00

Banco Bradesco
Titular: Rebeca
Agência: 1
Conta: 1
Titular: Darieldon
Agência: 1
Conta: 2
```

## 📖 Detalhes das Classes

### `IConta` (Interface)

Define o contrato para operações bancárias:

- `sacar(double valor)`
- `depositar(double valor)`
- `transferir(double valor, Conta contaDestino)`
- `imprimirExtrato()`

### `Conta` (Classe Abstrata)

Classe base que implementa `IConta`:

- **Atributos**: agência, número, saldo, cliente
- **Funcionalidades**: operações básicas de saque, depósito e transferência
- **Validação**: verifica saldo suficiente antes de transferências

### `ContaCorrente` e `ContaPoupanca`

Classes concretas que estendem `Conta`:

- Implementam `imprimirExtrato()` com formatação específica
- Herdam todas as funcionalidades da classe pai

### `Cliente`

Entidade simples para representar clientes:

- Atributo: nome
- Métodos: getter/setter e toString()

### `Banco`

Gerencia o banco e suas contas:

- **Funcionalidades**: adicionar contas e imprimir lista de contas
- **Composição**: mantém lista de contas

## 🎯 Objetivos do Desafio

Este projeto demonstra a aplicação prática de conceitos fundamentais de POO:

1. **Abstração**: Uso de interfaces e classes abstratas
2. **Herança**: Reutilização de código através de herança
3. **Polimorfismo**: Diferentes implementações do mesmo método
4. **Encapsulamento**: Controle de acesso aos atributos
5. **Composição**: Relacionamento entre classes

## 📝 Melhorias Futuras

- Implementar validações mais robustas
- Adicionar sistema de logs
- Implementar persistência de dados
- Adicionar mais tipos de conta
- Implementar sistema de autenticação
- Adicionar testes unitários

## 👨‍💻 Autor

Desenvolvido como parte do desafio da **Digital Innovation One (DIO)**.

---

_Este projeto é um exemplo educacional demonstrando conceitos fundamentais de Programação Orientada a Objetos em Java._
