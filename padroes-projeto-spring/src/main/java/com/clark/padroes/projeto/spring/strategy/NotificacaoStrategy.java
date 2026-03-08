package com.clark.padroes.projeto.spring.strategy;

import com.clark.padroes.projeto.spring.model.Cliente;

public interface NotificacaoStrategy {

    void enviarNotificacao(Cliente cliente, String mensagem);
}