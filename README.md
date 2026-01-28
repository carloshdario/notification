# 🚀 Notification System: Spring Boot + RabbitMQ + PostgreSQL

Este projeto demonstra um fluxo completo de mensageria assíncrona para sistemas distribuídos. Ele simula a criação de um usuário via API REST, a persistência em um banco de dados relacional e a propagação dessa informação através de um broker de mensagens para processamento posterior.

## 🧠 Arquitetura do Sistema

O fluxo de dados segue a estrutura abaixo para garantir o desacoplamento:

**Client (HTTP)** → **UserController** → **UserService** → **PostgreSQL** (Persistência)  
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;↳ **UserNotificationProducer** → **RabbitMQ** &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;↳ **UserNotificationConsumer**

---

## 🛠️ Tecnologias Utilizadas

* **Java 21+**
* **Spring Boot 3.x**
* **Spring AMQP** (RabbitMQ)
* **Spring Data JPA**
* **PostgreSQL**
* **Jackson** (Conversor JSON)

---

## 🐰 Configuração do RabbitMQ

A comunicação foi estruturada utilizando uma **Direct Exchange**, garantindo que as mensagens sejam roteadas de forma precisa para a fila correta.

| Componente | Identificador |
| :--- | :--- |
| **Queue** | `user.notification.queue` |
| **Exchange** | `user.notification.exchange` |
| **Routing Key** | `user.notification.key` |

> **Configurações Adicionais:** Filas duráveis e `Jackson2JsonMessageConverter` configurado para garantir a integridade dos dados trafegados como JSON.

---

## 📁 Estrutura do Projeto

```text
src/main/java/com/dario/notification
├── config         # Configurações de infraestrutura (RabbitMQ)
├── controller     # Entrypoint da API (Endpoints REST)
├── dto            # Objetos de transferência de dados (Payloads)
├── entity         # Entidades persistidas no banco
├── messaging      # Lógica de mensageria (Producer e Consumer)
├── repository     # Interfaces Spring Data JPA
└── service        # Orquestração das regras de negócio
