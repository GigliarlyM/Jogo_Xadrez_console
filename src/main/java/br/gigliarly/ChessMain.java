package br.gigliarly;

import br.gigliarly.entity.MontadorTabuleiro;
import br.gigliarly.entity.Tabuleiro;
import br.gigliarly.handler.CasaOcupadaException;
import br.gigliarly.handler.MovimentoInvalidoException;
import br.gigliarly.handler.PecaNulaException;
import br.gigliarly.handler.PosicaoInvalidaException;

import javax.swing.*;

public class ChessMain {
  public static void main(String[] args) {
    // telinha inicial de boa-vindas
    JOptionPane.showMessageDialog(null, "Seja bem vindo ao ChessMain", "Boas-vindas", JOptionPane.PLAIN_MESSAGE);
    boolean clienteQuerContinuar = true;
    Tabuleiro tabuleiro;
    try {
      tabuleiro = MontadorTabuleiro.start();
    } catch (Exception e) {
      JOptionPane.showMessageDialog(null, "Ocorreu um problema no tabuleiro!");
      throw new RuntimeException(e.getMessage());
    }

    do {

      try {
        String escolhaPeca = JOptionPane.showInputDialog(tabuleiro + "Escolha uma peca que deseja mover (linha - coluna):");
        if (escolhaPeca == null) {
          clienteQuerContinuar = false;
          continue;
        }
        String[] escolhaSplitted = escolhaPeca.split("-");
        int linha = Integer.parseInt(escolhaSplitted[0].trim());
        int coluna = Integer.parseInt(escolhaSplitted[1].trim());

        tabuleiro.escolherCasa(linha - 1, coluna - 1);

        String escolhaCasa = JOptionPane.showInputDialog(tabuleiro + "Deseja mover para (linha - coluna):");
        if (escolhaCasa == null) {
          clienteQuerContinuar = false;
          continue;
        }
        String[] escolhaSplittedCasa = escolhaCasa.split("-");
        int linhaCasa = Integer.parseInt(escolhaSplittedCasa[0].trim());
        int colunaCasa = Integer.parseInt(escolhaSplittedCasa[1].trim());

        tabuleiro.moverPeca(linhaCasa - 1, colunaCasa - 1);

        String continua = JOptionPane.showInputDialog("Deseja continuar?").trim();
        if (continua.equalsIgnoreCase("nao") ||
                continua.equalsIgnoreCase("n") ||
                continua.equalsIgnoreCase("não")) {
          clienteQuerContinuar = false;
        }
      } catch (MovimentoInvalidoException e) {
        JOptionPane.showMessageDialog(null, "O senhor informou um movimento errado!\n" + e.getMessage());
      } catch (PosicaoInvalidaException e) {
        JOptionPane.showMessageDialog(null, "O senhor informou uma posicao errada!\n" + e.getMessage());
      } catch (CasaOcupadaException e) {
        JOptionPane.showMessageDialog(null, "Esta casa esta ocupada!\n" + e.getMessage());
      } catch (PecaNulaException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
      } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Ocorreu um erro!\n" + e.getMessage());
      }

    } while (clienteQuerContinuar);

    JOptionPane.showMessageDialog(null, "Muito obrigado por passar um tempo no meu jogo\nate mais");
  }
}
