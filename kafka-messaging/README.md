\# Kafka Messaging - Hands On Project



Spring Boot application demonstrating Kafka Producer-Consumer pattern using a money transfer use case.



\## Tech Stack

\- Spring Boot 3.5.15

\- Apache Kafka (Confluent Platform 7.5.0)

\- Docker \& Docker Compose

\- Lombok



\## Architecture

\- \*\*Producer\*\*: TransferProducer sends transfer events to "money-transferred" topic

\- \*\*Consumers\*\*: 

&#x20; - NotificationConsumer (group: notification-group)

&#x20; - AuditConsumer (group: audit-group)

&#x20; - FraudDetectionConsumer (group: fraud-group)



\## How to Run

1\. Start Kafka and Zookeeper: `docker-compose up -d`

2\. Run the Spring Boot application

3\. Test using Postman: POST to `http://localhost:8080/api/transfer`



\## Sample Request

{

&#x20; "fromAccount": "ACC001",

&#x20; "toAccount": "ACC002",

&#x20; "amount": 5000,

&#x20; "currency": "INR"

}





