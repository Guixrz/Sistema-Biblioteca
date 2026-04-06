import java.time.LocalDate;

public class Usuario{
    private String nome;
    private String email;
    private LocalDate dataDeNascimento;
    private Integer codigo;
    private String email;

<<<<<<< Updated upstream:src/Usuario.java
    public Usuario(String nome, LocalDate dataDeNascimento, Integer codigo, String email) {
        this.nome = nome;
        this.dataDeNascimento = dataDeNascimento;
        this.codigo = codigo;
        this.email = email;
=======
   public Usuario(String nome, LocalDate dataDeNascimento, Integer ID, String cargo, String email) {
    this.nome = nome;
    this.dataDeNascimento = dataDeNascimento;
    this.ID = ID;
    this.cargo = cargo;
    this.email = email;
>>>>>>> Stashed changes:src/develop/entidades/Usuario.java
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public LocalDate getDataDeNascimento() {
        return dataDeNascimento;
    }

    public void setDataDeNascimento(LocalDate dataDeNascimento) {
        this.dataDeNascimento = dataDeNascimento;
    }
<<<<<<< Updated upstream:src/Usuario.java
=======

    public String getCargo() {
        return cargo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getID() {
        return ID;
    }

    public void setID(Integer iD) {
        ID = iD;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
>>>>>>> Stashed changes:src/develop/entidades/Usuario.java
}


