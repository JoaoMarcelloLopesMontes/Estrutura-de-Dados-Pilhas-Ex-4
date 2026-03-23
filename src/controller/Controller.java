package controller;
import pilhastring.PilhaString;
import pilhaint.Pilha;
public class Controller {

	public Controller() {
		super();
	}
	
	public String decToBin(int input) {
		Pilha p = new Pilha();
		
		while(input > 1) {
			int valor = input % 2;
			p.push(valor);
			input = input/2;
		}
		
		p.push(input);
		
		String resultado = "";

		while(!p.isEmpty()) {
			try {
		    resultado += p.pop();
			}catch(Exception e) {
				e.printStackTrace();
			}
		}

		return resultado;
	}
	
	
	
	
	
}
