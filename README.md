# Sistema de rutas con listas ligadas en Java

Proyecto para gestionar rutas de transporte urbano o turistico mediante una lista ligada de paradas.

## Funciones incluidas

- Agregar parada.
- Seleccionar parada.
- Modificar parada.
- Eliminar parada.
- Mostrar las paradas de la ruta.
- Guardar ruta en archivo JSON.
- Cargar ruta guardada desde archivo JSON.
- Calcular distancia total aproximada de la ruta.

## Datos de cada parada

Cada parada contiene:

- Nombre de la parada.
- Latitud.
- Longitud.
- Tiempo estimado de llegada.
- Descripcion opcional.

## Estructura

```text
RutasListaLigadaJava/
├── src/
│   ├── Main.java
│   ├── Parada.java
│   ├── NodoParada.java
│   └── ListaLigadaRuta.java
├── data/
│   └── ruta_guardada.json
└── README.md
```

## Como ejecutar

Desde la carpeta principal del proyecto:

```bash
javac src/*.java
java -cp src Main
```

## Ruta usada

El ejemplo usa una ruta turistica de Medellin con paradas como Parque Berrio, Museo de Antioquia, Plaza Botero, Estacion Universidad y Jardin Botanico.

El usuario puede agregar, modificar o eliminar las paradas que desee desde el menu de consola.
# RepositorioParadas
