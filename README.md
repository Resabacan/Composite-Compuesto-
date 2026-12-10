# Composite — Estructura electrónica del TendaK 2WD

## Problema y caso de uso
El carrito inteligente TendaK 2WD está formado por elementos individuales (por ejemplo, motores y sensores) que también pueden organizarse en conjuntos. Se requiere consultar el estado y el consumo estimado tanto de una pieza individual como de todo el sistema, sin que el cliente tenga que distinguir manualmente cada nivel de la estructura.

## Patrón aplicado
Se implementa **Composite** mediante la interfaz común `ComponenteCarrito`.
- **Componente:** `ComponenteCarrito`, define las operaciones que el cliente usa.
- **Hoja:** `Motor` y `SensorUltrasonico`, elementos individuales sin hijos.
- **Compuesto:** `ConjuntoElectronico`, mantiene una colección de componentes y permite `agregar` y `quitar`. Ejecuta operaciones recorriendo a sus hijos recursivamente; un hijo también puede ser otro compuesto.

El cliente llama `mostrarEstado` y `obtenerConsumoTotal` tanto sobre una hoja como sobre `sistemaCarrito`. La estructura contiene un conjunto de motores anidado y un sensor, por lo que el consumo se calcula de forma recursiva.

## Interfaz uniforme: beneficio y limitación
La interfaz común permite tratar hojas y compuestos de la misma manera y simplifica el código cliente. Sin embargo, puede ocultar diferencias: una hoja no tiene hijos, mientras que un compuesto sí permite agregarlos o quitarlos. En este ejemplo, `agregar` y `quitar` pertenecen al compuesto, no a la interfaz común, para evitar operaciones sin sentido en las hojas.

## Estructura de carpetas
```text
Composite_TendaK_GitHub/
├── README.md
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.png
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── src/mx/com/cuh/tendak/
    ├── componente/ComponenteCarrito.java
    ├── hoja/Motor.java
    ├── hoja/SensorUltrasonico.java
    ├── compuesto/ConjuntoElectronico.java
    └── app/Principal.java
```

## Requisitos
- JDK 8 o superior.
- Terminal o IDE Java como Eclipse.
- No requiere bibliotecas externas.

## Ejecución desde la raíz
En Windows (PowerShell o CMD):
```bash
mkdir bin
javac -encoding UTF-8 -d bin src/mx/com/cuh/tendak/componente/*.java src/mx/com/cuh/tendak/hoja/*.java src/mx/com/cuh/tendak/compuesto/*.java src/mx/com/cuh/tendak/app/*.java
java -cp bin mx.com.cuh.tendak.app.Principal
```
En Eclipse: crear un proyecto Java, importar la carpeta `src` y ejecutar `Principal.java`.

## Resultado esperado
La hoja `Motor izquierdo` muestra 3.0 W. El sistema compuesto recorre el conjunto de motores y el sensor HC-SR04, sumando 6.5 W. La prueba agrega temporalmente un sensor de 0.2 W (total 6.7 W) y después lo quita (regresa a 6.5 W).

## UML e infografía
Los diagramas de clases y secuencia están en `docs/uml/` exclusivamente como SVG. La infografía elaborada para este caso está en `docs/infografia_patron.png`.
