# Jackpot Service

Java Spring Boot backend service for managing jackpot configuration, bets, contributions, and rewards. The application exposes REST APIs for CRUD operations, persists data through JPA/Liquibase into an H2 database, and publishes newly created bets to Kafka for asynchronous jackpot processing.

---

## Glossary / quick navigation

Use this section as a clickable map of the README. Each item jumps directly to the matching section.

- [Project overview / purpose](#project-overview-purpose)
- [Features](#features)
- [Tech stack](#tech-stack)
- [Architecture summary](#architecture-summary)
- [Installation steps](#installation-steps)
  - [1. Prerequisites](#1-prerequisites)
  - [2. Clone or open the project](#2-clone-or-open-the-project)
  - [3. Install Maven dependencies](#3-install-maven-dependencies)
- [Kafka installation / configuration](#kafka-installation-configuration)
  - [1. Download Kafka](#1-download-kafka)
  - [2. Unzip Kafka](#2-unzip-kafka)
  - [3. Open CMD in the Kafka folder](#3-open-cmd-in-the-kafka-folder)
  - [4. Check Java version](#4-check-java-version)
  - [5. Check `JAVA_HOME`](#5-check-javahome)
  - [6. Generate a Kafka storage UUID](#6-generate-a-kafka-storage-uuid)
  - [7. Format Kafka storage](#7-format-kafka-storage)
  - [8. Start Kafka](#8-start-kafka)
  - [9. Open a second CMD window](#9-open-a-second-cmd-window)
  - [10. Create a test topic, optional smoke test](#10-create-a-test-topic-optional-smoke-test)
  - [11. Create the application topic](#11-create-the-application-topic)
  - [12. Optional: consume jackpot events manually](#12-optional-consume-jackpot-events-manually)
- [Configuration / environment variables](#configuration-environment-variables)
  - [Optional environment variable overrides](#optional-environment-variable-overrides)
- [Build / run / test commands](#build-run-test-commands)
  - [Build](#build)
  - [Run tests](#run-tests)
  - [Run the application](#run-the-application)
  - [Run the packaged JAR](#run-the-packaged-jar)
- [Usage examples](#usage-examples)
  - [1. Create a jackpot contribution config](#1-create-a-jackpot-contribution-config)
  - [2. Create a jackpot reward config](#2-create-a-jackpot-reward-config)
  - [3. Create a jackpot](#3-create-a-jackpot)
  - [4. Create a bet](#4-create-a-bet)
  - [5. Get all bets](#5-get-all-bets)
  - [6. Count bets](#6-count-bets)
  - [7. Get one bet by ID](#7-get-one-bet-by-id)
  - [8. Delete a bet](#8-delete-a-bet)
- [API docs](#api-docs)
  - [Main endpoints](#main-endpoints)
  - [Common query parameters](#common-query-parameters)
  - [OpenAPI / Swagger note](#openapi-swagger-note)
- [Folder structure explanation](#folder-structure-explanation)
  - [Important folders](#important-folders)
- [Development notes](#development-notes)
- [Troubleshooting](#troubleshooting)
  - [Kafka topic does not exist](#kafka-topic-does-not-exist)
  - [Kafka connection refused](#kafka-connection-refused)
  - [H2 console does not load correctly](#h2-console-does-not-load-correctly)
  - [Build fails because Java version is wrong](#build-fails-because-java-version-is-wrong)

---

<a id="project-overview-purpose"></a>
## Project overview / purpose

The purpose of this project is to provide a backend service for a jackpot/betting domain. It allows the application to:

- Define jackpot contribution rules.
- Define jackpot reward rules.
- Create and manage jackpots.
- Store bets placed against a jackpot.
- Track jackpot contributions and jackpot rewards.
- Publish bet events to Kafka when a new bet is created.
- Consume Kafka bet events for future jackpot calculation logic.

The current Kafka consumer logs received bet events and contains a TODO placeholder where the jackpot calculation logic can be added.

---

<a id="features"></a>
## Features

- REST API for `Bet` management.
- REST API for `Jackpot` management.
- REST API for `JackpotContribution` management.
- REST API for `JackpotContributionConfig` management.
- REST API for `JackpotReward` management.
- REST API for `JackpotRewardConfig` management.
- Pagination support on collection endpoints.
- Criteria-based filtering through JHipster criteria classes.
- H2 in-memory database for local development.
- Liquibase database schema migration.
- MapStruct entity-to-DTO mapping.
- Kafka producer for new bet events.
- Kafka consumer for jackpot bet events.
- H2 browser console enabled.
- Spring Security configured to allow all requests during local development.

---

<a id="tech-stack"></a>
## Tech stack

- Java 17
- Spring Boot 4.1.0
- Maven
- Spring Web
- Spring Data JPA
- Spring Security
- Spring Kafka
- Spring Validation
- H2 Database
- Liquibase
- MapStruct 1.6.3
- Lombok 1.18.36
- JHipster Framework 8.8.0
- Springdoc OpenAPI common 3.0.1
- Apache Kafka 4.3.0

---

<a id="architecture-summary"></a>
## Architecture summary

The project follows a layered Spring Boot architecture:

```text
Client / API consumer
        |
        v
REST Controllers
        |
        v
Service layer / Query service layer
        |
        v
DTO mappers, criteria filters, business logic
        |
        v
Spring Data JPA repositories
        |
        v
H2 database managed by Liquibase migrations
```

Kafka is used for asynchronous bet processing:

```text
POST /api/bets
        |
        v
BetResource creates Bet
        |
        v
BetService persists Bet
        |
        v
BetKafkaProducer publishes BetKafkaMessage
        |
        v
Kafka topic: jackpot-bets
        |
        v
BetKafkaConsumer receives/logs the event
```

Main architectural components:

- `controller` — REST API resources.
- `service` — business and persistence orchestration logic.
- `service.criteria` — criteria/filter classes used for query endpoints.
- `service.dto` — API-facing DTO objects.
- `service.mapper` — MapStruct mappers between entities and DTOs.
- `repository` — Spring Data JPA repositories.
- `model` — JPA entities.
- `kafka` — Kafka message, producer, and consumer.
- `config` — Spring Security, Kafka, and H2 server configuration.
- `resources/config/liquibase` — database migrations and seed data.

---

<a id="installation-steps"></a>
## Installation steps

<a id="1-prerequisites"></a>
### 1. Prerequisites

Install the following before running the project:

- Java 17 or newer
- Maven 3.8+
- Kafka 4.3.0
- Git, optional
- Postman, Insomnia, curl, or another REST API client

Check Java:

```bash
java -version
```

Expected: Java 17 or newer.

---

<a id="2-clone-or-open-the-project"></a>
### 2. Clone or open the project

```bash
git clone <repository-url>
cd jackpotprojectplain
```

If you already have the project locally, open a terminal in the project root folder where `pom.xml` exists.

---

<a id="3-install-maven-dependencies"></a>
### 3. Install Maven dependencies

Using the Maven wrapper:

#### Windows

```bat
mvnw.cmd clean install
```

#### Linux / macOS

```bash
./mvnw clean install
```

Or, if Maven is installed globally:

```bash
mvn clean install
```

---

<a id="kafka-installation-configuration"></a>
## Kafka installation / configuration

This project uses Kafka at `localhost:9092` and publishes bet events to the topic:

```text
jackpot-bets
```

The topic from your example, `test-topic`, is useful for checking that Kafka works, but this application needs `jackpot-bets` to match the code in `BetKafkaProducer` and `BetKafkaConsumer`.

<a id="1-download-kafka"></a>
### 1. Download Kafka

Download Kafka binary:

```text
kafka_2.13-4.3.0.tgz
```

From:

```text
https://kafka.apache.org/community/downloads/
```

You can also download the matching `asc` and `sha512` files if you want to verify the archive.

---

<a id="2-unzip-kafka"></a>
### 2. Unzip Kafka

Extract the archive to your preferred location.

Example:

```text
F:\jackpotproject\kafka_2.13-4.3.0
```

---

<a id="3-open-cmd-in-the-kafka-folder"></a>
### 3. Open CMD in the Kafka folder

Open Command Prompt in:

```text
..\kafka_2.13-4.3.0
```

Example:

```bat
cd /d F:\jackpotproject\kafka_2.13-4.3.0
```

---

<a id="4-check-java-version"></a>
### 4. Check Java version

```bat
java -version
```

It should be at least Java 17.

---

<a id="5-check-javahome"></a>
### 5. Check `JAVA_HOME`

```bat
echo %JAVA_HOME%
```

Make sure it points one level above the `bin` directory.

Example:

```text
F:\jackpotproject\kafka_2.13-4.3.0>echo %JAVA_HOME%
F:\Munca, GIT, JAVA\JDK 17\jdk-17.0.2
```

That means Java should exist at:

```text
F:\Munca, GIT, JAVA\JDK 17\jdk-17.0.2\bin\java.exe
```

---

<a id="6-generate-a-kafka-storage-uuid"></a>
### 6. Generate a Kafka storage UUID

```bat
bin\windows\kafka-storage.bat random-uuid
```

Example:

```text
F:\jackpotproject\kafka_2.13-4.3.0>bin\windows\kafka-storage.bat random-uuid
2026-06-16T13:39:57.050930200Z main ERROR Reconfiguration failed: No configuration found for '266474c2' at 'null' in 'null'
qWVA0LYSSyeor6VFNkLqVg
```

Save the UUID.

Example:

```text
qWVA0LYSSyeor6VFNkLqVg
```

The `Reconfiguration failed` log line can appear even when the UUID is generated successfully. The important part is the UUID printed at the end.

---

<a id="7-format-kafka-storage"></a>
### 7. Format Kafka storage

Use the UUID generated in the previous step:

```bat
bin\windows\kafka-storage.bat format --standalone -t qWVA0LYSSyeor6VFNkLqVg -c config\server.properties
```

Example positive output:

```text
F:\jackpotproject\kafka_2.13-4.3.0>bin\windows\kafka-storage.bat format --standalone -t qWVA0LYSSyeor6VFNkLqVg -c config\server.properties
2026-06-16T13:43:18.567382900Z main ERROR Reconfiguration failed: No configuration found for '266474c2' at 'null' in 'null'
Bootstrap metadata: BootstrapMetadata(records=[ApiMessageAndVersion(FeatureLevelRecord(name='metadata.version', featureLevel=30) at version 0), ApiMessageAndVersion(FeatureLevelRecord(name='eligible.leader.replicas.version', featureLevel=1) at version 0), ApiMessageAndVersion(FeatureLevelRecord(name='group.version', featureLevel=1) at version 0), ApiMessageAndVersion(FeatureLevelRecord(name='share.version', featureLevel=1) at version 0), ApiMessageAndVersion(FeatureLevelRecord(name='streams.version', featureLevel=1) at version 0), ApiMessageAndVersion(FeatureLevelRecord(name='transaction.version', featureLevel=2) at version 0)], metadataVersionLevel=30, source=format command)
Formatting dynamic metadata voter directory /tmp/kraft-combined-logs with metadata.version 4.3-IV0.
```

---

<a id="8-start-kafka"></a>
### 8. Start Kafka

```bat
bin\windows\kafka-server-start.bat config\server.properties
```

You should eventually see a line similar to:

```text
[2026-06-16 16:43:41,971] INFO [KafkaRaftServer nodeId=1] Kafka Server started (kafka.server.KafkaRaftServer)
```

Keep this CMD window open while running the Spring Boot application.

---

<a id="9-open-a-second-cmd-window"></a>
### 9. Open a second CMD window

Go to the same Kafka folder:

```bat
cd /d F:\jackpotproject\kafka_2.13-4.3.0
```

---

<a id="10-create-a-test-topic-optional-smoke-test"></a>
### 10. Create a test topic, optional smoke test

```bat
bin\windows\kafka-topics.bat --create --topic test-topic --bootstrap-server localhost:9092
```

Expected output:

```text
Created topic test-topic
```

Check if it was created:

```bat
bin\windows\kafka-topics.bat --list --bootstrap-server localhost:9092
```

Expected output includes:

```text
test-topic
```

---

<a id="11-create-the-application-topic"></a>
### 11. Create the application topic

This is the topic actually used by the project:

```bat
bin\windows\kafka-topics.bat --create --topic jackpot-bets --bootstrap-server localhost:9092
```

Expected output:

```text
Created topic jackpot-bets
```

Check topics:

```bat
bin\windows\kafka-topics.bat --list --bootstrap-server localhost:9092
```

Expected output includes:

```text
jackpot-bets
test-topic
```

---

<a id="12-optional-consume-jackpot-events-manually"></a>
### 12. Optional: consume jackpot events manually

You can watch messages sent by the Spring Boot application:

```bat
bin\windows\kafka-console-consumer.bat --topic jackpot-bets --from-beginning --bootstrap-server localhost:9092
```

When you create a bet through `POST /api/bets`, a message should be sent to this topic.

---

<a id="configuration-environment-variables"></a>
## Configuration / environment variables

The project currently uses `src/main/resources/application.properties`.

Default configuration:

```properties
spring.application.name=Jackpot

spring.datasource.url=jdbc:h2:mem:jackpot
spring.datasource.username=admin
spring.datasource.password=admin
spring.datasource.driver-class-name=org.h2.Driver

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

spring.jpa.hibernate.ddl-auto=none

spring.liquibase.enabled=true
spring.liquibase.change-log=classpath:config/liquibase/master.xml

spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.consumer.group-id=jackpot-service
spring.kafka.consumer.auto-offset-reset=earliest
spring.kafka.consumer.properties.spring.json.trusted.packages=*
```

Useful URLs when the app is running locally:

```text
Application:     http://localhost:8080
H2 console:      http://localhost:8080/h2-console
H2 JDBC URL:     jdbc:h2:mem:jackpot
H2 username:     admin
H2 password:     admin
H2 TCP port:     9094
Kafka bootstrap: localhost:9092
Kafka topic:     jackpot-bets
```

<a id="optional-environment-variable-overrides"></a>
### Optional environment variable overrides

Spring Boot allows overriding properties through environment variables.

Examples:

#### Windows CMD

```bat
set SPRING_KAFKA_BOOTSTRAP_SERVERS=localhost:9092
set SPRING_DATASOURCE_URL=jdbc:h2:mem:jackpot
set SPRING_DATASOURCE_USERNAME=admin
set SPRING_DATASOURCE_PASSWORD=admin
mvnw.cmd spring-boot:run
```

#### Linux / macOS

```bash
export SPRING_KAFKA_BOOTSTRAP_SERVERS=localhost:9092
export SPRING_DATASOURCE_URL=jdbc:h2:mem:jackpot
export SPRING_DATASOURCE_USERNAME=admin
export SPRING_DATASOURCE_PASSWORD=admin
./mvnw spring-boot:run
```

Important: `KafkaConfig.java` currently hardcodes `localhost:9092` in the producer and consumer factories. If you want to fully rely on `spring.kafka.bootstrap-servers`, update `KafkaConfig` to read the value from configuration instead of hardcoding it.

---

<a id="build-run-test-commands"></a>
## Build / run / test commands

<a id="build"></a>
### Build

#### Windows

```bat
mvnw.cmd clean package
```

#### Linux / macOS

```bash
./mvnw clean package
```

---

<a id="run-tests"></a>
### Run tests

#### Windows

```bat
mvnw.cmd test
```

#### Linux / macOS

```bash
./mvnw test
```

---

<a id="run-the-application"></a>
### Run the application

Make sure Kafka is already running before starting the app.

#### Windows

```bat
mvnw.cmd spring-boot:run
```

#### Linux / macOS

```bash
./mvnw spring-boot:run
```

The application should start on:

```text
http://localhost:8080
```

---

<a id="run-the-packaged-jar"></a>
### Run the packaged JAR

Build first:

```bash
./mvnw clean package
```

Then run:

```bash
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

On Windows:

```bat
java -jar target\demo-0.0.1-SNAPSHOT.jar
```

---

<a id="usage-examples"></a>
## Usage examples

The examples below assume the application is running at:

```text
http://localhost:8080
```

<a id="1-create-a-jackpot-contribution-config"></a>
### 1. Create a jackpot contribution config

```bash
curl -X POST http://localhost:8080/api/jackpot-contribution-configs \
  -H "Content-Type: application/json" \
  -d '{
    "type": "VARIABLE",
    "contributionPercentageCurrentAmountTuples": [
      {
        "percentage": 7.0,
        "amount": 0.0
      }
    ]
  }'
```

---

<a id="2-create-a-jackpot-reward-config"></a>
### 2. Create a jackpot reward config

```bash
curl -X POST http://localhost:8080/api/jackpot-reward-configs \
  -H "Content-Type: application/json" \
  -d '{
    "type": "VARIABLE",
    "rewardPercentageCurrentAmountTuples": [
      {
        "percentage": 20.0,
        "amount": 0.0
      }
    ]
  }'
```

---

<a id="3-create-a-jackpot"></a>
### 3. Create a jackpot

Assuming the contribution config has ID `1` and the reward config has ID `1`:

```bash
curl -X POST http://localhost:8080/api/jackpots \
  -H "Content-Type: application/json" \
  -d '{
    "initialPoolValue": 100.0,
    "currentJackpotAmount": 0.0,
    "jackpotContributionConfig": {
      "id": 1
    },
    "jackpotRewardConfig": {
      "id": 1
    }
  }'
```

---

<a id="4-create-a-bet"></a>
### 4. Create a bet

Creating a bet also publishes a Kafka message to the `jackpot-bets` topic.

```bash
curl -X POST http://localhost:8080/api/bets \
  -H "Content-Type: application/json" \
  -d '{
    "betAmount": 10.0,
    "user": 123,
    "jackpot": {
      "id": 1
    }
  }'
```

Expected behavior:

- The bet is saved in H2.
- A `BetKafkaMessage` is published to Kafka.
- `BetKafkaConsumer` receives/logs the event.

---

<a id="5-get-all-bets"></a>
### 5. Get all bets

```bash
curl "http://localhost:8080/api/bets?page=0&size=20&sort=id,desc"
```

---

<a id="6-count-bets"></a>
### 6. Count bets

```bash
curl "http://localhost:8080/api/bets/count"
```

---

<a id="7-get-one-bet-by-id"></a>
### 7. Get one bet by ID

```bash
curl "http://localhost:8080/api/bets/1"
```

---

<a id="8-delete-a-bet"></a>
### 8. Delete a bet

```bash
curl -X DELETE "http://localhost:8080/api/bets/1"
```

---

<a id="api-docs"></a>
## API docs

The project exposes REST endpoints under `/api`.

Security is currently configured to permit all requests and disable CSRF, which is convenient for local development but should be revisited before production deployment.

In the project you can find the `Jackpot project.postman_collection.json` file, which can be imported into Postman and used to test the functionalities from the task.

<a id="main-endpoints"></a>
### Main endpoints

| Entity | Base endpoint | Supported operations |
|---|---:|---|
| Bet | `/api/bets` | `POST`, `GET`, `GET /count`, `GET /{id}`, `PUT /{id}`, `PATCH /{id}`, `DELETE /{id}` |
| Jackpot | `/api/jackpots` | `POST`, `GET`, `GET /count`, `GET /{id}`, `PUT /{id}`, `PATCH /{id}`, `DELETE /{id}` |
| Jackpot Contribution | `/api/jackpot-contributions` | `POST`, `GET`, `GET /count`, `GET /{id}`, `PUT /{id}`, `PATCH /{id}`, `DELETE /{id}` |
| Jackpot Contribution Config | `/api/jackpot-contribution-configs` | `POST`, `GET`, `GET /count`, `GET /{id}`, `PUT /{id}`, `PATCH /{id}`, `DELETE /{id}` |
| Jackpot Reward | `/api/jackpot-rewards` | `POST`, `GET`, `GET /count`, `GET /{id}`, `PUT /{id}`, `PATCH /{id}`, `DELETE /{id}` |
| Jackpot Reward Config | `/api/jackpot-reward-configs` | `POST`, `GET`, `GET /count`, `GET /{id}`, `PUT /{id}`, `PATCH /{id}`, `DELETE /{id}` |

<a id="common-query-parameters"></a>
### Common query parameters

Collection endpoints support pagination:

```text
?page=0&size=20&sort=id,desc
```

Criteria filtering is available through the generated criteria classes. Typical JHipster-style filters include:

```text
/api/bets?id.equals=1
/api/bets?betAmount.greaterThan=10
/api/jackpots?currentJackpotAmount.greaterThan=100
```

<a id="openapi-swagger-note"></a>
### OpenAPI / Swagger note

The project includes `springdoc-openapi-starter-common`, but it does not currently include the Swagger UI dependency. If you want a browser API UI, add the Springdoc WebMVC UI dependency and then check the generated documentation route, commonly:

```text
/swagger-ui.html
/v3/api-docs
```

---

<a id="folder-structure-explanation"></a>
## Folder structure explanation

```text
jackpotprojectplain/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── HELP.md
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── sporty/
│   │   │           └── jackpot/
│   │   │               ├── DemoApplication.java
│   │   │               ├── config/
│   │   │               ├── controller/
│   │   │               ├── kafka/
│   │   │               ├── model/
│   │   │               ├── repository/
│   │   │               └── service/
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── config/
│   │       │   └── liquibase/
│   │       │       ├── changelog/
│   │       │       ├── data/
│   │       │       ├── fake-data/
│   │       │       └── master.xml
│   │       ├── static/
│   │       └── templates/
│   └── test/
│       └── java/
│           └── com/
│               └── sporty/
│                   └── jackpot/
└── target/
```

<a id="important-folders"></a>
### Important folders

| Folder | Purpose |
|---|---|
| `src/main/java/com/sporty/jackpot/config` | Spring configuration for Kafka, H2, and security. |
| `src/main/java/com/sporty/jackpot/controller` | REST resources/controllers. |
| `src/main/java/com/sporty/jackpot/controller/errors` | Custom API error handling classes. |
| `src/main/java/com/sporty/jackpot/controller/responseutils` | Response headers, pagination, and optional response helpers. |
| `src/main/java/com/sporty/jackpot/kafka` | Kafka message DTO, producer, and consumer. |
| `src/main/java/com/sporty/jackpot/model` | JPA entities. |
| `src/main/java/com/sporty/jackpot/model/enumeration` | Domain enumerations such as `ConfigurationType`. |
| `src/main/java/com/sporty/jackpot/repository` | Spring Data JPA repositories. |
| `src/main/java/com/sporty/jackpot/service` | Service classes used by controllers. |
| `src/main/java/com/sporty/jackpot/service/criteria` | Criteria objects for filtering API results. |
| `src/main/java/com/sporty/jackpot/service/dto` | DTO classes exposed through the REST API. |
| `src/main/java/com/sporty/jackpot/service/mapper` | MapStruct mapper interfaces. |
| `src/main/resources/config/liquibase/changelog` | Liquibase XML migration files. |
| `src/main/resources/config/liquibase/fake-data` | CSV seed/fake data files. |
| `target` | Generated build output. This should normally not be committed. |

---

<a id="development-notes"></a>
## Development notes

- The database is in-memory H2, so data is reset when the application restarts unless persistence is configured differently.
- Liquibase owns the schema because `spring.jpa.hibernate.ddl-auto=none`.
- Kafka must be running before using `POST /api/bets`, otherwise publishing the bet event can fail.
- The Kafka topic expected by the application is `jackpot-bets`.
- Security currently permits all requests. Add proper authentication/authorization before production use.
- `KafkaConfig.java` currently hardcodes Kafka bootstrap server `localhost:9092`. Externalize this if you plan to deploy to other environments.

---

<a id="troubleshooting"></a>
## Troubleshooting

<a id="kafka-topic-does-not-exist"></a>
### Kafka topic does not exist

Create it manually:

```bat
bin\windows\kafka-topics.bat --create --topic jackpot-bets --bootstrap-server localhost:9092
```

---

<a id="kafka-connection-refused"></a>
### Kafka connection refused

Check that Kafka is running:

```bat
bin\windows\kafka-server-start.bat config\server.properties
```

Also confirm the app is using:

```text
localhost:9092
```

---

<a id="h2-console-does-not-load-correctly"></a>
### H2 console does not load correctly

The project disables frame options in `SecurityConfig`, which is needed for the H2 console UI. Open:

```text
http://localhost:8080/h2-console
```

Use:

```text
JDBC URL: jdbc:h2:mem:jackpot
Username: admin
Password: admin
```

---

<a id="build-fails-because-java-version-is-wrong"></a>
### Build fails because Java version is wrong

Check:

```bash
java -version
```

Use Java 17 or newer.

Also check `JAVA_HOME`.

#### Windows

```bat
echo %JAVA_HOME%
```

#### Linux / macOS

```bash
echo $JAVA_HOME
```
