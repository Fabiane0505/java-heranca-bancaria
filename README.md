# 🏦 Sistema Bancário em Java - Herança

Projeto desenvolvido para praticar os conceitos de **Programação Orientada a Objetos (POO)** em Java, com foco em **Herança**, **Encapsulamento**, **Construtores** e **Sobrescrita de Métodos (@Override)**.

Este projeto simula um sistema bancário simples contendo uma conta corrente e uma conta poupança, cada uma com suas características específicas.

---

## 📚 Conceitos aplicados

- Programação Orientada a Objetos (POO)
- Classes e Objetos
- Encapsulamento
- Herança (`extends`)
- Construtores
- Getters e Setters
- Sobrescrita de Métodos (`@Override`)
- Polimorfismo (conceito)

---

## 📂 Estrutura do projeto

```
BancoHerancaJava
│
├── src
│   ├── Conta.java
│   ├── ContaCorrente.java
│   ├── ContaPoupanca.java
│   └── Main.java
```

---

## 📋 Diagrama UML

```text
                     Conta
------------------------------------------------
- numero : int
- titular : String
- saldo : double
------------------------------------------------
+ depositar()
+ sacar()
+ consultarSaldo()
+ getNumero()
+ getTitular()
+ getSaldo()
+ setSaldo()
------------------------------------------------
            ▲
            │
      extends
            │
   ┌────────┴────────┐
   │                 │
ContaCorrente   ContaPoupanca
-------------------------------
- limiteChequeEspecial
                - taxaRendimento
-------------------------------
+ sacar()
+ toString()

                + aplicarRendimento()
                + toString()
```

---

## 💳 Conta

A classe `Conta` representa uma conta bancária genérica.

Ela possui:

- Número da conta
- Titular
- Saldo

Métodos disponíveis:

- Depositar
- Sacar
- Consultar saldo

---

## 💰 Conta Corrente

A classe `ContaCorrente` herda da classe `Conta`.

Características:

- Cheque especial
- Sobrescrita do método `sacar()`
- Permite utilizar o limite do cheque especial caso o saldo seja insuficiente.

---

## 🏦 Conta Poupança

A classe `ContaPoupanca` herda da classe `Conta`.

Características:

- Taxa de rendimento
- Método para aplicar rendimento ao saldo

---

## ▶️ Como executar

1. Clone o repositório:

```bash
git clone https://github.com/Fabiane0505/Java-Heranca-Conta-Corente-Poupan-a-.git
```

2. Abra o projeto no IntelliJ IDEA.

3. Execute a classe `Main.java`.

---

## 🖥️ Exemplo de funcionamento

O programa demonstra:

- Criação de uma conta corrente
- Depósito
- Consulta de saldo
- Saque utilizando cheque especial
- Criação de uma conta poupança
- Aplicação de rendimento
- Exibição das informações das contas

---

## 🚀 Tecnologias utilizadas

- Java
- IntelliJ IDEA
- Git
- GitHub

---

## 👩‍💻 Autora

**Fabiane Ypiranga**

Tecnóloga em Análise e Desenvolvimento de Sistemas, desenvolvendo projetos para praticar Programação Orientada a Objetos e fortalecer meus conhecimentos em Java.

- GitHub: https://github.com/Fabiane0505
