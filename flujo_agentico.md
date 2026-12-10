# Flujo agéntico — Patrón Composite

## Objetivo
Diseñar, implementar y validar una estructura jerárquica Java para representar componentes individuales y conjuntos de la parte electrónica del carrito TendaK 2WD.

## Entradas
- Enunciado y criterios de aceptación de la actividad.
- Contexto del proyecto personal TendaK 2WD.
- Requisitos de entrega: Java ejecutable, README, UML SVG e infografía PNG.

## Pasos realizados
1. Identificar elementos individuales del carrito: motores y sensor ultrasónico.
2. Definir `ComponenteCarrito` como interfaz común para hojas y compuestos.
3. Implementar `Motor` y `SensorUltrasonico` como hojas sin hijos.
4. Implementar `ConjuntoElectronico` con colección de componentes y operaciones para agregar y quitar.
5. Programar el recorrido recursivo para mostrar estado y sumar consumo.
6. Construir un conjunto de motores dentro de un sistema electrónico general.
7. Demostrar la misma operación sobre una hoja y sobre el compuesto.
8. Preparar README, diagramas UML SVG, infografía PNG y este documento.
9. Compilar y ejecutar el proyecto y revisar el resultado.

## Agentes o herramientas utilizadas
- Asistente de IA: apoyo en análisis de requisitos, diseño, código y documentación.
- Java JDK (`javac` y `java`): compilación y ejecución.
- Herramientas de generación de archivos: diagramas SVG e infografía PNG.
- Revisión humana: inspección de la estructura, nombres, lógica, documentos y salida.

## Archivos generados
- `src/`: interfaz, dos clases hoja, compuesto y clase principal.
- `README.md`: caso de uso, roles, estructura, requisitos y ejecución.
- `docs/uml/diagrama_clases.svg`: roles y relaciones de Composite.
- `docs/uml/diagrama_secuencia.svg`: llamada uniforme y recorrido recursivo.
- `docs/infografia_patron.png`: definición, funcionamiento, usos, ventajas y limitaciones.
- `docs/flujo_agentico.md`: este documento.

## Validación humana
Antes de entregar, el equipo debe:
- Importar el proyecto en Eclipse o compilarlo desde terminal.
- Confirmar que una hoja muestra su propio consumo de 3.0 W.
- Confirmar que el compuesto recorre el conjunto anidado y suma 6.5 W.
- Confirmar que agregar el componente temporal cambia el total a 6.7 W y quitarlo lo devuelve a 6.5 W.
- Abrir ambos SVG y revisar legibilidad y ubicación.
- Revisar ortografía y contenido de la infografía.
- Publicar el repositorio Git y entregar su URL en Classroom.

## Alcance y supuestos
Los consumos son valores ilustrativos para demostrar la estructura Composite; no representan mediciones eléctricas certificadas del hardware real. La demostración es una simulación Java y no controla físicamente el Arduino ni los motores.
