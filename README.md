
# Projeto Java: Design Patterns na Prática

Este repositório apresenta exemplos práticos de padrões de projeto criacionais em Java, organizados por subpasta. Cada exemplo inclui código-fonte, diagramas e explicações para facilitar o entendimento.

## Padrões Criacionais Implementados

- **Factory Method**
	Demonstra como delegar a criação de objetos para subclasses, reduzindo acoplamento e facilitando extensibilidade.

- **Abstract Factory**
	Mostra como criar famílias de objetos relacionados sem depender de classes concretas, útil para cenários com múltiplas variantes de produtos.

- **Builder**
	Facilita a construção de objetos complexos passo a passo, separando a lógica de construção da representação final.

- **Prototype**
	Permite criar novos objetos copiando instâncias existentes, útil para evitar custo de inicialização e garantir flexibilidade.

- **Singleton**
	Garante que uma classe tenha apenas uma instância, oferecendo diferentes abordagens de implementação (clássico, enum, holder, eager).

## Estrutura do Projeto

Cada subpasta contém:
- Código-fonte em `src/`
- Diagrama de classes em `class_diagram.puml`
- Explicação do padrão em `README.md` local

## Como Executar

1. Navegue até a subpasta desejada.
2. Compile e execute o arquivo `App.java` para ver o exemplo em funcionamento.

```sh
cd <nome-do-padrao>/src
javac App.java
java App
```

## Sobre os Padrões

- **Factory Method:** Cria um único produto por vez, delegando a decisão para subclasses.
- **Abstract Factory:** Cria famílias de produtos relacionados, abstraindo a implementação concreta.
- **Builder:** Ideal para objetos com muitos parâmetros ou construção complexa.
- **Prototype:** Útil para clonagem de objetos e redução de dependências.
- **Singleton:** Controla a instância única de uma classe, evitando múltiplas criações.

## Referências

- [Design Patterns: Elements of Reusable Object-Oriented Software](https://en.wikipedia.org/wiki/Design_Patterns)
- [Refactoring Guru: Design Patterns](https://refactoring.guru/design-patterns)
- Documentação Java e exemplos em cada subpasta.