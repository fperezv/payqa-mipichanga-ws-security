FROM adoptopenjdk/openjdk11

MAINTAINER Fabian Perez <fperezv@payqa.dev>

ADD payqa-mipichanga-ws-security-api/target/payqa-mipichanga-ws-security.jar payqa-mipichanga-ws-security.jar

ENTRYPOINT ["java", "-jar", "payqa-mipichanga-ws-security.jar"]