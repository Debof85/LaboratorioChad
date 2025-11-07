# 🧪 Gestor de Experimentos - Laboratorio Chad

Proyecto final de Java (POO) para gestionar investigadores y experimentos científicos en el **Laboratorio Chad**.  
Permite registrar investigadores, crear experimentos químicos y físicos, visualizar estadísticas y generar reportes desde un menú interactivo por consola.

---

## 🧭 Funcionalidades principales

✅ Registrar investigadores.  
✅ Registrar experimentos (químicos y físicos).  
✅ Mostrar listado de experimentos con su tipo y resultado.  
✅ Calcular:
- Total de experimentos exitosos y fallidos.
- Promedio de duración.
- Porcentaje de éxito global.
- Experimento de mayor duración.
  ✅ Identificar el investigador con más experimentos.  
  ✅ Exportar los datos de investigadores a un archivo **CSV**.

---

 Tecnologías utilizadas

- **Java 21**
- **Maven** (estructura estándar)
- **Programación Orientada a Objetos**
    - Encapsulamiento
    - Herencia y polimorfismo
    - Composición
    - Interfaces y servicios
- **Streams API** (para cálculos y reportes)
- **CSV export** con `FileWriter`

---

## 📂 Estructura de paquetes
com.laboratoriochad\
├── app\
│ └── Main.java\
├── modelo\
│ ├── Investigador.java\
│ ├── Experimento.java\
│ ├── ExperimentoQuimico.java\
│ └── ExperimentoFisico.java\
├── servicios\
│ └── ServicioLaboratorio.java\
└── interfaces\
└── Exportable.java\
