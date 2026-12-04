# Recuperación challenge 2: invernadero inteligente

La base compila, pero la decisión de riego aún no está implementada. Lee [CHALLENGE.md](CHALLENGE.md) para conocer la regla, pruebas, acciones y entrega. El ejemplo usa datos de riego ficticios.

## Preparación y ejecución

Necesitas JDK 21, Git, Docker funcionando y conexión a internet para descargar Gradle, dependencias e imágenes si no están disponibles. Clona el repositorio. Solicita acceso a la docente si el repositorio es privado. Abre la terminal en la raíz.

En macOS/Linux:
```sh
chmod +x gradlew
./gradlew clean test
./gradlew classes
java -cp build/classes/java/main Invernadero 20 30 si
```
En Windows PowerShell, reemplaza los dos comandos Gradle por `./gradlew.bat clean test` y `./gradlew.bat classes`; no necesitas `chmod`. El comando Java es el mismo. Inicialmente aparecerá «Regla de riego pendiente de implementar». Una prueba verde inicial solo indica que se detecta ese estado pendiente, no que la regla funcione.

## Activar Actions, rama y Pull Request

La plantilla `plantilla-ci.yml.txt` es un ejemplo ya preparado. Copia su contenido a `.github/workflows/ci.yml` antes de publicar tus cambios; GitHub Actions detecta el archivo YAML en esa carpeta. Si Actions está deshabilitado o no tienes permiso para añadir workflows, avisa a la docente.

Si tienes acceso de escritura, crea una rama y publícala en este repositorio. Si no, consulta con la docente si usarás un fork y si está habilitado para este repositorio privado. No trabajes directamente sobre `main`.
```sh
git switch -c recuperacion/tu-nombre
git add .
git commit -m "Implementa y prueba decision de riego"
git push -u origin recuperacion/tu-nombre
```
Abre un Pull Request hacia `main`, no hagas merge y entrega su enlace junto con la información solicitada en el challenge.

## Imagen y contenedor

El Dockerfile proporcionado compila el código actual dentro de la construcción de la imagen. En la primera ejecución puede descargar imágenes base de internet. Desde la raíz:
```sh
docker build -t invernadero:1.0 .
docker run --rm invernadero:1.0 20 30 si
docker run --rm invernadero:1.0 30 30 si
```
Después de implementar la regla deben aparecer `ACTIVAR RIEGO` y `NO ACTIVAR RIEGO`. Tras cambiar código vuelve a construir la imagen. `--rm` elimina el contenedor al terminar, no la imagen.
