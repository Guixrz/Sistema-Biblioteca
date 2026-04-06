package develop.entidades;

import java.time.LocalDate;

public class Bibliotecario extends Usuario {

    public Bibliotecario(String nome, LocalDate dataDeNascimento, Integer ID, String cargo, String email) {
        super(nome, dataDeNascimento, ID, cargo, email);
    }
}