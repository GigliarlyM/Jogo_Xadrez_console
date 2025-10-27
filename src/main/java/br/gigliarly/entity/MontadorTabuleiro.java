package br.gigliarly.entity;

import br.gigliarly.handler.CasaOcupadaException;

public class MontadorTabuleiro {
  public static Tabuleiro start() throws CasaOcupadaException {
    Casa[][] casas = new Casa[8][8];
    for (int l = 0; l < 8; l++) {
      for (int c = 0; c < 8; c++) {
        casas[l][c] = new Casa(new int[]{l, c});
      }
    }

    for (int c = 0; c < 8; c++) {
      casas[1][c].pecaPosicionada(new Peao(new int[]{1, c}, (byte) 1), "P");
    }

    for (int c = 0; c < 8; c++) {
      casas[6][c].pecaPosicionada(new Peao(new int[]{6, c}, (byte) -1), "P");
    }

    casas[0][0].pecaPosicionada(null, "T");
    casas[0][7].pecaPosicionada(null, "T");
    casas[7][7].pecaPosicionada(null, "T");
    casas[7][0].pecaPosicionada(null, "T");

    casas[0][1].pecaPosicionada(null, "C");
    casas[0][6].pecaPosicionada(null, "C");
    casas[7][1].pecaPosicionada(null, "C");
    casas[7][6].pecaPosicionada(null, "C");

    casas[0][2].pecaPosicionada(null, "B");
    casas[0][5].pecaPosicionada(null, "B");
    casas[7][5].pecaPosicionada(null, "B");
    casas[7][2].pecaPosicionada(null, "B");

    casas[0][3].pecaPosicionada(null, "Q"); // Rainha
    casas[7][3].pecaPosicionada(null, "Q"); // Rainha

    casas[0][4].pecaPosicionada(null, "R");
    casas[7][4].pecaPosicionada(null, "R");

    return new Tabuleiro(casas);
  }
}
