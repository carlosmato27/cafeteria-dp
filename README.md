
Sistema de Gestión de Pedidos - Cafetería DP 

Aplicación de consola desarrollada en Java (Apache NetBeans) que simula el flujo de creación, personalización y seguimiento de pedidos en una cafetería. El proyecto está estructurado aplicando principios de Programación Orientada a Objetos (POO) y tres patrones de diseño clásicos.

Arquitectura y Patrones de Diseño Implementados

El sistema separa sus responsabilidades en paquetes modulares según el patrón aplicado:

1. Patrón Factory Method (cafeteria.PatronFactory)

• Propósito: Centralizar y desacoplar la instanciación de las bebidas base del cliente.
• Implementación: La clase BebidaFactory recibe el tipo de café solicitado (americano o expreso) y devuelve una instancia de CafeAmericano o CafeExpreso bajo la abstracción común Producto, validando entradas inválidas mediante excepciones.

2. Patrón Decorator (cafeteria.PatronDecorator)

• Propósito: Añadir ingredientes adicionales de forma dinámica en tiempo de ejecución sin modificar las clases base ni crear múltiples subclases combinadas.
• Implementación: AgregadoDecorator hereda de Producto y envuelve mediante composición a una bebida existente. Los decoradores concretos (ConLeche y ConCrema) extienden la descripción del producto y suman su costo adicional al precio base.

3. Patrón Observer (cafeteria.PatronObserver)

• Propósito: Notificar automáticamente a los módulos interesados cada vez que un pedido cambia de estado.
• Implementación:
	• Sujeto (Pedido): Administra el ciclo de vida de la orden (con identificador autoincremental y resumen de consumo) y gestiona los suscriptores mediante arreglos estáticos de tamaño fijo (Observador[]), sin depender de colecciones dinámicas.
	• Observador (Observador / MonitorCocina): Recibe las alertas en tiempo real cada vez que Pedido actualiza su estado (por ejemplo, de "Pendiente" a "En preparación" o "Listo").
