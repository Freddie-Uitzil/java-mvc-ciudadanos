```mermaid
flowchart LR
  subgraph View
  V[ConsoleView]
  end
  subgraph Controller
  C[CitizenController]
  end
  subgraph Model
  M1[Citizen]
  M2[ValidationResult]
  M3[CitizenRepository]
  M4[FileCitizenRepository]
  M5[CurpValidator]
  end
  subgraph Data
  D[(ciudadadanos.txt)]
  end

  V --> C
  C --> M5
  C --> M3
  M4 --> D
```
