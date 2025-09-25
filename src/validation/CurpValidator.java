package validation;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.time.LocalDate;

public class CurpValidator {
    private static final Pattern PHONE = Pattern.compile("^\\d{10}$");
    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    /** Valida formato básico y reglas de negocio (no consulta duplicados). */
    public List<String> validate(String curp, String email, String phone, int district, LocalDate birthDate){
        List<String> errors = new ArrayList<>();
        if (curp == null || curp.trim().isEmpty()) errors.add("CURP vacía.");
        if (email == null || !EMAIL.matcher(email).matches()) errors.add("Email inválido.");
        if (phone == null || !PHONE.matcher(phone).matches()) errors.add("Teléfono debe tener 10 dígitos.");
        if (district < 1 || district > 9) errors.add("Distrito debe estar en [1..9].");
        if (birthDate == null) errors.add("Fecha de nacimiento inválida.");
        if (birthDate != null && (birthDate.getYear() < 1900 || birthDate.getYear() > 2025))
            errors.add("Año de nacimiento fuera de rango [1900..2025].");
        return errors;
    }
}