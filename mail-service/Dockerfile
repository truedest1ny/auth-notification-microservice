FROM openjdk:21-jdk-slim as builder

RUN apt-get update && apt-get install -y maven

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src ./src

RUN mvn package -DskipTests

FROM openjdk:21-jdk-slim

WORKDIR /app

COPY --from=builder /app/target/mail-1.0.jar .

EXPOSE 8081

CMD ["java", "-jar", "mail-1.0.jar"]