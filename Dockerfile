# Imagem Docker do jogo Discoveries Battleship Game (Ficha 6, alínea D.2)
#
# Antes de construir a imagem é preciso gerar o jar executável:
#   mvn clean package                      -> target/battleship-game.jar
#   docker build -t battleship-game:latest .
#   docker run -it --rm battleship-game:latest
#
# O jogo é de consola (lê comandos do teclado), por isso corre-se com -it.

# Só é preciso o Java Runtime (JRE) 17, a versão usada pelo projeto
FROM eclipse-temurin:17-jre

WORKDIR /app

# Copia o jar executável (com o log4j lá dentro) gerado pelo maven-shade-plugin
COPY target/battleship-game.jar app.jar

# Arranca o jogo
ENTRYPOINT ["java", "-jar", "app.jar"]
