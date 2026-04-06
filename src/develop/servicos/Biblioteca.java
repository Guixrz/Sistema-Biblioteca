package develop.servicos;

import java.util.ArrayList;

import develop.entidades.Usuario;

public class Biblioteca {
    private ArrayList<Usuario> usuariosCadastrados;

    //contrutor
    public Biblioteca(){
        this.usuariosCadastrados = new ArrayList<Usuario>();
    }

    public void adicionarUsuario(Usuario usuario){
        usuariosCadastrados.add(usuario);
    }

     public Usuario buscarUsuario(String email){
        for (Usuario i : usuariosCadastrados) {
            if (i.getEmail().equals(email)) {
                return i;
            }
        }
        return null;

    }
}

