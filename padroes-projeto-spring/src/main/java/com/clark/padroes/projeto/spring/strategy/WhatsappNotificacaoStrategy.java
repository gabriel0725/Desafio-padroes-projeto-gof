package com.clark.padroes.projeto.spring.strategy;

import com.clark.padroes.projeto.spring.model.Cliente;
import org.springframework.stereotype.Component;

@Component
public class WhatsappNotificacaoStrategy implements NotificacaoStrategy {

    @Override
    public void enviarNotificacao(Cliente cliente, String mensagem) {
        System.out.println("WhatsApp enviado para " + cliente.getNome() + "confirmando o cadastro");
    }
}