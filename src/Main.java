import controller.CitizenController;
import model.CitizenRepository;
import model.FileCitizenRepository;
import validation.CurpValidator;
import view.ConsoleView;

public class Main {
    public static void main(String[] args) throws Exception {
        // OJO: nombre exacto del archivo que pidió el usuario
        String dataFile = "data/ciudadadanos.txt";
        CitizenRepository repo = new FileCitizenRepository(dataFile);
        CurpValidator validator = new CurpValidator();
        CitizenController controller = new CitizenController(repo, validator);
        ConsoleView view = new ConsoleView(controller);

        // Simulación simple (interactiva por consola):
        // Descomenta si quieres pruebas automáticas:
        /*
        view.tryAuto("FREDDIE ABDIEL","UITZIL","PAT", 2006, 9, 19, 1, "9991234567", "freddie@example.com", "UIPF060919HYNTRRA4");
        view.tryAuto("MARIA FERNANDA","GOMEZ","LOPEZ", 1999, 1, 5,  2, "5512345678", "maria@example.com", "GOLF990105HXXR0001");
        view.tryAuto("OTRA","PERSONA","X", 1990, 7, 20,  2, "5511111111", "x@example.com", "GOLF990105HXXR0001"); // duplicado
        */

        // Modo interactivo:
        view.runInteractive();
    }
}