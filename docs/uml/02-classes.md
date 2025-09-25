```mermaid
classDiagram
  class Citizen{
    -String names
    -String lastName
    -String secondLastName
    -LocalDate birthDate
    -int district
    -String phone
    -String email
    -String curp
    +toLine() String
  }
  class ValidationResult{
    +boolean ok
    +List~String~ messages
    +ok() ValidationResult
    +fail(String...) ValidationResult
  }
  class CitizenRepository{
    <<interface>>
    +existsByCurp(String) boolean
    +save(Citizen) void
    +findAll() List~Citizen~
  }
  class FileCitizenRepository
  class CitizenController{
    +register(...) ValidationResult
  }
  class CurpValidator{
    +validate(...) List~String~
  }
  class ConsoleView{
    +runInteractive() void
    +tryAuto(...) void
  }

  CitizenController --> CitizenRepository
  CitizenController --> CurpValidator
  ConsoleView --> CitizenController
  FileCitizenRepository ..|> CitizenRepository
```
