package br.gigliarly.entity;

import br.gigliarly.handler.MovimentoInvalidoException;

import java.util.Map;

public interface Peca {
  void atualizarPosicao(int[] posicao);

  boolean validarMovimentacao(int[] posicaoEscolhida, int[] posicaoMaxima) throws MovimentoInvalidoException;

  Map<String, Integer> direcionarMovimentacao();
}
