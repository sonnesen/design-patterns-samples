# Projeto Java: Design Patterns na Prática

## Padrões criacionais
Padrões de projeto criacionais são um grupo de padrões que tratam principalmente do **processo de criação** de objetos em um sistema.

## O que é o Factory Method?
O Factory Method é um padrão de criação.
A ideia é delegar para subclasses a responsabilidade de decidir qual objeto criar, em vez de instanciar diretamente com `new`.

### Benefícios
- Evita alto acoplamento (código não depende diretamente de classes concretas).
- Facilita a extensibilidade (podemos criar novos "produtos" sem alterar código existente).

## O que é o Abstract Factory?
O Abstract Factory é um padrão de criação que fornece uma interface para criar famílias de objetos relacionados sem especificar suas classes concretas.

Diferença em relação ao Factory Method:

- Factory Method: cria um único produto por vez.
- Abstract Factory: cria famílias de produtos relacionados.