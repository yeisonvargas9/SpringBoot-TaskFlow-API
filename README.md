cat > README.md << 'EOF'
# TaskFlow API

API REST de tareas y categorías con Spring Boot, JWT y MariaDB/MySQL, desplegada en Render.

## URL del despliegue

- API:  https://taskflow-api-prod-8t52.onrender.com
- Swagger:  https://taskflow-api-prod-8t52.onrender.com/swagger-ui/index.html

Nota: la capa gratuita de Render se duerme tras 15 minutos sin uso. La primera petición puede tardar entre 30 y 60 segundos.

## Usuarios de prueba

| Usuario | Contraseña | Rol |
|---------|------------|-----|
| admin | admin123 | ADMIN |
| dev | dev123 | DEV |
| user | user123 | USER (sin acceso a los recursos protegidos) |

## Cómo probar

1. `POST /api/v1/auth/login` con el cuerpo:
   ```json
   { "username": "admin", "password": "admin123" }
   ```
2. Copiar el token de la respuesta.
3. Enviar el encabezado `Authorization: Bearer <token>` en las rutas `/api/v1/tasks` y `/api/v1/categories`.
EOF
