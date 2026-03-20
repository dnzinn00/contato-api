package com.denissantos.contato_api;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contatos")
public class ContatoController {

    @GetMapping
    public String listar() {
        return "Sucesso: Contatos listados (GET)!";
    }

    @PostMapping
    public String criar() {
        return "Sucesso: Contato criado (POST)!";
    }

    @PutMapping
    public String atualizar() {
        return "Sucesso: Contato atualizado (PUT)!";
    }

    @DeleteMapping
    public String deletar() {
        return "Sucesso: Contato deletado (DELETE)!";
    }
}