FROM openjdk:21-jdk-slim as builder

RUN apt-get update && apt-get install -y maven

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src ./src

RUN mvn package -DskipTests

FROM openjdk:21-jdk-slim

WORKDIR /app

COPY --from=builder /app/target/auth-1.0.jar .

EXPOSE 8080

CMD ["java", "-jar", "auth-1.0.jar"]
