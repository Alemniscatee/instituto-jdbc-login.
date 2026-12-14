package Modelos;

public class Usuario {
    private int id;
    private String usuario;
    private String perfil;
    private int estudianteId;

    public Usuario(int id, String usuario, String perfil, int estudianteId) {
        this.id = id;
        this.usuario = usuario;
        this.perfil = perfil;
        this.estudianteId = estudianteId;
    }

    public int getId() {
        return id;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getPerfil() {
        return perfil;
    }

    public int getEstudianteId() {
        return estudianteId;
    }
}
