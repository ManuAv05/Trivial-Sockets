# Trivia en Red - Sockets en Java

Juego de trivia multijugador en red local usando sockets TCP en Java.

## Requisitos

- Java JDK 8 o superior

## Estructura del proyecto

| Archivo | Descripcion |
|---|---|
| `Servidor.java` | Punto de entrada del servidor. Acepta conexiones y espera el comando START |
| `HiloConexiones.java` | Hilo que acepta las conexiones de los jugadores en paralelo |
| `ClienteHandler.java` | Gestiona la comunicacion con cada jugador (un hilo por jugador) |
| `GameManager.java` | Logica del juego: preguntas, temporizador, correccion y ranking |
| `Pregunta.java` | Modelo de datos de una pregunta con sus 4 opciones y la respuesta correcta |
| `Cliente.java` | Punto de entrada del cliente que se conecta al servidor |
| `ReceptorMensajes.java` | Hilo del cliente que escucha los mensajes del servidor |

## Como compilar

Desde la carpeta del proyecto:

```
javac -d . *.java
```

## Como ejecutar

### 1. Iniciar el servidor

```
java Practica1_2_Manual.Servidor
```

El servidor arranca en el puerto 5000 y queda esperando jugadores.

### 2. Conectar clientes

Desde cada equipo de la red (o en terminales distintas para pruebas locales):

```
java Practica1_2_Manual.Cliente
```

Al conectarse, el servidor pide un nick al jugador. El jugador escribe su nombre y pulsa Enter.

**Nota:** Si el cliente se ejecuta desde otro equipo de la red, hay que cambiar `"localhost"` por la IP del servidor en `Cliente.java`.

### 3. Iniciar la partida

Cuando todos los jugadores esten conectados, el administrador escribe en la consola del servidor:

```
START
```

### 4. Jugar

- El servidor envia una pregunta a todos los jugadores al mismo tiempo.
- Cada jugador responde con el formato: `RESPUESTA|letra` (por ejemplo: `RESPUESTA|b`).
- Hay 30 segundos para responder cada pregunta.
- Tras cada pregunta se muestra un ranking parcial.
- Al terminar las 5 preguntas se muestra el ranking final y el ganador.

## Reglas

- Maximo 10 jugadores simultaneos.
- 5 preguntas tipo test con 4 opciones (a, b, c, d).
- Cada respuesta correcta suma 1 punto.
- Las respuestas incorrectas o fuera de tiempo no suman puntos.
- Solo se acepta una respuesta por pregunta y jugador.

## Ejemplo de uso

```
Servidor:
> Servidor de Trivia iniciado en el puerto 5000
> Esperando jugadores (maximo 10)...
> Escribe START en el servidor para comenzar la partida.
> Jugador conectado: Manuel
> Jugadores conectados: 1/10
> Jugador conectado: Carlos
> Jugadores conectados: 2/10
> START
> Partida iniciada con 2 jugadores

Cliente:
> Conectado al servidor de Trivia.
> Introduce tu nick:
> Manuel
> Bienvenido Manuel. Esperando a que el administrador inicie la partida...
> === LA PARTIDA HA COMENZADO ===
> --- Pregunta 1 de 5 ---
> Que clase de Java se usa para crear un servidor que escuche conexiones TCP?
>   a) Socket
>   b) ServerSocket
>   c) DatagramSocket
>   d) URLConnection
> Responde con: RESPUESTA|letra (tienes 30 segundos)
> RESPUESTA|b
> Correcto! +1 punto
```
