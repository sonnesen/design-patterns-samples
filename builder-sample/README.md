# Padrão de Projeto: Builder

O padrão **Builder** é um padrão de criação que permite a construção de objetos complexos passo a passo. Ele separa a construção de um objeto da sua representação, de modo que o mesmo processo de construção pode criar diferentes representações.

## O que é o padrão Builder?
O Builder é utilizado quando a criação de um objeto envolve muitos passos ou parâmetros opcionais, tornando o construtor tradicional confuso ou difícil de usar. Com o Builder, cada etapa da construção é isolada em métodos específicos, facilitando a criação de objetos complexos e imutáveis.

## Prós
- **Facilita a criação de objetos complexos**: Permite construir objetos passo a passo, tornando o código mais legível e organizado.
- **Imutabilidade**: Ajuda a criar objetos imutáveis, pois todos os atributos podem ser definidos no momento da construção.
- **Separação de responsabilidades**: A lógica de construção fica separada da lógica de uso do objeto.
- **Reutilização**: Possibilita reutilizar o mesmo processo de construção para diferentes representações do objeto.

## Contras
- **Aumento do número de classes**: Pode aumentar a quantidade de classes no projeto, já que normalmente é necessário criar uma classe Builder para cada tipo de objeto complexo.
- **Complexidade adicional**: Para objetos simples, o uso do Builder pode ser desnecessário e adicionar complexidade ao código.

## Exemplos de uso do padrão Builder
- Construção de objetos com muitos parâmetros opcionais (ex: objetos de configuração, DTOs, etc).
- Geração de documentos complexos (ex: relatórios, arquivos XML/JSON, etc).
- Montagem de produtos em sistemas de e-commerce.
- Criação de queries SQL dinâmicas.

## Exemplo prático neste projeto
Neste projeto, o padrão Builder é utilizado para construir diferentes tipos de boletos bancários, como Boleto C6 e Boleto Itaú, de forma flexível e organizada. Cada banco possui um builder específico que implementa as etapas de construção do boleto, permitindo gerar boletos personalizados conforme as regras de cada instituição.

---

> Para executar o exemplo, compile e rode o arquivo `App.java` na pasta `src`.
