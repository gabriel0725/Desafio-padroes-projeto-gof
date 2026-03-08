package com.clark.padroes.projeto.spring.controller;

import com.clark.padroes.projeto.spring.facade.ClienteFacade;
import com.clark.padroes.projeto.spring.model.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("clientes")
public class ClienteRestController {

    @Autowired
    private ClienteFacade clienteFacade;

    @GetMapping
    public ResponseEntity<Iterable<Cliente>> buscarTodos() {
        return ResponseEntity.ok(clienteFacade.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(clienteFacade.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Cliente> inserir(
            @RequestBody Cliente cliente,
            @RequestParam String tipoNotificacao) {

        Cliente novoCliente =
                clienteFacade.cadastrarCliente(cliente, tipoNotificacao);

        return ResponseEntity.status(201).body(novoCliente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizar(
            @PathVariable Long id,
            @RequestBody Cliente cliente) {

        return ResponseEntity.ok(clienteFacade.atualizar(id, cliente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {

        clienteFacade.deletar(id);

        return ResponseEntity.noContent().build();
    }
}