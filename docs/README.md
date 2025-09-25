# Citizen Registration (Java, MVC)

## Estructura
```
/src
  /model
  /controller
  /view
  /validation
/data
  ciudadadanos.txt
/docs
  README.md
  USE_CASE_RegisterCitizen.md
  /uml
    01-packages.md
    02-classes.md
    03-sequence-register.md
    04-activity-validation.md
Main.java
```

- **Model**: entidades y acceso a datos (`Citizen`, `ValidationResult`, `CitizenRepository`, `FileCitizenRepository`).
- **Validation**: reglas de negocio (`CurpValidator`).
- **Controller**: orquesta el caso de uso (`CitizenController`).
- **View**: UI de consola (`ConsoleView`).
- **BD**: archivo de texto `data/ciudadadanos.txt` (pipe `|`).

## Compilar y ejecutar
```bash
javac -d out $(find src -name "*.java") Main.java
java -cp out Main
```
> En Windows PowerShell: `javac -d out (Get-ChildItem -Recurse src\*.java).FullName Main.java` y luego `java -cp out Main`.

## Formato de archivo
```
CURP|NAMES|LAST_NAME|SECOND_LAST_NAME|BIRTHDATE|PHONE|EMAIL
UIPF060919HYNTRRA4|FREDDIE ABDIEL|UITZIL|PAT|2006-09-19|9991234567|freddie@example.com
```

## Validaciones
- Teléfono: 10 dígitos.
- Email: patrón simple `usuario@dominio.tld`.
- Distrito: entero `[1..9]`.
- Fecha: válida, año en `[1900..2025]`.
- CURP: **se verifica duplicado en archivo** antes de guardar.
