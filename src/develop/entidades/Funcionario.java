package develop.entidades;

import java.time.LocalDate;

public class Funcionario extends Usuario {

    private String departamento;

    public Funcionario(String nome, LocalDate dataDeNascimento, Integer ID, String cargo, String email, String departamento) {
        super(nome, dataDeNascimento, ID, cargo, email);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}