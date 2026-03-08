# Challenge-Conversor-de-Monedas
Practicando con Java: Challenge Conversor de Monedas
Conversor de Monedas (Java + ExchangeRate-API)
Este proyecto es una aplicación de consola en Java que permite realizar conversiones de divisas en tiempo real. Utiliza la arquitectura MVC (Modelo-Vista-Controlador) para separar las responsabilidades y consume datos actualizados mediante una API externa.

🚀 Características
Tasas en tiempo real: Conexión con la API de ExchangeRate-API.

Arquitectura MVC: Separación clara entre la lógica de negocio, la interacción con el usuario y el flujo de la aplicación.

Menú Interactivo: Interfaz de usuario amigable por consola.

Seguridad: Manejo de claves de API mediante variables de entorno.

🏗️ Arquitectura (MVC)
El proyecto está organizado de la siguiente manera:

Modelo (ServicioCambio.java): Gestiona las peticiones HTTP y el procesamiento del JSON recibido de la API.

Vista (VistaConsola.java): Encargada de mostrar los menús y capturar los datos ingresados por el usuario.

Controlador (ControladorConversor.java): Coordina la interacción entre la Vista y el Modelo.

🛠️ Tecnologías utilizadas
Java 17+ (o versión superior)

HttpClient: Para realizar las solicitudes asíncronas a la API.

Gson (Google): Para la deserialización de los datos JSON.

ExchangeRate-API: Como fuente de datos de divisas.

👤 Autor
Jose Manuel Briones Hernandez - Desarrollador de Software