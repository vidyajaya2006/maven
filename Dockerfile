From eclipse-temurin:21
WORKDIR /app
COPY LoginApp.java /app
RUN javac LoginApp.java
CMD ["java","LoginApp"]
