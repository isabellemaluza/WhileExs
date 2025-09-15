package Aula1509;

import java.text.DecimalFormat;

import javax.swing.JOptionPane;

public class exemploWhile {

	public static void main(String[] args) {
		int total_de_notas = 20;
		double soma = 0.0;
		int contador = 1;
		
		JOptionPane.showMessageDialog(null, "Você irá digitar" + total_de_notas + "notas. ", "Calcular a média", JOptionPane.INFORMATION_MESSAGE);
		while(contador <= total_de_notas) {
			String notaStr = JOptionPane.showInputDialog(null,"Digite a " + contador + "ª nota", "Entrada de nota("+ contador + "de" + total_de_notas +")",JOptionPane.QUESTION_MESSAGE);
			double nota = Double.parseDouble(notaStr);
			soma += nota;
			contador ++;
		}
		double media = soma/total_de_notas;
		DecimalFormat df = new DecimalFormat("#.##");
		String mensagemResultado = "--- Resultado Final --- \n\n" + 
		"Total de Notaas: " + df.format(soma) + "\n" +
				"Média das" + total_de_notas + "notas: " + df.format(media);
		JOptionPane.showMessageDialog(null, mensagemResultado, "Cálculo Concluídp", JOptionPane.INFORMATION_MESSAGE);
	}

}
