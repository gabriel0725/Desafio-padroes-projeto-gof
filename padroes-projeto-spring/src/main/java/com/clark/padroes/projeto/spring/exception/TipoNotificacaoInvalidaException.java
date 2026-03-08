/**
 * @author Gabri
 */

package com.clark.padroes.projeto.spring.exception;

public class TipoNotificacaoInvalidaException extends RuntimeException {

    public TipoNotificacaoInvalidaException(String tipo) {
        super("Tipo de notificação inválido: " + tipo);
    }
}
