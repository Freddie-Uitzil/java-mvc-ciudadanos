```mermaid
sequenceDiagram
  actor U as User
  participant V as View(ConsoleView)
  participant C as Controller(CitizenController)
  participant VAL as CurpValidator
  participant R as CitizenRepository
  participant D as File(ciudadadanos.txt)

  U->>V: Completa formulario
  V->>C: register(datos)
  C->>VAL: validate(...)
  VAL-->>C: errores/ok
  alt errores
    C-->>V: ValidationResult con mensajes
  else ok
    C->>R: existsByCurp(curp)?
    alt duplicada
      R-->>C: true
      C-->>V: "CURP ya registrada"
    else no duplicada
      R->>D: save
      R-->>C: ok
      C-->>V: OK
    end
  end
```
