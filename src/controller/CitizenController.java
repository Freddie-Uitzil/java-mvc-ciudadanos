package controller;

import model.*;
import validation.CurpValidator;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class CitizenController {
    private final CitizenRepository repo;
    private final CurpValidator validator;

    public CitizenController(CitizenRepository repo, CurpValidator validator) {
        this.repo = repo;
        this.validator = validator;
    }

    /** Caso de uso: Registrar ciudadano. */
    public ValidationResult register(String names, String lastName, String secondLastName,
                                     LocalDate birthDate, int district, String phone, String email, String curp) {
        // 1) Validación de formato/reglas
        List<String> errors = validator.validate(curp, email, phone, district, birthDate);
        if (!errors.isEmpty()) return ValidationResult.from(errors);
        // 2) Excepción pedida: CURP duplicada en "BD"
        try {
            if (repo.existsByCurp(curp)) return ValidationResult.fail("CURP ya registrada.");
            // 3) Guardar
            Citizen c = new Citizen(names, lastName, secondLastName, birthDate, district, phone, email, curp);
            repo.save(c);
            return ValidationResult.ok();
        } catch (IOException e) {
            return ValidationResult.fail("Error de E/S: " + e.getMessage());
        }
    }
}