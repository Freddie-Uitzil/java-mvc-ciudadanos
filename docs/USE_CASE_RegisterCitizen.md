# Especificación del Caso de Uso: Registrar Ciudadano

**Actor principal:** Usuario (operador).  
**Objetivo:** Registrar un ciudadano si cumple reglas y su CURP no está repetida.  
**Precondiciones:** Sistema operativo, acceso de escritura a `data/ciudadadanos.txt`.  
**Postcondición (éxito):** Persistencia en archivo; en errores, notificación a usuario.  
**Disparador:** Envío del formulario (o entrada por consola).

## Flujo Regular
1. La View envía datos al Controller.
2. El Controller valida formato/reglas (email, teléfono, distrito, fecha).
3. El Controller consulta al Repository por duplicado de CURP.
4. Si todo es válido y no hay duplicado, guarda el ciudadano.
5. La View muestra confirmación.

## Excepciones
- **E1 – CURP duplicada:** `CitizenRepository.existsByCurp(...)` retorna true ⇒ se devuelve *"CURP ya registrada."*.
- **E2 – Formato inválido:** teléfono ≠ 10 dígitos, email inválido, distrito fuera de rango, fecha inválida.
- **E3 – Error de E/S:** problema de archivo ⇒ *"Error de E/S: ..."*.

## Reglas de negocio
- Teléfono: 10 dígitos.
- Email: patrón simple.
- Distrito: [1..9].
- Fecha: válida, año [1900..2025].
- CURP: duplicado prohibido (verificado contra archivo).
