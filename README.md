Notification System com RabbitMQ, Spring Boot e PostgreSQL

Projeto backend desenvolvido com Spring Boot, RabbitMQ e PostgreSQL, demonstrando um fluxo completo de mensageria com producer e consumer.

O sistema cria usuários via API REST, salva no banco de dados e envia mensagens para uma fila RabbitMQ, que são consumidas e processadas pela aplicação.

🧠 Arquitetura do Sistema
Client (HTTP)
↓
UserController
↓
UserService → PostgreSQL
↓
UserNotificationProducer → RabbitMQ
↓
UserNotificationConsumer

📁 Estrutura do Projeto
src/main/java/com/dario/notification
│
├── config
│   └── RabbitMQConfig.java
│
├── controller
│   └── UserController.java
│
├── dto
│   └── UserNotificationDTO.java
│
├── entity
│   └── User.java
│
├── messaging
│   ├── UserNotificationProducer.java
│   └── UserNotificationConsumer.java
│
├── repository
│   └── UserRepository.java
│
├── service
│   └── UserService.java

⚙️ Tecnologias Utilizadas

Java

Spring Boot

Spring AMQP (RabbitMQ)

Spring Data JPA

PostgreSQL

🐰 Configuração do RabbitMQ

Definida na classe RabbitMQConfig:

Queue: user.notification.queue

Exchange: user.notification.exchange

Routing Key: user.notification.key

Configurações implementadas:

Queue durável

Exchange do tipo Direct

Binding entre exchange e queue

Conversor JSON (Jackson2JsonMessageConverter)

RabbitTemplate configurado

🧩 Componentes do Sistema
🔹 UserController

Endpoint REST para criação de usuários:

POST /users


Recebe um UserNotificationDTO e delega o processamento ao serviço.

🔹 UserNotificationDTO

DTO utilizado para transportar dados do usuário:

Campos:

name

email

🔹 User (Entity)

Entidade JPA representando a tabela users no PostgreSQL.

Campos:

id

name

email

🔹 UserRepository

Interface JPA para persistência de dados.

🔹 UserService

Responsável por:

Salvar usuário no banco de dados

Enviar mensagem para o RabbitMQ via Producer

🔹 UserNotificationProducer

Producer que envia mensagens para o RabbitMQ usando RabbitTemplate.

🔹 UserNotificationConsumer

Consumer que escuta a fila RabbitMQ e processa as mensagens recebidas.

Exemplo de saída no console:

📩 Mensagem recebida do RabbitMQ!
Nome: Carlos
Email: carlos@email.com
✅ Notificação processada!

🚀 Exemplo de Uso
Criar usuário via API
POST /users
Content-Type: application/json


Body:

{
"name": "Carlos",
"email": "carlos@email.com"
}

🔄 Fluxo da Aplicação

A API recebe a requisição HTTP

O usuário é salvo no PostgreSQL

Uma mensagem é enviada ao RabbitMQ

O Consumer recebe e processa a mensagem

🎯 Objetivo do Projeto

Este projeto foi criado para estudar:

Mensageria com RabbitMQ

Integração Spring Boot + RabbitMQ

Comunicação assíncrona

Persistência com JPA e PostgreSQL