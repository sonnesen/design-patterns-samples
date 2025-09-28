# Abstract Factory Sample

Este projeto demonstra o uso do padrão de projeto **Abstract Factory** para criar gateways de pagamento (PayPal e Stripe) com diferentes métodos (Cartão de Crédito, Boleto e Criptomoeda).

## O que é o padrão Abstract Factory?

O padrão **Abstract Factory** é um padrão criacional que fornece uma interface para criar famílias de objetos relacionados, sem especificar suas classes concretas. Ele permite que o cliente crie produtos de diferentes famílias sem acoplar o código às implementações específicas.

### Estrutura do padrão
- **Abstract Factory**: Interface para criação dos produtos (ex: `PaymentGatewayFactory`).
- **Concrete Factory**: Implementa a criação dos produtos de uma família (ex: `PayPalGatewayFactory`, `StripeGatewayFactory`).
- **Abstract Product**: Interfaces dos produtos (ex: `CreditCardPayment`, `BoletoPayment`, `CryptoPayment`).
- **Concrete Product**: Implementações concretas dos produtos (ex: `PayPalCreditCardPayment`, `StripeBoletoPayment`).
- **Cliente**: Usa apenas as interfaces, sem conhecer as implementações concretas (ex: `ShoppingCart`).

## Exemplo de uso neste projeto

O cliente (`ShoppingCart`) recebe uma fábrica concreta (`PayPalGatewayFactory` ou `StripeGatewayFactory`) e, a partir dela, cria os métodos de pagamento adequados para cada gateway, sem depender das classes concretas.

```java
PaymentGatewayFactory payPalFactory = new PayPalGatewayFactory();
ShoppingCart cart = new ShoppingCart(payPalFactory);
cart.checkout("creditcard", 100.0);
cart.checkout("boleto", 150.0);
cart.checkout("crypto", 200.0);
```

Para trocar o gateway, basta passar outra fábrica:

```java
PaymentGatewayFactory stripeFactory = new StripeGatewayFactory();
ShoppingCart cart = new ShoppingCart(stripeFactory);
cart.checkout("creditcard", 1000.0);
cart.checkout("boleto", 250.0);
cart.checkout("crypto", 50.0);
```

## Diagrama de classes

Veja o arquivo `class_diagram.puml` para o diagrama completo.

## Vantagens
- **Desacoplamento**: O cliente não conhece as classes concretas dos produtos.
- **Consistência**: Garante que produtos de uma mesma família sejam usados juntos.
- **Facilidade para trocar famílias de produtos**: Basta trocar a fábrica concreta.

## Desvantagens
- **Complexidade**: Pode adicionar complexidade desnecessária se houver poucas famílias/produtos.
- **Dificuldade para adicionar novos tipos de produtos**: Exige alteração em todas as fábricas.

## Quando usar?
- Quando o sistema precisa ser independente de como seus produtos são criados, compostos e representados.
- Quando o sistema deve ser configurado para trabalhar com várias famílias de produtos.
- Quando se deseja garantir a consistência entre produtos de uma mesma família.

---

> Exemplo inspirado em gateways de pagamento, mas o padrão pode ser aplicado em diversos contextos onde há famílias de objetos relacionados.
