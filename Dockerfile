FROM payara/micro:6.2023.10
COPY target/*.war ${DEPLOY_DIR}
ENTRYPOINT ["java", "-jar", "payara-micro.jar", "--deploy", "app.war", "--port", "8080"]