package com.nexum.cadastro.controller;

import com.nexum.cadastro.model.Pessoa;
import com.nexum.cadastro.service.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST responsável por expor os endpoints da API de Pessoas.
 * Gerencia as requisições HTTP e delega a lógica de negócios para o Service.
 */
@RestController
@RequestMapping("/api/pessoas")
@CrossOrigin(origins = "*") // Permite requisições de qualquer origem (CORS) para facilitar o
                            // desenvolvimento
public class PessoaController {

    @Autowired
    private PessoaService pessoaService;

    /**
     * Endpoint para listar todas as pessoas cadastradas.
     * Método HTTP: GET
     * 
     * @return Lista de objetos Pessoa
     */
    @GetMapping
    public List<Pessoa> listar() {
        return pessoaService.listarTodas();
    }

    /**
     * Endpoint para buscar uma pessoa específica pelo seu ID.
     * Método HTTP: GET
     * 
     * @param id Identificador único da pessoa
     * @return ResponseEntity com a Pessoa se encontrada (200 OK), ou Not Found
     *         (404)
     */
    @GetMapping("/{id}")
    public ResponseEntity<Pessoa> buscar(@PathVariable Long id) {
        return pessoaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para cadastrar uma nova pessoa.
     * Método HTTP: POST
     * 
     * @param pessoa Objeto Pessoa recebido no corpo da requisição (JSON)
     * @return A pessoa criada com seu ID gerado
     */
    @PostMapping
    public Pessoa criar(@RequestBody Pessoa pessoa) {
        return pessoaService.salvar(pessoa);
    }

    /**
     * Endpoint para atualizar os dados de uma pessoa existente.
     * Método HTTP: PUT
     * 
     * @param id     Identificador da pessoa a ser atualizada
     * @param pessoa Novos dados da pessoa
     * @return ResponseEntity com a pessoa atualizada ou Not Found
     */
    @PutMapping("/{id}")
    public ResponseEntity<Pessoa> atualizar(@PathVariable Long id, @RequestBody Pessoa pessoa) {
        return pessoaService.buscarPorId(id)
                .map(existente -> {
                    // Atualiza os campos do objeto existente
                    existente.setNome(pessoa.getNome());
                    existente.setCpfCnpj(pessoa.getCpfCnpj());
                    existente.setTelefone(pessoa.getTelefone());
                    existente.setEmail(pessoa.getEmail());
                    return ResponseEntity.ok(pessoaService.salvar(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para excluir uma pessoa do sistema.
     * Método HTTP: DELETE
     * 
     * @param id Identificador da pessoa a ser excluída
     * @return ResponseEntity No Content (204) se sucesso, ou Not Found (404)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (pessoaService.buscarPorId(id).isPresent()) {
            pessoaService.excluir(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
