package view;

import controller.PalindromoController;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        PalindromoController pc = new PalindromoController();

        String palavra = JOptionPane.showInputDialog("Digite uma palavra:");

        String invertida = pc.invertePalavra(palavra);

        boolean resultado = pc.comparaPalavras(palavra, invertida);

        if (resultado) {
            System.out.println("É um palíndromo!");
        } else {
            System.out.println("Não é um palíndromo!");
        }

        System.out.println("Palavra invertida: " + invertida);
    }
}