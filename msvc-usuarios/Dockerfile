#le damos un nombre para ejecutar cosas
FROM eclipse-temurin:21-jdk-alpine as builder

WORKDIR /app/msvc-usuarios

COPY ./pom.xml /app

COPY ./msvc-usuarios/.mvn ./.mvn
COPY ./msvc-usuarios/mvnw .
COPY ./msvc-usuarios/pom.xml .

RUN ./mvnw clean package \
    -Dmaven.test.skip=true \
    -Dspring-boot.repackage.skip=true \
    && rm -rf ./target/


    # RUN ./mvnw dependency:go-offline

COPY ./msvc-usuarios/src ./src

RUN ./mvnw clean package -DskipTests

FROM  eclipse-temurin:21-jdk-alpine  

WORKDIR /app


COPY --from=builder /app/msvc-usuarios/target/msvc-usuarios-0.0.1-SNAPSHOT.jar .

EXPOSE 8001

CMD ["java","-jar","msvc-usuarios-0.0.1-SNAPSHOT.jar"]
