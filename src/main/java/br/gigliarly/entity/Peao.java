package br.gigliarly.entity;

import br.gigliarly.handler.MovimentoInvalidoException;

import java.util.HashMap;
import java.util.Map;

public class Peao implements Peca {
  String nome;
  int[] posicaoAtual; // 15 -> 1: linha; 5: coluna
  int[] posicaoAntiga;
  boolean status; // true -> pode se mover
  int casaMaximaMovimento;
  byte lado; // 1 para lado preto, -1 para lado branco
  Map<String, Boolean> movimentoPosivel;

  public Peao(int[] posicaoAtual, byte lado) {
    nome = "peao";
    this.posicaoAtual = posicaoAtual;
    status = false;
    casaMaximaMovimento = 2;
    this.lado = lado;
    movimentoPosivel = new HashMap<String, Boolean>() {{
      put("horizontal", false);
      put("vertical", true);
      put("diagonal", false);
    }};
  }

  @Override
  public void atualizarPosicao(int[] posicao) {
    if (this.posicaoAntiga != null) {
      this.casaMaximaMovimento = 1;
    }
    this.posicaoAntiga = this.posicaoAtual;
    this.posicaoAtual = posicao;
  }

  @Override
  public boolean validarMovimentacao(int[] posicaoEscolhida, int[] posicaoMaxima) throws MovimentoInvalidoException {
    if (this.posicaoAtual[1] != posicaoEscolhida[1]) {
      throw new MovimentoInvalidoException("Calma ae, ta indo pra onde?");
    }

    // como o peao so anda para frente nao vou verificar os outros lados
    int verticalEscolhida = posicaoEscolhida[0];
    int verticalMaxima = posicaoMaxima[0];
    int verticalAtual = posicaoAtual[0];

    if (lado == 1) {
      if (this.posicaoAtual[0] > verticalEscolhida) { // lado preto nao pode diminuir de posicao
        return false;
      }
      return verticalEscolhida <= (verticalAtual + casaMaximaMovimento) &&
              (verticalAtual + casaMaximaMovimento) <= verticalMaxima;
    }

    if (this.posicaoAtual[0] < verticalEscolhida) { // lado branco nao pode aumentar de posicao
      return false;
    }
    return verticalEscolhida >= (verticalAtual + (casaMaximaMovimento * lado)) &&
            (verticalAtual + (casaMaximaMovimento * lado)) >= verticalMaxima;

  }

  @Override
  public Map<String, Integer> direcionarMovimentacao() {
    // peao, so pra frente
    return Map.of("vertical", casaMaximaMovimento, "lado", (int) lado);
  }

  @Override
  public String toString() {
    return nome;
  }
}
