# Recuperación del challenge 2: mesa de ayuda universitaria

**Desarrollo de Software II · Individual · 90 minutos · Nota sobre 5,0**

## Contexto

La mesa de ayuda de una universidad clasifica solicitudes relacionadas con sus servicios digitales. El programa base recibe el número de personas afectadas, si el servicio está caído y si existe una alternativa disponible. La clasificación está pendiente de implementar. La aplicación es una simulación: no registra solicitudes reales ni requiere conexión con servicios universitarios.

## Reglas de clasificación

Aplica estas reglas **en el orden indicado**. Una vez se cumpla una regla, esa será la prioridad y no se aplicarán las siguientes:

1. **URGENTE:** el servicio está caído y no existe alternativa disponible, sin importar cuántas personas estén afectadas.
2. **ALTA:** si no es urgente, y el servicio está caído o afecta a 20 personas o más.
3. **NORMAL:** cualquier otro caso válido.

El número de personas afectadas debe ser mayor que cero; si no lo es, lanza `IllegalArgumentException` con un mensaje claro. Implementa estas reglas en `ClasificadorSolicitudes.clasificar` y devuelve exactamente `URGENTE`, `ALTA` o `NORMAL`. Conserva la interfaz de consola y su validación de las respuestas `si` y `no`.

Ejemplo de precedencia: si el servicio está caído, no hay alternativa y hay 25 personas afectadas, se cumplen condiciones de URGENTE y ALTA, pero el resultado debe ser **URGENTE**. No se pide memorizar YAML: se entrega una plantilla de Actions para utilizar y analizar.

## Trabajo por realizar

1. Revisa la base, ejecútala según el README e identifica los datos de entrada y la salida esperada. Explica por qué la prueba inicial verde no demuestra que la clasificación funcione. Esa prueba comprueba deliberadamente que el comportamiento está pendiente; reemplázala al implementar la regla.
2. Implementa la clasificación y escribe pruebas automatizadas JUnit. Deben cubrir como mínimo los casos de la tabla, incluida la precedencia, los límites 19 y 20 y un número de personas inválido. Para cada caso registra entrada, resultado esperado y observado. Ejecuta `clean test` y consulta el reporte. No elimines ni deshabilites pruebas válidas para conseguir un resultado verde.
3. Copia el contenido de `plantilla-ci.yml.txt` al archivo `.github/workflows/ci.yml`. Publica tu rama y abre un Pull Request. En Actions identifica una ejecución de tu commit, su evento, resultado y reporte si se generó. Explica qué permite concluir y qué no. Si no se genera el reporte o el workflow no se ejecuta, registra lo observado y avisa a la docente.
4. Construye la imagen con el Dockerfile entregado y ejecuta los ejemplos del README. Registra entrada y salida. Explica qué representan la imagen y el contenedor, y por qué hay que reconstruir la imagen al cambiar el código.
5. Consulta la API pública de imágenes de NASA: `https://images-api.nasa.gov/search?q=space&media_type=image&page_size=2`. Identifica un título en `collection.items[].data[].title` y, si existe, una dirección de imagen en `collection.items[].links[].href`. Explica qué pediste y qué recibiste. La consulta es independiente de la mesa de ayuda; no debes integrarla al programa. Si no hay resultados, imagen o conexión, registra lo observado sin afirmar que la consulta fue exitosa.

## Casos mínimos

| Personas | Servicio caído | Alternativa | Prioridad esperada | Qué comprueba |
|---:|---|---|---|---|
| 1 | Sí | No | URGENTE | Caída sin alternativa |
| 25 | Sí | No | URGENTE | Precedencia sobre ALTA |
| 1 | Sí | Sí | ALTA | Caída con alternativa |
| 19 | No | No | NORMAL | Por debajo del límite |
| 20 | No | Sí | ALTA | Igualdad en el límite |
| 0 | No | Sí | Error de entrada | Validación |

## Entrega

Entrega el enlace al Pull Request abierto, sin fusionar, y el enlace a la ejecución de Actions. En la descripción incluye los casos con entradas y resultados esperados y observados; las dos salidas Docker; la explicación de imagen y contenedor; lo encontrado en la API o el problema observado; y aquello que quedó pendiente. Prepárate para explicar individualmente cómo resolviste la precedencia y tus pruebas. Si tienes problemas de acceso o instalación, avisa a la docente inmediatamente.

## Organización sugerida

| Actividad | Tiempo |
|---|---:|
| Revisar la base y analizar reglas | 10 min |
| Implementar y probar | 35 min |
| Publicar y analizar Actions | 15 min |
| Docker | 15 min |
| Consulta de API, evidencia y explicación | 15 min |
| **Total** | **90 min** |

## Evaluación

| Criterio | Valor |
|---|---:|
| Clasificación, precedencia y validación | 1,50 |
| Pruebas automatizadas, límites y precedencia | 1,25 |
| Análisis de Actions y reporte | 0,75 |
| Imagen, contenedor y ejecución | 0,75 |
| Interpretación de API y evidencia honesta | 0,50 |
| Claridad de entrega y explicación individual | 0,25 |
| **Total** | **5,00** |

Se pueden consultar materiales del curso y documentación oficial. No uses IA generativa para producir análisis, código o respuestas durante el reto. Prepara el entorno antes de iniciar el tiempo.
