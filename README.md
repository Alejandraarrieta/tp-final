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

Java 21, Maven 3.6.3 o posterior, Git y acceso al remoto. Spring Boot 4.1.2 y Spring Cloud 2025.1.4 están fijados en los POM. Cada aplicación se compila y levanta desde la raíz con su propio POM. Ejecutar los cuatro comandos en terminales separadas, en el orden indicado.

1. Publicar o usar el remoto que contiene este repositorio con la carpeta `config-repo/` en la rama `main`. El enlace de configuración es el mismo que el del código. Desde un clon se obtiene con `git remote get-url origin`. Usar un remoto accesible para Config Server y para el evaluador. 
2. En la primera terminal, iniciar Config Server en 8888.

   ```bash
   export CONFIG_GIT_URI="$(git remote get-url origin)"
   mvn -f config-server/pom.xml spring-boot:run
   ```

   En PowerShell, usar `$env:CONFIG_GIT_URI = (git remote get-url origin)`. Consultar `http://localhost:8888/eureka-server/default`, `http://localhost:8888/product-service/default` y `http://localhost:8888/customer-service/default`. En cada respuesta, `propertySources` debe incluir el YAML específico.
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

Los datos están en dos bases H2 independientes en memoria. Cada reinicio borra los datos de la aplicación reiniciada. La configuración remota contiene valores de desarrollo y se carga al iniciar cada consumidor.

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

La actualización devuelve el cliente con el nuevo correo y saldo. El alta del producto devuelve el objeto dentro de la siguiente lista. Las dos consultas de productos devuelven la lista completa.

```json
[{"id":1,"customerId":1,"name":"Cuenta en pesos","type":"ACCOUNT"}]
```

Tipos permitidos: `ACCOUNT`, `CARD`, `LOAN`, `INVESTMENT`.

- Antes de asociar productos a un cliente existente, su consulta devuelve `200` con `[]`.
- Consultar `/customers/9999/products` devuelve `404` si ese cliente no existe.
- Una solicitud con correo inválido o un ID no positivo devuelve `400`.
- Detener productos y repetir la consulta vía clientes devuelve `503`. Al recuperar el servicio, volver a cargar los productos de la demo.
- Para evidenciar la configuración externa, publicar un cambio de puerto en `config-repo/product-service.yml`, verificarlo en Config Server y reiniciar productos. Tras actualizarse Eureka, volver a cargar un producto en el nuevo puerto y repetir la consulta vía clientes. Restaurar el puerto de la entrega.

## Revisión y entrega

Después de subir los proyectos, solicitar al asistente de IA de la plataforma Git una revisión del código. Aplicar las observaciones pertinentes y repetir la demo antes de entregar el enlace. Conservar el enlace a la revisión si la plataforma lo proporciona.

