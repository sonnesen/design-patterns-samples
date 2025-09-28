# Padrão Prototype

O padrão de projeto **Prototype** é um padrão criacional que permite criar novos objetos a partir de uma instância protótipo, clonando-a. Isso é útil quando a criação de um objeto é custosa ou complexa, ou quando queremos evitar a dependência de subclasses para criar objetos.

## O que é o padrão Prototype?
O Prototype define uma interface para clonar objetos, permitindo que novas instâncias sejam criadas copiando um protótipo existente, em vez de instanciá-las diretamente. Isso facilita a criação de objetos complexos ou configuráveis em tempo de execução.

## Prós
- Permite criar objetos complexos de forma eficiente, sem depender de construtores caros.
- Reduz a necessidade de subclasses para criar diferentes tipos de objetos.
- Permite a configuração dinâmica dos objetos protótipo.
- Facilita a cópia de objetos com estados já definidos.

## Contras
- Implementar a clonagem pode ser complexo, especialmente em objetos com referências circulares ou dependências profundas.
- Pode ser difícil garantir que todos os objetos sejam corretamente clonados (shallow vs deep copy).
- Exige que as classes implementem uma interface de clonagem.

## Exemplos de uso do padrão Prototype
- Sistemas que precisam criar objetos semelhantes com pequenas variações.
- Aplicações que exigem a criação de objetos em tempo de execução, baseados em configurações dinâmicas.
- Jogos, para duplicar entidades com estados específicos.
- Editores gráficos, para duplicar formas ou componentes visuais.

## Exemplo neste projeto
Neste projeto, temos uma interface `Prototype` e implementações como `CreditCardPayment` e `PixPayment`, que podem ser clonadas para criar novos pagamentos a partir de um protótipo existente.

```java
// Exemplo simplificado de uso do Prototype
Prototype pagamentoOriginal = new CreditCardPayment("João", 100.0);
Prototype pagamentoClone = pagamentoOriginal.clone();
```

O clone (`pagamentoClone`) é uma cópia do objeto original, podendo ser modificado sem afetar o original.

---
