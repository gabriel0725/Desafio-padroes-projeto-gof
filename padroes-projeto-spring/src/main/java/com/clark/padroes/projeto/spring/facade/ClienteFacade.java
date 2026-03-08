package com.clark.padroes.projeto.spring.facade;

import com.clark.padroes.projeto.spring.factory.NotificacaoStrategyFactory;
import com.clark.padroes.projeto.spring.model.Cliente;
import com.clark.padroes.projeto.spring.service.ClienteService;
import com.clark.padroes.projeto.spring.strategy.NotificacaoStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteFacade {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private NotificacaoStrategyFactory notificacaoFactory;

    public Iterable<Cliente> buscarTodos() {
        return clienteService.buscarTodos();
    }

    public Cliente buscarPorId(Long id) {
        return clienteService.buscarPorId(id);
    }

    public Cliente cadastrarCliente(Cliente cliente, String tipoNotificacao) {

        clienteService.inserir(cliente);

        NotificacaoStrategy strategy =
                notificacaoFactory.getStrategy(tipoNotificacao);

        strategy.enviarNotificacao(cliente, "Cliente cadastrado com sucesso!");

        return cliente;
    }

    public Cliente atualizar(Long id, Cliente cliente) {
        clienteService.atualizar(id, cliente);
        return cliente;
    }

    public void deletar(Long id) {
        clienteService.deletar(id);
    }
}