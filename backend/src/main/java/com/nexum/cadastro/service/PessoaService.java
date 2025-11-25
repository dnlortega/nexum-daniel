package com.nexum.cadastro.service;

import com.nexum.cadastro.model.Pessoa;
import com.nexum.cadastro.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    public List<Pessoa> listarTodas() {
        return pessoaRepository.findAll();
    }

    public Optional<Pessoa> buscarPorId(Long id) {
        return pessoaRepository.findById(id);
    }

    public Pessoa salvar(Pessoa pessoa) {
        // Validar duplicidade de CPF/CNPJ
        String cpfCnpjLimpo = pessoa.getCpfCnpj().replaceAll("[^0-9]", "");
        
        if (pessoa.getId() == null) {
            // Novo cadastro - verifica se CPF já existe
            if (pessoaRepository.existsByCpfCnpj(cpfCnpjLimpo)) {
                throw new IllegalArgumentException("CPF/CNPJ já cadastrado no sistema");
            }
        } else {
            // Edição - verifica se CPF já existe em outro registro
            if (pessoaRepository.existsByCpfCnpjAndIdNot(cpfCnpjLimpo, pessoa.getId())) {
                throw new IllegalArgumentException("CPF/CNPJ já cadastrado para outra pessoa");
            }
        }
        
        return pessoaRepository.save(pessoa);
    }

    public void excluir(Long id) {
        pessoaRepository.deleteById(id);
    }
}
