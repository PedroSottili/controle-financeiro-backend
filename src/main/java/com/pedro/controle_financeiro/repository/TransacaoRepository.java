package com.pedro.controle_financeiro.repository;

import com.pedro.controle_financeiro.entity.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

}