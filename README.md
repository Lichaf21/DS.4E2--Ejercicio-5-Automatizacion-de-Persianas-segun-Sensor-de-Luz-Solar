# DS.4E2--Ejercicio-5-Automatizaci-n-de-Persianas-seg-n-Sensor-de-Luz-Solar

## Explicacion y Razonamiento de la Solucion

Para resolver este ejercicio de automatizacion domotica, aplique el patron Observer para permitir que un sensor fotoelectrico notifique de forma automatica y desacoplada a multiples dispositivos actuadores (persianas motorizadas y luces interiores) cuando cambia la intensidad de la luz solar exterior.

El razonamiento de la solucion fue el siguiente:

* La interfaz (ObservadorLuz): Define el contrato comun mediante el metodo actualizarNivelLuz que recibe el valor en lux y el estado cualitativo de la luz solar.
* La interfaz (SujetoSensorLuz): Declara los metodos para registrar, desvincular y notificar a los observadores.
* El Sujeto Concreto (SensorLuzSolar): Encapsula la medicion de luminosidad en lux. Al invocar el metodo cambiarLuminosidad, evalua el nivel de radiacion (Sol Intenso, Luz Moderada o Baja Luminosidad) y notifica de inmediato a todos los dispositivos registrados.
* Los Observadores Concretos (PersianasMotorizadas y LucesInteriores): Implementan la interfaz para reaccionar de forma coordinada. Las persianas se cierran o abren segun el brillo solar y las luces interiores ajustan su nivel de atenuacion o encendido.

Con esta estructura se garantiza que la adicion de nuevos dispositivos automatizados no requiera ninguna modificacion en el codigo fuente del sensor de luz.

<img width="911" height="582" alt="image" src="https://github.com/user-attachments/assets/8d282888-4e5b-416f-9349-20de3c0a667b" />
