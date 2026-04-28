package br.com.fiap.checkpoint.aluno;

import jakarta.persistence.*;

@Entity
@Table(name = "alunos")
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String rm;

    public Aluno() {}
    public Aluno(String nome, String email, String rm) {
        this.nome = nome; this.email = email; this.rm = rm;
    }
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getRm() { return rm; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEmail(String email) { this.email = email; }
    public void setRm(String rm) { this.rm = rm; }
}
