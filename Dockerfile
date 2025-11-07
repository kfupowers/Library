# Используем официальный образ Tomcat
FROM tomcat:10-jre17

# Удаляем стандартные приложения (опционально, для безопасности)
RUN rm -rf /usr/local/tomcat/webapps/*

# Копируем ваш WAR-файл в контейнер
# ЗАМЕНИТЕ "your-app.war" на имя вашего файла
COPY target/OnlineLibrary-1.0-SNAPSHOT.war /usr/local/tomcat/webapps/ROOT.war


EXPOSE 8080
