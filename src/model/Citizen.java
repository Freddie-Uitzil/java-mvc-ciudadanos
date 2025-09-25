package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Citizen {
    private final String names;
    private final String lastName;
    private final String secondLastName;
    private final LocalDate birthDate;
    private final int district; // [1..9]
    private final String phone; // 10 digits
    private final String email; // simple pattern
    private final String curp;  // uniqueness checked by repository

    public Citizen(String names, String lastName, String secondLastName,
                   LocalDate birthDate, int district, String phone, String email, String curp) {
        this.names = names;
        this.lastName = lastName;
        this.secondLastName = secondLastName;
        this.birthDate = birthDate;
        this.district = district;
        this.phone = phone;
        this.email = email;
        this.curp = curp;
    }

    public String getNames() { return names; }
    public String getLastName() { return lastName; }
    public String getSecondLastName() { return secondLastName; }
    public LocalDate getBirthDate() { return birthDate; }
    public int getDistrict() { return district; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getCurp() { return curp; }

    public String toLine() {
        return String.join("|",
            curp,
            names.replace("|"," "),
            lastName.replace("|"," "),
            (secondLastName==null? "" : secondLastName.replace("|"," ")),
            birthDate.format(DateTimeFormatter.ISO_DATE),
            phone,
            email
        );
    }
}