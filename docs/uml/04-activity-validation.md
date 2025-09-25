```mermaid
flowchart TD
  A[Recibir datos de View] --> B[Validar formato/reglas]
  B -->|Errores| E[Devolver errores a View]
  B -->|OK| C[Consultar duplicado CURP]
  C -->|Duplicado| E2[Error: CURP ya registrada]
  C -->|No duplicado| D[Guardar en archivo]
  D --> F[OK a View]
```
