# 🦖 Seguridad en un parque de dinosaurios con sistemas multiagente

Simulación de la seguridad de un parque temático de dinosaurios, donde varios **agentes autónomos** se comunican entre sí para detectar incidentes, reportarlos y decidir cómo responder.

Proyecto académico del curso **Software Inteligente** de la **Universidad Nacional Mayor de San Marcos (UNMSM)**, desarrollado en **Java** con **JADE**, un framework para construir sistemas multiagente.

## ¿Cómo funciona?

Cada 5 segundos ocurre un evento aleatorio en el parque. La información pasa de un agente a otro hasta llegar a quien toma la decisión:

```mermaid
flowchart LR
    S["🎲 Simulador<br/>genera eventos"] -->|evento| G["💂 Guardia<br/>recibe y reporta"]
    G -->|reporte| O["🖥️ Operador central<br/>decide la acción"]
    O -.->|confirmación| G
```

| Evento | Respuesta del operador central |
|---|---|
| Cerca afectada en el recinto del T-Rex | Enviar equipo de seguridad y mantenimiento |
| Robo en la tienda de souvenirs | Avisar a la policía |
| Persona sospechosa en la zona infantil | Revisar cámaras y verificar identidad |
| Todo normal | Ninguna |

Cada guardia vigila una zona y atiende los incidentes que ocurren en ella. Si una zona se queda sin guardia, otro toma su lugar.

Los agentes no están conectados de antemano: cada uno publica el servicio que ofrece en un directorio común (las "páginas amarillas" de JADE) y ahí encuentra a los demás. Gracias a eso se pueden sumar más guardias sin modificar el código. Y si un operador central se cae, los guardias lo detectan y dejan de enviarle reportes hasta que vuelva.

## Ejemplo de ejecución

```text
Evento: Cerca afectada en recinto T-Rex
GuardiaRex recibio (REQUEST) de Simulador: Cerca afectada en recinto T-Rex
GuardiaRex envia reporte al operador central.
OperadorCentral recibio reporte de GuardiaRex
* Accion: Enviar equipo de seguridad y mantenimiento.
* Incidentes atendidos: 1
GuardiaRex recibio confirmacion de OperadorCentral: Enviar equipo de seguridad y mantenimiento.
```

## Conceptos aplicados

- Diseño de agentes autónomos con roles y comportamientos propios
- Comunicación por mensajes con el estándar FIPA-ACL
- Registro y descubrimiento dinámico de servicios
- Programación orientada a objetos en Java

## Cómo ejecutarlo

Solo necesitas tener instalado el JDK de Java; JADE ya viene incluido en el repositorio. Desde la carpeta del proyecto, en Windows:

```bash
javac -encoding UTF-8 -cp ".;jade.jar" agentes/*.java behaviours/*.java

java -cp ".;jade.jar" jade.Boot -gui -agents "OperadorCentral:agentes.OperadorCentral;GuardiaRex:agentes.GuardiaAgent(T-Rex);GuardiaTienda:agentes.GuardiaAgent(Tienda);GuardiaInfantil:agentes.GuardiaAgent(Infantil);Simulador:agentes.SimuladorEventos"
```

En Linux o macOS, usa `".:jade.jar"` en lugar de `".;jade.jar"`.

El valor entre paréntesis es la zona que vigila cada guardia. La opción `-gui` abre el panel de JADE, desde donde se pueden ver los agentes activos.

## Autor

**Guillermo Calle** · [GitHub](https://github.com/Guillermocr221)
