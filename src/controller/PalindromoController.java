package controller;

import model.PilhaString;

public class PalindromoController {

    public String invertePalavra(String palavra) {

        PilhaString pilha = new PilhaString();
        String invertida = "";

        try {
            // Empilha cada letra
            for (int i = 0; i < palavra.length(); i++) {
                pilha.push(String.valueOf(palavra.charAt(i)));
            }

            // Desempilha formando a palavra invertida
            while (!pilha.isEmpty()) {
                invertida += pilha.pop();
            }

        } catch (Exception e) {
            System.out.println("Erro ao inverter palavra");
        }

        return invertida;
    }

    public boolean comparaPalavras(String original, String invertida) {
        return original.equalsIgnoreCase(invertida);
    }
}