# 🕸️ La Batalla de Hawkins: Simulación del Mundo del Revés

![Versión](https://img.shields.io/badge/Versión-1.0-red?style=for-the-badge&logo=netflix)
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![NetBeans](https://img.shields.io/badge/IDE-NetBeans-1B6AC6?style=for-the-badge&logo=apache-netbeans-ide&logoColor=white)

Este proyecto es una simulación avanzada de sistemas concurrentes y distribuidos basada en el universo de *Stranger Things*. Desarrollado para la asignatura de **Programación Avanzada**.

---

## 🌌 Descripción del Sistema

El software modela la lucha entre los habitantes de Hawkins y las criaturas de la dimensión paralela liderada por Vecna. Se enfoca en la resolución de problemas de sincronización, gestión de hilos y acceso remoto.

### 🛠️ Tecnologías Utilizadas
* **Lenguaje:** Java 17+-
* **Compilador:** JDK 25
* **Concurrencia:** Uso de Threads y mecanismos de comunicación sincronizada.
* **Comunicación:** RMI (Remote Method Invocation) / Sockets.
* **Persistencia:** Logs en tiempo real en archivo `.txt`.

---

## 🕹️ Mecánicas de Simulación

### 🧒 Los Niños (Hilos `NXXXX`)
1.  **Inicio:** Se reúnen en el **Sótano Byers**.
2.  **Incursión:** Cruzan a través de 4 portales (Bosque, Laboratorio, Centro Comercial, Alcantarillado) en grupos coordinados.
3.  **Misión:** Recolectan "Sangre de Vecna" (3-5 seg) evitando ser detectados.
4.  **Escape:** Regresan a Hawkins con prioridad de paso en los portales.

### 👾 Los Demogorgons (Hilos `DXXXX`)
* Patrullan zonas del Upside Down de forma aleatoria.
* Si encuentran un niño, inician un ataque (probabilidad de éxito: 33%).
* **Evolución:** Por cada 8 capturas en **La Colmena**, nace un nuevo Demogorgon.

---

## 🌪️ Eventos Globales (Dinámica de Juego)
El sistema genera eventos aleatorios cada 30-60 segundos que afectan a todos los hilos activos:

| Icono | Evento | Impacto en el Sistema |
| :---: | :--- | :--- |
| 🔌 | **Apagón** | Bloquea portales y congela demogorgons en sus zonas. |
| ⛈️ | **Tormenta** | Ralentiza la recolección y enfurece a las criaturas. |
| 🚲 | **Eleven** | Libera niños capturados y aturde a los enemigos. |
| 🧠 | **Red Mental** | Los demogorgons ignoran el azar y cazan en grupo. |

---

## 🖥️ Monitorización Remota (Dashboard UI)

El proyecto incluye un **Cliente Remoto** que permite visualizar:
* 📊 **Estadísticas:** Conteo de niños por zona y estado de portales.
* 🏆 **Ranking de Caza:** Top 3 demogorgons más letales.
* 🛑 **Control:** Interruptor remoto para pausar/reanudar la simulación.

> [!NOTE]
> Todos los eventos críticos se vuelcan automáticamente en el fichero `hawkins.txt` con precisión de milisegundos.

---
## Aviso
Este repositorio únicamente existe con fines educativos. Cualquier copia o uso entero o parcial para la realizacion de una actividad evaluativa de la Universidad de Alcalá de Henares (UAH) de similares características no está autorizado. Si se hace un mal uso de este repositorio, la responsabilidad recaerá en dicha persona que decida usarlo. __No me hago responsable de cualquier mal uso que se le pueda dar__.  

## 🚀 Instalación y Ejecución

1. **Clonar el repositorio:**
   ```bash
   git clone [https://github.com/zeredev/batalla-hawkins.git](https://github.com/zeredev/batalla-hawkins.git)
