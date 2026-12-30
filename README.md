# Pokédex - Backend

API REST para registrar, consultar y administrar Pokémon.

## Tecnologías
- Java 17
- Spring Boot 3.5.16
- PostgreSQL 18
- Flyway

## Requisitos
- Java 17
- PostgreSQL 18 en el puerto 5432, con el usuario `postgres`

No es necesario instalar Maven: el proyecto incluye `mvnw`.

## Cómo ejecutar

1. Clonar el repositorio:

```bash
git clone https://github.com/IrvinMontero31/pokedex_back_irvin_montero.git
cd pokedex_back_irvin_montero
```

2. Crear la base de datos vacía:

```bash
createdb -U postgres pokedex_irvin_montero
```

También se puede crear desde pgAdmin con ese mismo nombre. No hay que crear tablas.

3. Definir la contraseña de PostgreSQL y arrancar.

En PowerShell:

```powershell
$env:DB_PASSWORD="tu_contraseña"
.\mvnw.cmd spring-boot:run
```

En Git Bash:

```bash
export DB_PASSWORD='tu_contraseña'
./mvnw spring-boot:run
```

La API queda en http://localhost:8080

Al arrancar, Flyway crea las tablas y carga 3 entrenadores y 15 Pokémon. Los scripts están en `src/main/resources/db/migration`.

## Endpoints

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/pokemon` | Lista los Pokémon |
| POST | `/api/pokemon` | Registra un Pokémon |
| PATCH | `/api/pokemon/{id}/nivel` | Edita el nivel |
| DELETE | `/api/pokemon/{id}` | Elimina un Pokémon |
| GET | `/api/entrenadores` | Lista los entrenadores |

Ejemplo para registrar:

```json
{
  "nombre": "Lapras",
  "tipo": "Agua",
  "tipoSecundario": "Hielo",
  "nivel": 40,
  "entrenadorId": 1
}
```

## Validaciones
- Nombre, tipo, nivel y entrenador son obligatorios.
- El nivel debe estar entre 1 y 100.
- Los dos tipos no pueden ser iguales.

Los errores responden con un mensaje claro y código 400 o 404.

## Postman
La colección está en `postman/Pokedex.postman_collection.json`.
