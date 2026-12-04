# Recuperación del challenge 2: invernadero inteligente

**Desarrollo de Software II · Individual · 90 minutos · Calificación sobre 5,0.**

Un invernadero ficticio decide si activa el riego a partir de la humedad de la tierra, un umbral y la disponibilidad de agua. El programa base recibe los datos por consola, pero la decisión está pendiente. El proyecto ya trae Gradle Wrapper, una plantilla de GitHub Actions y un Dockerfile. La plantilla está en `plantilla-ci.yml.txt`: copia su contenido al archivo `.github/workflows/ci.yml` para activar el workflow. No necesitas escribirla desde cero.

## Regla que debes implementar

- Humedad y umbral son porcentajes enteros entre 0 y 100, incluidos. Valores fuera de ese intervalo deben generar `IllegalArgumentException` con un mensaje claro.
- Activa el riego solamente si la humedad es **estrictamente menor** que el umbral **y** el depósito tiene agua.
- Si la humedad es igual o superior al umbral, o el depósito no tiene agua, no actives el riego.

Implementa la regla en `EvaluadorRiego.necesitaRiego`. No simules sensores ni conectes una bomba real.

## Lo que debes hacer

1. Lee la base, ejecuta los comandos del README y explica por qué la prueba inicial verde no demuestra que el riego funcione. Esa prueba comprueba deliberadamente que la regla está pendiente: al implementarla debes sustituirla por pruebas de la regla, sin conservar una expectativa obsoleta.
2. Implementa la regla y crea **pruebas automatizadas JUnit** que cubran: humedad inferior, igual y superior al umbral; depósito sin agua; 0 y 100 como valores válidos; humedad fuera de rango; y umbral fuera de rango. Incluye resultados esperados concretos. Ejecuta `clean test` y consulta el reporte. No elimines ni deshabilites pruebas válidas para obtener verde.
3. Crea `.github/workflows/ci.yml` con el contenido de `plantilla-ci.yml.txt`, publica la rama y abre un Pull Request. En GitHub Actions localiza una ejecución asociada a tu commit: identifica evento, pasos, resultado y reporte descargable si se generó. Si no se genera, documenta lo observado; no supongas que existe. Explica qué permite concluir ese resultado y qué no.
4. Construye la imagen con el Dockerfile y ejecuta los dos ejemplos del README. Muestra o registra entradas y salida observada. Explica la diferencia entre imagen y contenedor y por qué debes reconstruir la imagen tras modificar el código.
5. Consulta la API pública de imágenes de NASA: `https://images-api.nasa.gov/search?q=greenhouse&media_type=image&page_size=2`. En la respuesta JSON identifica un título en `collection.items[].data[].title` y, si existe, una dirección de imagen en `collection.items[].links[].href`. Esta consulta es independiente de la regla de riego; no debes integrar la API al proyecto. Explica qué se pidió y qué información se obtuvo. Si no hay resultados, no hay `links` o no hay conexión, registra exactamente lo observado; no afirmes una consulta exitosa sin comprobarla.

## Casos de referencia

| Humedad | Umbral | Depósito | Resultado esperado |
|---:|---:|---|---|
| 20 | 30 | Sí | ACTIVAR RIEGO |
| 30 | 30 | Sí | NO ACTIVAR RIEGO |
| 40 | 30 | Sí | NO ACTIVAR RIEGO |
| 20 | 30 | No | NO ACTIVAR RIEGO |
| -1 | 30 | Sí | Error de entrada |

## Entrega

Entrega el enlace al Pull Request sin fusionar y el enlace a la ejecución de Actions. En la descripción incluye una tabla con entradas y resultados esperados y observados de tus pruebas; el resultado de las dos ejecuciones Docker; la explicación de imagen y contenedor; la consulta a NASA o el problema observado; y lo que quedó pendiente. Prepárate para explicar tus decisiones individualmente. Ante problemas de instalación o acceso, avisa a la docente de inmediato.

## Tiempo sugerido

| Actividad | Minutos |
|---|---:|
| Revisar base y regla | 10 |
| Implementar y probar | 35 |
| Publicar y analizar Actions | 15 |
| Docker | 15 |
| API, evidencia y explicación | 15 |
| **Total** | **90** |

## Evaluación

| Criterio | Puntos |
|---|---:|
| Regla y validación de entradas | 1,50 |
| Pruebas automatizadas y límites | 1,25 |
| Análisis de Actions y reporte | 0,75 |
| Imagen, contenedor y ejecución | 0,75 |
| Interpretación de API y evidencia honesta | 0,50 |
| Claridad de entrega y explicación individual | 0,25 |
| **Total** | **5,00** |

Puedes consultar materiales del curso y documentación oficial. No uses IA generativa para producir análisis, código o respuestas durante el reto. Prepara el entorno antes de iniciar el tiempo.
