package com.pedro.controle_financeiro.controller;

import com.pedro.controle_financeiro.entity.Transacao;
import com.pedro.controle_financeiro.service.TransacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/transacoes")
public class TransacaoController {

    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @GetMapping
    public List<Transacao> listarTransacoes() {
        return transacaoService.listarTransacoes();
    }

    @PostMapping
    public Transacao salvarTransacao(@RequestBody Transacao transacao) {
        return transacaoService.salvarTransacao(transacao);
    }

    @PutMapping("/{id}")
    public Transacao atualizarTransacao(
            @PathVariable Long id,
            @RequestBody Transacao transacao) {

        return transacaoService.atualizarTransacao(id, transacao);

    }

    @DeleteMapping("/{id}")
    public void excluirTransacao(@PathVariable Long id) {
        transacaoService.excluirTransacao(id);
    }

}