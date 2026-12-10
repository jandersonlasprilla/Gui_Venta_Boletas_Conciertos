#  CaliPass — Sistema de Gestión de Venta de Boletas para Conciertos

Aplicación de escritorio desarrollada en **Java Swing** bajo una **arquitectura por capas**, diseñada para gestionar la venta de boletería de conciertos próximos con identidad visual inspirada en plataformas líderes de boletería (`#FFFFFF`, `#F4F6F8`, `#1F262D`, `#026CDF`, `#0152AD`).

---

## 🎥 Video Explicativo del Proyecto

En el siguiente enlace de Google Drive se encuentra el video demostración del proceso en GitHub (creación del repositorio, levantamiento de requerimientos y carga del proyecto):

* 🔗 **https://drive.google.com/file/d/1N39KkZCVp1Bx0vC8Nlogl8X8a_gD5GgX/view?usp=sharing**

---

## 📂 Estructura del Repositorio

El repositorio está organizado para separar el código fuente, los diseños visuales y la documentación de respaldo:

```text
gui-venta-boletas-conciertos/
├── src/                                    # Código fuente completo organizado por capas
│   └── Main.java                       # Punto de entrada de la aplicación
│   ├── Modelo/
│   │   ├── Concierto.java                  # Entidad de eventos/conciertos próximos
│   │   └── Compra.java                     # Entidad de compra y generación de comprobante
│   ├── Servicio/
│   │   ├── AuthService.java                # Validación de credenciales de acceso
│   │   └── VentaService.java               # Reglas de negocio (límite de 3 boletas por cédula y cola de compras)
│   └── Vista/
│       ├── EstilosCaliPass.java            # Paleta corporativa y tipografías
│       ├── LogoPanel.java                  # Renderizado gráfico del logotipo CaliPass
│       ├── LoginFrame.java                 # Ventana inicial de inicio de sesión
│       └── PrincipalFrame.java             # Ventana principal con las 3 pestañas de gestión
├── CaliPass Wireframe Y Mockup.drawio      # Diseño estructural (Wireframe) y visual (Mockup) realizado en draw.io
├── Investigación EstructurasDeDatos.pdf      # Documento de investigación sobre estructuras de datos aplicadas
├── .gitignore                              # Exclusión de archivos temporales y compilados
└── LICENCIA                                # Licencia del repositorio
