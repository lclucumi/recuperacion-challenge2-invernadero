# Recuperación challenge 2: mesa de ayuda universitaria

El programa compila y recibe datos, pero aún no clasifica solicitudes. Lee [CHALLENGE.md](CHALLENGE.md) para conocer reglas, pruebas y entrega. Aunque la dirección del repositorio diga «invernadero», el reto vigente es **mesa de ayuda**.

## Preparación y ejecución

Necesitas JDK 21, Git, Docker funcionando y conexión a internet para las primeras descargas. Si el repositorio es privado, solicita acceso a la docente. Clona y abre una terminal en la raíz del proyecto.

En macOS/Linux:
```sh
chmod +x gradlew
./gradlew clean test
./gradlew classes
java -cp build/classes/java/main MesaAyuda 25 si no
```
En PowerShell de Windows utiliza `./gradlew.bat clean test` y `./gradlew.bat classes` en lugar de los comandos Gradle anteriores; no necesitas `chmod`. El comando Java es el mismo. Inicialmente se muestra «Clasificación pendiente de implementar». Una prueba verde inicial solo confirma ese comportamiento pendiente.

## Activar Actions y publicar

Crea una rama propia desde `main`. La plantilla `plantilla-ci.yml.txt` ya está preparada: copia su contenido en `.github/workflows/ci.yml` antes de publicar. Si Actions está deshabilitado o no tienes permiso para añadir workflows, avisa a la docente. No trabajes directamente en `main`.

```sh
git switch -c recuperacion/tu-nombre
git add .
git commit -m "Implementa clasificacion de solicitudes"
git push -u origin recuperacion/tu-nombre
```

Si tienes acceso de escritura, publica la rama en este repositorio. Si no, consulta a la docente sobre el uso de un fork. Abre un Pull Request hacia `main` sin hacer merge y entrega el enlace con la información solicitada.

## Docker

El Dockerfile compila el código dentro de la imagen. La primera vez podría descargar imágenes base de internet:

```sh
docker build -t mesa-ayuda:1.0 .
docker run --rm mesa-ayuda:1.0 25 si no
docker run --rm mesa-ayuda:1.0 19 no no
```

Después de implementar la clasificación, deben mostrarse respectivamente `URGENTE` y `NORMAL`. Si cambias código, reconstruye la imagen. `--rm` elimina el contenedor al finalizar, no la imagen.
