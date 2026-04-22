# 💸 Motor de Transferências PIX (Clean Architecture)

Este projeto simula o núcleo de validações de um sistema de transferências PIX. O objetivo principal não é apenas a persistência de dados, mas sim a aplicação de **Design Patterns** corporativos e princípios **SOLID** para criar uma arquitetura extensível, resiliente e limpa.

---

## 🛠️ Tecnologias Utilizadas

* **Java 21+**
* **Spring Boot 3.x**
* **Lombok** (Para manter DTOs limpos)
* **Padrões de Projeto:** Chain of Responsibility

---

## 🏗️ Arquitetura e Diferenciais Técnicos

* **Chain of Responsibility (Cadeia de Responsabilidade):** O serviço principal de transferência (`PixService`) é completamente isolado das regras de negócio. As validações operam em uma "esteira", onde cada regra inspeciona a transação de forma sequencial.
* **Open/Closed Principle (SOLID):** O sistema está "Aberto para Extensão, Fechado para Modificação". Novas regras do Banco Central (como limites de horário ou antifraude) podem ser adicionadas criando uma nova classe anotada com `@Component`, sem alterar uma única vírgula do serviço principal.
* **Injeção de Coleções (Spring DI):** Utilização avançada do container de injeção de dependências do Spring Boot para instanciar e agrupar dinamicamente as classes de validação (`List<ValidacaoTransferencia>`).
* **Stateless Validation:** Classes de validação projetadas sem estado interno, garantindo segurança em ambientes de alta concorrência (Thread-Safe).
* **Tratamento Matemático Preciso:** Uso estrito de `BigDecimal` para operações financeiras, eliminando riscos de arredondamento de ponto flutuante.

---

## 🚀 Endpoints da API

### 💸 Transferências
* `POST /pix` - Recebe uma intenção de PIX, processa pela esteira de validações e aprova (ou recusa) a transação.
  
**Validações Implementadas:**
1. Bloqueio de transferências com valor zero ou negativo.
2. Bloqueio de auto-transferência (conta de origem e destino idênticas).
