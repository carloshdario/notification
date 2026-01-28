 Notification System: Spring Boot + RabbitMQ + PostgreSQLEste projeto demonstra um fluxo completo de mensageria assíncrona. Ele simula a criação de um usuário via API REST, a persistência em um banco de dados relacional e a propagação dessa informação através de um broker de mensagens para processamento posterior.🧠 Arquitetura e FluxoO sistema segue o padrão de comunicação assíncrona para garantir o desacoplamento entre a criação do registro e o processamento de notificações.Client: Envia um POST com os dados do usuário.Service: Persiste o usuário no PostgreSQL.Producer: Envia o DTO para o RabbitMQ (Direct Exchange).Consumer: Escuta a fila de forma assíncrona e simula o envio de uma notificação.🛠️ Tecnologias UtilizadasJava 17+Spring Boot 3.xSpring AMQP (RabbitMQ)Spring Data JPA (Hibernate)PostgreSQL (Persistência)Jackson (Serialização JSON)🐰 Configuração do Message BrokerA comunicação é estruturada através de uma Direct Exchange, garantindo que a mensagem chegue exatamente à fila correta através de uma chave de roteamento específica.ComponenteValorExchangeuser.notification.exchangeQueueuser.notification.queueRouting Keyuser.notification.keyNota: A fila está configurada como durável, garantindo que as mensagens não sejam perdidas caso o broker reinicie.📁 Estrutura do ProjetoPlaintextsrc/main/java/com/dario/notification
├── config         # Configurações do RabbitMQ e Beans
├── controller     # Endpoints REST
├── dto            # Objetos de transferência de dados
├── entity         # Modelagem do banco de dados (JPA)
├── messaging      # Producer e Consumer (Lógica de mensagens)
├── repository     # Interface de acesso ao banco
└── service        # Regras de negócio
🚀 Como Executar1. Pré-requisitosDocker e Docker Compose (Recomendado para subir o RabbitMQ e Postgres rapidamente)JDK 17 ou superiorMaven2. Subir Serviços (Docker)Caso utilize Docker, você pode subir o banco e o broker com:Bashdocker run -d --name postgres -e POSTGRES_PASSWORD=root -p 5432:5432 postgres
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management
3. Executar a AplicaçãoBashmvn spring-boot:run
4. Testando o EndpointPOST /usersJSON{
  "name": "Carlos Silva",
  "email": "carlos@email.com"
}
🎯 Aprendizados AdquiridosDesacoplamento: Como separar a lógica de persistência da lógica de notificação.Resiliência: Configuração de filas duráveis e conversão segura de mensagens com JSON.Assincronismo: Melhoria na performance da API, liberando o thread do usuário antes do processamento final da notificação.
