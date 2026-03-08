package com.clark.padroes.projeto.spring.factory;

import com.clark.padroes.projeto.spring.exception.TipoNotificacaoInvalidaException;
import com.clark.padroes.projeto.spring.strategy.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NotificacaoStrategyFactory {

    @Autowired
    private EmailNotificacaoStrategy email;

    @Autowired
    private SmsNotificacaoStrategy sms;

    @Autowired
    private WhatsappNotificacaoStrategy whatsapp;

    public NotificacaoStrategy getStrategy(String tipo) {

        switch (tipo.toLowerCase()) {
            case "email":
                return email;

            case "sms":
                return sms;

            case "whatsapp":
                return whatsapp;

            default:
                throw new TipoNotificacaoInvalidaException(tipo);
        }
    }
}