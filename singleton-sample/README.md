# Padrão Singleton

O padrão de projeto **Singleton** é um padrão criacional que garante que uma classe tenha apenas uma instância e fornece um ponto global de acesso a ela. É muito utilizado quando é necessário um único objeto para coordenar ações em todo o sistema.

## O que é o padrão Singleton?
O Singleton restringe a instanciação de uma classe a um único objeto. Isso é feito geralmente tornando o construtor privado e fornecendo um método estático que retorna a instância única.

## Prós
- Garante que exista apenas uma instância de uma classe.
- Fornece um ponto global de acesso à instância.
- Pode economizar recursos em situações onde a criação de múltiplas instâncias seria custosa.

## Contras
- Pode dificultar testes unitários, pois introduz estado global na aplicação.
- Viola o princípio da responsabilidade única (SRP), pois a classe gerencia sua própria instância.
- Pode introduzir problemas em ambientes multithread se não for implementado corretamente.

## Exemplos de uso do padrão Singleton
- Gerenciamento de conexões com banco de dados.
- Gerenciamento de configurações globais de uma aplicação.
- Loggers (sistemas de logging).
- Gerenciadores de cache.

## Exemplo de implementação em Java
```java
public class Singleton {
	private static Singleton instancia;

	private Singleton() {}

	public static Singleton getInstancia() {
		if (instancia == null) {
			instancia = new Singleton();
		}
		return instancia;
	}
}

// Uso:
Singleton s1 = Singleton.getInstancia();
Singleton s2 = Singleton.getInstancia();
// s1 e s2 referenciam o mesmo objeto
```

---

## Variações do Singleton implementadas neste projeto

Este projeto demonstra diferentes formas de implementar o padrão Singleton em Java:

- **Singleton Clássico (Lazy Initialization, Thread-Safe com synchronized):**
  - Cria a instância apenas quando necessário (lazy), usando `synchronized` para garantir segurança em ambientes multithread.
  - Exemplo: `classic.PaymentLogger`.

- **Singleton com Inicialização Antecipada (Eager Initialization):**
  - A instância é criada no momento do carregamento da classe, garantindo thread-safety sem necessidade de sincronização.
  - Exemplo: `eager_init.PaymentLogger`.

- **Singleton com Holder (Bill Pugh):**
  - Utiliza uma classe interna estática para criar a instância apenas quando o método de acesso é chamado, sendo thread-safe e eficiente.
  - Exemplo: `bill_pugh.PaymentLogger`.

- **Singleton usando Enum:**
  - Utiliza um `enum` para garantir uma única instância, sendo a forma mais simples e segura contra serialização e reflection.
  - Exemplo: `enum_singleton.PaymentLogger`.

Cada abordagem tem suas vantagens e desvantagens em relação à simplicidade, performance e segurança em ambientes multithread. Consulte os arquivos em `src/` para ver exemplos de cada variação.
