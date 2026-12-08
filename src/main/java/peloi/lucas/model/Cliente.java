package peloi.lucas.model;

import java.math.BigDecimal;

public class Cliente {
    private final long id;
    private  String nome;
    private String cpf;
    private String telefone;
    private String email;

    public Cliente(long id, String nome, String cpf, String telefone) {
        this.id = id;
        this.setNome(nome);
        this.setCpf(cpf);
        this.telefone = telefone;
    }

    public Cliente(long id, String nome, String cpf, String telefone, String email) {
        this.id = id;
        this.setNome(nome);
        this.setCpf(cpf);
        this.telefone = telefone;
        this.email = email;
    }

    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        int tamanho = nome.length();

        if (tamanho < 3 || tamanho > 100) {
            throw new IllegalArgumentException("O nome deve ter entre 3 e 100 caracteres");
        }
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        int tamanho = cpf.length();
        if (tamanho != 11) {
            throw new IllegalArgumentException("O cpf deve ter 11 caracteres");
        }
        if (!cpf.matches("\\d+")){
            throw new IllegalArgumentException("O cpf deve ter apenas números");
        }
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
