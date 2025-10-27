package br.gigliarly.entity;

import br.gigliarly.handler.CasaOcupadaException;

public class Casa {
  public String nome;
  private boolean status; // true para ocupado
  private Peca peca;
  private final int[] posicao;

  public Casa(int[] posicao) {
    this.posicao = posicao;
    this.nome = " ";
  }

  public void pecaPosicionada(Peca peca, String nome) throws CasaOcupadaException {
    if (this.peca != null) {
      throw new CasaOcupadaException("Ja tem uma peca aqui");
    }
    this.peca = peca;
    if (peca != null) {
      peca.atualizarPosicao(this.posicao);
    }
    status = true;
    this.nome = nome;
  }

  public boolean estaOcupada() {
    return this.status;
  }

  public Peca getPeca() {
    return this.peca;
  }

  public int[] getPosicao() {
    return this.posicao;
  }

  public void tirarPeca() {
    this.peca = null;
    this.status = false;
    this.nome = " ";
  }
}
