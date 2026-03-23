package view;
import javax.swing.JOptionPane;

import controller.Controller;
public class Main {
	public static void main (String args[]) {
		Controller c = new Controller();
		
		int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero de 0 a 10000"));
		String binarioConcatenado = c.decToBin(numero);
		System.out.print("O SEU NUMERO EM BINARIO => " +binarioConcatenado);
		
		
	}
}
