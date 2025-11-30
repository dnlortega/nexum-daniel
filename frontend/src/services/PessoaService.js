import axios from 'axios';

const API_URL = 'http://localhost:8080/api/pessoas';

/**
 * Classe de serviço para comunicação com a API REST de Pessoas.
 * Utiliza Axios para realizar requisições HTTP.
 */
class PessoaService {
    /**
     * Obtém a lista de todas as pessoas.
     * @returns {Promise} Promise com a resposta da API
     */
    getAll() {
        return axios.get(API_URL);
    }

    /**
     * Obtém uma pessoa específica pelo ID.
     * @param {number} id - ID da pessoa
     * @returns {Promise} Promise com a resposta da API
     */
    get(id) {
        return axios.get(`${API_URL}/${id}`);
    }

    /**
     * Cria uma nova pessoa.
     * @param {Object} data - Dados da pessoa
     * @returns {Promise} Promise com a resposta da API
     */
    create(data) {
        return axios.post(API_URL, data);
    }

    /**
     * Atualiza os dados de uma pessoa existente.
     * @param {number} id - ID da pessoa
     * @param {Object} data - Novos dados da pessoa
     * @returns {Promise} Promise com a resposta da API
     */
    update(id, data) {
        return axios.put(`${API_URL}/${id}`, data);
    }

    /**
     * Remove uma pessoa do sistema.
     * @param {number} id - ID da pessoa
     * @returns {Promise} Promise com a resposta da API
     */
    delete(id) {
        return axios.delete(`${API_URL}/${id}`);
    }
}

export default new PessoaService();
