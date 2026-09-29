# Utilisation d'un environnement Java 17 officiel allégé
FROM eclipse-temurin:17-jre-alpine

# Définition du répertoire de travail dans le conteneur
WORKDIR /app

# Copie du Fat JAR généré par Maven lors du pipeline Actions
COPY student-manager/target/*-jar-with-dependencies.jar app.jar

# Commande exécutée au démarrage du conteneur
ENTRYPOINT ["java", "-jar", "app.jar"]