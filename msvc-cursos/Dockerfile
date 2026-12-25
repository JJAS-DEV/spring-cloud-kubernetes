#le damos un nombre para ejecutar cosas
FROM eclipse-temurin:21-jdk-alpine as builder

WORKDIR /app/msvc-cursos

COPY ./pom.xml /app

COPY ./msvc-cursos/.mvn ./.mvn
COPY ./msvc-cursos/mvnw .
COPY ./msvc-cursos/pom.xml .

# RUN ./mvnw clean package \
#     -Dmaven.test.skip=true \
#     -Dspring-boot.repackage.skip=true \
#     && rm -rf ./target/

RUN ./mvnw dependency:go-offline

COPY ./msvc-cursos/src ./src

RUN ./mvnw clean package -DskipTests

FROM  eclipse-temurin:21-jdk-alpine  

WORKDIR /app


COPY --from=builder /app/msvc-cursos/target/msvc-cursos-0.0.1-SNAPSHOT.jar .

EXPOSE 8002

CMD ["java","-jar","msvc-cursos-0.0.1-SNAPSHOT.jar"]
