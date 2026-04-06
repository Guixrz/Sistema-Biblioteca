package develop.entidades;

import java.time.LocalDate;

public class Professor extends Usuario {

    private String instituicao;
    private String departamento;

    public Professor(String nome, LocalDate dataDeNascimento, Integer ID, String cargo, String email, String instituicao, String departamento) {
    super(nome, dataDeNascimento, ID, cargo, email);
    this.instituicao = instituicao;
    this.departamento = departamento;
    }               

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}