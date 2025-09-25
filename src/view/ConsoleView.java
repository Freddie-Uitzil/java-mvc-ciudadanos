package view;

import controller.CitizenController;
import model.ValidationResult;

import java.time.LocalDate;
import java.util.Scanner;

/** View de consola (puedes cambiarla por un formulario Swing/JavaFX). */
public class ConsoleView {
    private final CitizenController controller;

    public ConsoleView(CitizenController controller) {
        this.controller = controller;
    
/** Método auxiliar para pruebas rápidas sin interactuar. */
public void tryAuto(String names, String lastName, String secondLastName,
                    int year, int month, int day,
                    int district, String phone, String email, String curp){
    ValidationResult vr = controller.register(
        names, lastName, secondLastName,
        java.time.LocalDate.of(year, month, day),
        district, phone, email, curp
    );
    System.out.println(vr.ok ? "[OK] Registro exitoso para " + curp
                             : "[ERROR] " + String.join(" | ", vr.messages));
}

}


    public void runInteractive(){
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Registro de Ciudadanos (MVC) ===");
        System.out.print("Nombres: "); String names = sc.nextLine();
        System.out.print("Apellido paterno: "); String lastName = sc.nextLine();
        System.out.print("Apellido materno (opcional): "); String secondLastName = sc.nextLine();
        System.out.print("Fecha (YYYY-MM-DD): "); String date = sc.nextLine();
        System.out.print("Distrito [1..9]: "); int district = Integer.parseInt(sc.nextLine());
        System.out.print("Teléfono (10 dígitos): "); String phone = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("CURP: "); String curp = sc.nextLine();

        ValidationResult vr = controller.register(
            names, lastName, secondLastName,
            LocalDate.parse(date), district, phone, email, curp
        );
        System.out.println(vr.ok ? "[OK] Registro exitoso." : "[ERROR] " + String.join(" | ", vr.messages));
    }
}