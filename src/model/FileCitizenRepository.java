package model;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class FileCitizenRepository implements CitizenRepository {
    private final Path path;

    public FileCitizenRepository(String filePath) throws IOException {
        this.path = Paths.get(filePath);
        if (!Files.exists(this.path)) {
            Files.createDirectories(this.path.getParent());
            Files.createFile(this.path);
            Files.writeString(this.path, "CURP|NAMES|LAST_NAME|SECOND_LAST_NAME|BIRTHDATE|PHONE|EMAIL\n");
        }
    }

    @Override
    public boolean existsByCurp(String curp) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;
            while((line = br.readLine()) != null){
                if (line.startsWith("CURP|")) continue; // header
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 1 && parts[0].equalsIgnoreCase(curp)) return true;
            }
        }
        return false;
    }

    @Override
    public void save(Citizen c) throws IOException {
        Files.writeString(path, c.toLine() + System.lineSeparator(), StandardOpenOption.APPEND);
    }

    @Override
    public List<Citizen> findAll() throws IOException {
        List<Citizen> list = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line; boolean header = true;
            while((line = br.readLine()) != null){
                if (header) { header = false; continue; }
                if (line.isBlank()) continue;
                String[] p = line.split("\\|", -1);
                if (p.length < 7) continue;
                // Parse minimal (no se usa en la demo, pero queda listo)
                try {
                    list.add(new Citizen(
                        p[1], p[2], p[3].isBlank()? null : p[3],
                        LocalDate.parse(p[4]),
                        1, // distrito desconocido en archivo simple
                        p[5], p[6], p[0]
                    ));
                } catch (DateTimeParseException ex) { /* ignorar línea inválida */ }
            }
        }
        return list;
    }
}