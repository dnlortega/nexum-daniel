package com.nexum.cadastro.model;

import com.nexum.cadastro.validator.ValidCpfCnpj;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "pessoas", uniqueConstraints = {
    @UniqueConstraint(columnNames = "cpfCnpj", name = "uk_cpf_cnpj")
})
public class Pessoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Column(nullable = false)
    private String nome;

    @NotBlank(message = "CPF/CNPJ é obrigatório")
    @ValidCpfCnpj(message = "CPF/CNPJ inválido")
    @Column(nullable = false, unique = true)
    private String cpfCnpj;

    @Pattern(regexp = "^\\(?\\d{2}\\)?\\s?\\d{4,5}-?\\d{4}$", message = "Telefone inválido. Use formato: (XX) XXXXX-XXXX")
    private String telefone;

    @Email(message = "Email inválido")
    @NotBlank(message = "Email é obrigatório")
    @Column(nullable = false)
    private String email;
    
    @PrePersist
    @PreUpdate
    private void prepareData() {
        if (this.nome != null) {
            this.nome = this.nome.toUpperCase().trim();
        }
        if (this.cpfCnpj != null) {
            this.cpfCnpj = this.cpfCnpj.replaceAll("[^0-9]", "");
        }
        if (this.email != null) {
            this.email = this.email.toLowerCase().trim();
        }
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public void setCpfCnpj(String cpfCnpj) {
        this.cpfCnpj = cpfCnpj;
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
