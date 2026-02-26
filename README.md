# 🎮 Projeto AluGames - Sistema de Busca e Gestão de Jogos

### 📝 Descrição

O **AluGames** é uma aplicação de console desenvolvida em **Kotlin** que permite o cadastro de usuários (Gamers) e a gestão de uma lista de desejos de jogos. O sistema integra-se com a API externa **CheapShark** para buscar informações reais sobre títulos e preços, permitindo a personalização e organização dessas buscas.


### 🚀 Funcionalidades Principais

* **Cadastro Adaptável:** Sistema de criação de perfil de usuário com validação de e-mail e geração automática de ID interno (Tag personalizada).
* **Consumo de API:** Busca de dados em tempo real utilizando `HttpClient` para obter informações de jogos via ID.
* **Gestão de Coleção:** * Adição de jogos com descrições personalizadas.
* Exclusão seletiva de itens da lista com validação de entrada.


* **Organização de Dados:** Ordenação automática por título e filtragem dinâmica de resultados (ex: buscar apenas títulos que contenham "Batman").


### 🛠️ Tecnologias e Conceitos Aplicados

| Tecnologia | Uso no Projeto |
| --- | --- |
| **Kotlin** | Linguagem base, utilizando `data classes`, `companion objects` e `init` blocks. |
| **GSON (Google)** | Conversão de JSON (API) para objetos Kotlin. |
| **HttpClient** | Realização de requisições assíncronas para a API CheapShark. |
| **Clean Code** | Separação de responsabilidades (Service, Model, Principal). |
| **Tratamento de Erros** | Uso de `runCatching` e `fold` para evitar falhas em buscas inexistentes. |

### 🏗️ Arquitetura do Sistema

O projeto segue o princípio de **Separação de Preocupações**, dividindo-se em três camadas principais:

1. **Modelo (Domain):** Classes `Gamer` e `Jogo`, que guardam a lógica de negócio e os dados.
2. **Serviço (Service):** A classe `JogosService`, responsável exclusiva pela comunicação externa e tratamento de dados brutos.
3. **Principal (Main):** O ponto de entrada que coordena a interação com o usuário através do console.

---

### 💡 Destaques de Desenvolvimento

* **Segurança de Tipos:** Implementação de `toIntOrNull()` para garantir que o programa não encerre abruptamente caso o usuário digite caracteres inválidos.
* **Escalabilidade:** O código foi refatorado para que novas APIs ou funcionalidades (como salvar em banco de dados) possam ser adicionadas sem quebrar a lógica existente.

---

**Gostaria que eu criasse um tópico específico sobre como rodar o projeto ou sobre os desafios técnicos superados para incluir na sua apresentação?**
