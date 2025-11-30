package com.nexum.cadastro.service;

import com.nexum.cadastro.model.Pessoa;
import com.nexum.cadastro.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Camada de Serviço (Business Logic Layer).
 * Contém as regras de negócio da aplicação, validações e chamadas ao
 * repositório.
 */
@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    /**
     * Retorna todas as pessoas cadastradas no banco de dados.
     * 
     * @return Lista de pessoas
     */
    public List<Pessoa> listarTodas() {
        return pessoaRepository.findAll();
    }

    /**
     * Busca uma pessoa pelo seu ID.
     * 
     * @param id ID da pessoa
     * @return Optional contendo a pessoa se encontrada
     */
    public Optional<Pessoa> buscarPorId(Long id) {
        return pessoaRepository.findById(id);
    }

    /**
     * Salva ou atualiza uma pessoa no banco de dados.
     * 
     * @param pessoa Objeto pessoa a ser salvo
     * @return Pessoa salva
     */
    public Pessoa salvar(Pessoa pessoa) {
        return pessoaRepository.save(pessoa);
    }

    /**
     * Remove uma pessoa do banco de dados.
     * 
     * @param id ID da pessoa a ser removida
     */
    public void excluir(Long id) {
        pessoaRepository.deleteById(id);
    }
}
