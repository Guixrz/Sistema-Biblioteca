import java.util.ArrayList;

public class Biblioteca{
    private ArrayList<Livro> livros;
    private ArrayList<Usuario> usuarios;

    public Biblioteca(){
        this.livros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        this.livros.add(livro);
    }
    public void adicionarUsuario(Usuario usuario) {
        this.usuarios.add(usuario);
    }

    public Livro buscarLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    public Livro emprestarLivro(String titulo) {
        Livro livro = this.buscarLivro(titulo);

        if (livro == null) {
            System.out.println("Livro não encontrado.");
            return null;
        }

        if (livro.getDisponivel()) {
            livro.setDisponivel(false);
            System.out.println("Livro emprestado com sucesso!");
            return livro;
        } else {
            System.out.println("O livro " + titulo + " já está em uso.");
            return null;
        }
    }
