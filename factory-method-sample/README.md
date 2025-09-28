# Factory Method Sample

## O que é o padrão Factory Method?
O padrão Factory Method é um padrão de criação que fornece uma interface para criar objetos em uma superclasse, mas permite que as subclasses alterem o tipo de objetos que serão criados. Ele delega a responsabilidade de instanciar objetos para subclasses, promovendo maior flexibilidade e desacoplamento no código.

## Prós
- **Desacoplamento:** O código cliente não precisa conhecer as classes concretas que serão instanciadas.
- **Extensibilidade:** Facilita a adição de novos tipos de produtos sem modificar o código existente.
- **Responsabilidade única:** Cada classe tem uma única responsabilidade: criar um tipo específico de objeto.

## Contras
- **Complexidade:** Pode aumentar o número de classes no projeto.
- **Sobrecarga:** Em casos simples, pode ser um exagero usar o padrão, tornando o código mais verboso.

## Exemplos de uso do padrão
- Frameworks que precisam permitir a extensão de componentes sem modificar o núcleo.
- Sistemas de processamento de pagamentos, onde diferentes métodos de pagamento podem ser criados dinamicamente.
- Aplicações que precisam criar objetos de diferentes tipos baseados em alguma configuração ou entrada do usuário.

## Exemplo nesta aplicação
Neste projeto, o padrão Factory Method é utilizado para criar diferentes tipos de processadores de pagamento (boleto, cartão de crédito, pix). Cada processador é criado por uma fábrica específica, permitindo que o sistema seja facilmente estendido para novos métodos de pagamento sem alterar o código existente.

Estrutura básica:
- Interface `ProcessadorPagamento` define o contrato para processadores de pagamento.
- Classes concretas como `ProcessadorBoleto`, `ProcessadorCartaoCredito` e `ProcessadorPix` implementam a interface.
- A fábrica define o método que retorna instâncias dessas classes conforme a necessidade.

---

Para executar o exemplo, compile e rode o arquivo `App.java` na pasta `src`.
