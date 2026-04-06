package develop.entidades;

import java.time.LocalDate;

public class Estudante extends Usuario {

    private String instituicao;

    public Estudante(String nome, LocalDate dataDeNascimento, Integer ID, String cargo, String email, String instituicao) {
    super(nome, dataDeNascimento, ID, cargo, email);
    this.instituicao = instituicao;
}

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }
}