package br.gigliarly.entity;

import br.gigliarly.handler.CasaOcupadaException;
import br.gigliarly.handler.MovimentoInvalidoException;
import br.gigliarly.handler.PecaNulaException;
import br.gigliarly.handler.PosicaoInvalidaException;

import java.util.Map;

public class Tabuleiro {
  Casa casaEscolhida;
  Casa[][] casas;

  Tabuleiro(Casa[][] casas) {
    this.casas = casas;
  }

  public void escolherCasa(int linha, int coluna) throws PosicaoInvalidaException, PecaNulaException {
    if (!casas[linha][coluna].estaOcupada()) {
      throw new PosicaoInvalidaException("A casa esta vazia");
    }
    if(casas[linha][coluna].getPeca() == null) {
      throw new PecaNulaException("Essa peca nao pode se mover");
    }
    this.casaEscolhida = casas[linha][coluna];
  }

  public void moverPeca(int linha, int coluna) throws MovimentoInvalidoException, CasaOcupadaException {
    if (!this.validarMovimento(new int[]{linha, coluna})) {
      throw new MovimentoInvalidoException("Num vai da nao! (mover a peca)");
    }
    Peca peca = this.casaEscolhida.getPeca();
    int[] posicaoAtual = this.casaEscolhida.getPosicao();

    this.casas[linha][coluna].pecaPosicionada(peca, peca.toString().toUpperCase().substring(0, 1));
    this.casas[posicaoAtual[0]][posicaoAtual[1]].tirarPeca();
  }

  private boolean validarMovimento(int[] posicaoEscolhida) throws MovimentoInvalidoException {
    Peca getPeca = this.casaEscolhida.getPeca();
    Map<String, Integer> direcionador = getPeca.direcionarMovimentacao();
    int verticalMaximaMovimento = direcionador.get("vertical") * direcionador.get("lado");      // vertical: onde a peca esta, apenas, na linha

    return getPeca.validarMovimentacao(
            posicaoEscolhida,
            new int[]{getVerticalMaxima(verticalMaximaMovimento), casaEscolhida.getPosicao()[1]}
    );
  }

  int getVerticalMaxima(int verticalMaximaMovimento) {
    // Vou realizar uma pesquisa da proxima casa que esta ocupada (status = true)
    // Primeiramente para o lado preto
    if (verticalMaximaMovimento > 0) {
      for (int i = this.casaEscolhida.getPosicao()[0] + 1; i < casas.length; i++) {
        Casa temp = this.casas[i][this.casaEscolhida.getPosicao()[1]];
        if (temp.estaOcupada()) {
          return i;
        }
      }
    }

    if (verticalMaximaMovimento < 0) {
      for (int i = this.casaEscolhida.getPosicao()[0] - 1; i > 0; i--) { // tirar um antes pra nao cair na mesma posicao
        Casa temp = this.casas[i][this.casaEscolhida.getPosicao()[1]];
        if (temp.estaOcupada()) {
          return i;
        }
      }
    }

    return verticalMaximaMovimento;
  }

  @Override
  public String toString() {
    StringBuffer msg = new StringBuffer();
    msg.append(" 1 2 3 4 5 6 7 8\n");

    for (int linha = 0; linha < casas.length; linha++) {
      msg.append(linha + 1);
      for (Casa value : casas[linha]) {
        msg.append(value.nome);
      }
      msg.append("\n");
    }

    return msg.toString();
  }
}
