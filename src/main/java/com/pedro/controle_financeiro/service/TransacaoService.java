package com.pedro.controle_financeiro.service;

import com.pedro.controle_financeiro.entity.Transacao;
import com.pedro.controle_financeiro.repository.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransacaoService {

    private final TransacaoRepository transacaoRepository;

    public TransacaoService(TransacaoRepository transacaoRepository) {
        this.transacaoRepository = transacaoRepository;
    }

    public List<Transacao> listarTransacoes() {
        return transacaoRepository.findAll();
    }

    public Transacao salvarTransacao(Transacao transacao) {
        return transacaoRepository.save(transacao);
    }

    public Transacao atualizarTransacao(Long id, Transacao transacaoAtualizada) {

        Transacao transacao = transacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transação não encontrada."));

        transacao.setDescricao(transacaoAtualizada.getDescricao());
        transacao.setValor(transacaoAtualizada.getValor());
        transacao.setCategoria(transacaoAtualizada.getCategoria());
        transacao.setTipo(transacaoAtualizada.getTipo());
        transacao.setData(transacaoAtualizada.getData());

        return transacaoRepository.save(transacao);

    }

    public void excluirTransacao(Long id) {
        transacaoRepository.deleteById(id);
    }

}