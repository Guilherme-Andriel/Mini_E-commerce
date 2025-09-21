package models;

public class Cliente {
    private String id;
    private String nome;
    private String email;

    public Cliente(String id, String nome, String email) {
        setId(id);
        setNome(nome);
        setEmail(email);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID inválido");
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome inválido");
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("Email inválido");
        this.email = email;
    }

    @Override
    public String toString() {
        return id + " - " + nome + " <" + email + ">";
    }
}
