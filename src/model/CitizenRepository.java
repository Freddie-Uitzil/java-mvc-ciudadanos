package model;

import java.io.IOException;
import java.util.List;

public interface CitizenRepository {
    boolean existsByCurp(String curp) throws IOException;
    void save(Citizen citizen) throws IOException;
    List<Citizen> findAll() throws IOException;
}