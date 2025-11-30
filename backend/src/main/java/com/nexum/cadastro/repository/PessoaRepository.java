package com.nexum.cadastro.repository;

import com.nexum.cadastro.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositório JPA para a entidade Pessoa.
 * Interface que herda de JpaRepository, fornecendo métodos CRUD prontos
 * e permitindo a definição de consultas customizadas (Query Methods).
 */
@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
    // Busca uma pessoa pelo CPF/CNPJ exato
    Optional<Pessoa> findByCpfCnpj(String cpfCnpj);

    // Verifica se existe algum registro com o CPF/CNPJ informado
    boolean existsByCpfCnpj(String cpfCnpj);

    // Verifica se existe algum registro com o CPF/CNPJ informado, exceto o ID
    // especificado (útil para atualizações)
    boolean existsByCpfCnpjAndIdNot(String cpfCnpj, Long id);
}
