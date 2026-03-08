package com.clark.padroes.projeto.spring.service.impl;

import com.clark.padroes.projeto.spring.exception.CepInvalidoException;
import com.clark.padroes.projeto.spring.exception.ClienteNaoEncontradoException;
import com.clark.padroes.projeto.spring.model.Cliente;
import com.clark.padroes.projeto.spring.model.ClienteRepository;
import com.clark.padroes.projeto.spring.model.Endereco;
import com.clark.padroes.projeto.spring.model.EnderecoRepository;
import com.clark.padroes.projeto.spring.service.ClienteService;
import com.clark.padroes.projeto.spring.service.ViaCepService;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private ViaCepService viaCepService;

    @Override
    public Iterable<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNaoEncontradoException(id));
    }

    @Override
    public void inserir(Cliente cliente) {
        salvarClienteComCep(cliente);
    }

    @Override
    public void atualizar(Long id, Cliente cliente) {
        Optional<Cliente> clienteBd = clienteRepository.findById(id);
        if (clienteBd.isPresent()) {
            salvarClienteComCep(cliente);
        } else  {
            throw new ClienteNaoEncontradoException(id);
        }
    }

    @Override
    public void deletar(Long id) {

        buscarPorId(id);

        clienteRepository.deleteById(id);
    }

    private void salvarClienteComCep(Cliente cliente) {

        String cep = cliente.getEndereco().getCep();

        Endereco endereco = enderecoRepository.findById(cep)
                .orElseGet(() -> {

                    try {
                        Endereco novoEndereco = viaCepService.consultarCep(cep);

                        if (novoEndereco == null || novoEndereco.getCep() == null) {
                            throw new CepInvalidoException(cep);
                        }

                        enderecoRepository.save(novoEndereco);
                        return novoEndereco;

                    } catch (FeignException e) {
                        throw new CepInvalidoException(cep);
                    }
                });

        cliente.setEndereco(endereco);

        clienteRepository.save(cliente);
    }
}