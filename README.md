# Iterator Pattern - Java

Este projeto demonstra o uso do **padrão de projeto Iterator** em Java, aplicado a um sistema de departamentos e funcionários.

## 📌 Estrutura


  ***DIAGRAMA DE CLASSES***

<img width="2136" height="1112" alt="597881066-323f350a-a0ed-42f6-a41c-971a29f262fd" src="https://github.com/user-attachments/assets/7d53e63e-d929-4332-84a5-4081de59f889" />
  


- **Classe**
  - `Funcionario` → representa um colaborador, com nome e status ativo/inativo.

- **Aggregate**
  - `Departamento` → mantém uma lista de funcionários e implementa `Iterable<Funcionario>`, permitindo iteração com `for-each`.

- **Iterator (implícito)**
  - O método `iterator()` de `Departamento` retorna um `Iterator<Funcionario>` da lista interna.

- **Classe utilitária**
  - `Relatorio` → contém métodos para contar funcionários ativos e o total de funcionários de um departamento.

- **Classe de execução**
  - `Main` → instancia um departamento, adiciona funcionários e utiliza o relatório para exibir estatísticas.

## 🚀 Como executar

1. Abra o projeto no **IntelliJ IDEA**.
2. Certifique-se de que os arquivos estão em `src/iterator`.
3. Execute a classe `Main`.

## 💻 Saída esperada

Total de funcionários: 3
Funcionários ativos: 2


## 🎯 Objetivo

O padrão **Iterator** fornece uma maneira uniforme de percorrer elementos de uma coleção sem expor sua representação interna.  
Neste exemplo, o `Departamento` implementa `Iterable<Funcionario>`, permitindo que o `Relatorio` percorra os funcionários de forma simples e conte os ativos e o total.
