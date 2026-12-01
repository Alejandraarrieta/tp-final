# Trabajo final — Ecosistema de microservicios FinTech

Cuatro aplicaciones Spring Boot implementan el registro de clientes y la consulta de sus productos. Config Server lee la configuración desde Git. Eureka registra clientes y productos, y OpenFeign usa el nombre lógico de productos para resolver la llamada desde clientes.

```mermaid
flowchart LR
    Git[Git remoto] --> Config[Config Server]
    Config --> Eureka[Eureka Server]
    Config --> Clientes[customer-service]
    Config --> Productos[product-service]
    Clientes -->|Registro y descubrimiento| Eureka
    Productos -->|Registro| Eureka
    Clientes -->|OpenFeign| Productos
```

## Requisitos y arranque

Java 21, Maven 3.6.3 o posterior, Git y acceso al remoto. Spring Boot 4.1.2 y Spring Cloud 2025.1.4 están fijados en los POM. Ejecutar todos los comandos Maven desde la raíz de `tp-final`, donde está este README, en cuatro terminales separadas y en el orden indicado. Los comandos Maven son iguales en Bash y PowerShell.

1. Config Server lee la carpeta `config-repo/` en la rama `main` del [repositorio público en GitHub](https://github.com/Alejandraarrieta/tp-final). La variable `CONFIG_GIT_URI` recibe su URL HTTPS, incluso si descargaste el código como ZIP.
2. En la primera terminal, iniciar Config Server en 8888.

   ```bash
   export CONFIG_GIT_URI=https://github.com/Alejandraarrieta/tp-final.git
   mvn -f config-server/pom.xml spring-boot:run
   ```

   En PowerShell:

   ```powershell
   $env:CONFIG_GIT_URI = 'https://github.com/Alejandraarrieta/tp-final.git'
   mvn -f config-server/pom.xml spring-boot:run
   ```

   Consultar `http://localhost:8888/eureka-server/default`, `http://localhost:8888/product-service/default` y `http://localhost:8888/customer-service/default`. En cada respuesta, `propertySources` debe incluir el YAML específico.
3. Iniciar Eureka y esperar a que cargue el panel en `http://localhost:8761`.

   ```bash
   mvn -f eureka-server/pom.xml spring-boot:run
   ```

4. Iniciar productos en 8082 y clientes en 8081, en ese orden.

   ```bash
   mvn -f product-service/pom.xml spring-boot:run
   ```

   ```bash
   mvn -f customer-service/pom.xml spring-boot:run
   ```

   Comprobar en Eureka que `PRODUCT-SERVICE` y `CUSTOMER-SERVICE` figuren como `UP`. Si la primera llamada por Feign devuelve 503 tras el arranque, esperar a que se actualice el registro y volver a consultar.

Los servicios usan el perfil `default`. Cada servicio de negocio tiene su propia base H2 en memoria (`jdbc:h2:mem:customer-service` y `jdbc:h2:mem:product-service`). Cada reinicio borra los datos de la aplicación reiniciada.

## API y demo

Ejemplos en Bash para un arranque con bases vacías. Si ya cargaste datos, reemplazá el ID de ejemplo por el devuelto al crear el cliente.

```bash
# 201 - Crear cliente
curl -sS -i http://localhost:8081/customers -H 'Content-Type: application/json' \
  -d '{"name":"Ana Perez","document":"TEST-001","email":"ana@example.com","balance":1250.50}'

# 200 - Consultar cliente
curl -sS -i http://localhost:8081/customers/1

# 200 - Actualizar cliente
curl -sS -i -X PUT http://localhost:8081/customers/1 -H 'Content-Type: application/json' \
  -d '{"name":"Ana Perez","document":"TEST-001","email":"ana.perez@example.com","balance":1500.00}'

# 201 - Crear producto asociado
curl -sS -i http://localhost:8082/products -H 'Content-Type: application/json' \
  -d '{"customerId":1,"name":"Cuenta en pesos","type":"ACCOUNT"}'

# 200 - Consultar productos directamente
curl -sS -i http://localhost:8082/products/customer/1

# 200 - Consultar los mismos productos mediante clientes, Feign y Eureka
curl -sS -i http://localhost:8081/customers/1/products
```

Ejemplo de respuesta al registrar el cliente o consultar su estado inicial.

```json
{"id":1,"name":"Ana Perez","document":"TEST-001","email":"ana@example.com","balance":1250.50}
```

`PUT` reemplaza los campos editables del cliente. Enviá siempre nombre, documento, correo y saldo. La respuesta incluye los valores actualizados. El alta del producto devuelve un objeto. Las dos consultas de productos devuelven la lista completa.

```json
[{"id":1,"customerId":1,"name":"Cuenta en pesos","type":"ACCOUNT"}]
```

Tipos permitidos: `ACCOUNT`, `CARD`, `LOAN`, `INVESTMENT`. Creá el cliente antes que sus productos y usá el ID devuelto por `POST /customers`. Productos guarda ese ID como referencia externa y valida que sea positivo. La consulta desde clientes comprueba que el cliente exista antes de llamar a productos.

- Antes de asociar productos a un cliente existente, su consulta devuelve `200` con `[]`.
- Consultar `/customers/9999/products` devuelve `404` si ese cliente no existe.
- Una solicitud con correo inválido o un ID no positivo devuelve `400`. Los errores de validación del cuerpo incluyen `violations` con el campo y el motivo.
- La consulta vía clientes devuelve `503` si productos está indisponible y `502` ante una respuesta remota inesperada. Cuando vuelva a estar registrado en Eureka, se puede repetir la consulta. Si se reinició productos, volver a cargar los datos de la demo.

## Diagnóstico

- Si Config Server falla al clonar, verificá que la URL sea accesible con `git ls-remote https://github.com/Alejandraarrieta/tp-final.git refs/heads/main` y revisá el error en su terminal. Si el YAML específico falta en `propertySources`, comprobá que esté publicado en `main` con el nombre de la aplicación.
- Si Feign devuelve `503` tras iniciar los servicios, revisá el registro en `http://localhost:8761` y probá el endpoint directo de productos en `http://localhost:8082/products/customer/1`.
- Para demostrar un cambio de puerto, publicá el nuevo `server.port` en `config-repo/product-service.yml`, confirmá el valor en `http://localhost:8888/product-service/default` y reiniciá `product-service`. El puerto se aplica durante su arranque. Esperá a que Eureka muestre el nuevo registro, cargá un producto en el puerto nuevo y repetí la consulta vía clientes. Al terminar, restaurá el puerto original en Git y reiniciá productos.
