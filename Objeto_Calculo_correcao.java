package ClasseAbstrata;

import java.util.Scanner;

public class Objeto_Calculo_correcao {

	public static void main(String[] args) {
		
		Calculando_correcao objCalculo = new Calculando_correcao();		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Informe o valor de A: ");
		double x = ler.nextDouble();
		int z = (int) x;

		System.out.println("Informe o valor de bn: ");
		double y = ler.nextDouble();
		int w = (int) y;
		
		System.out.println("Somando");
		System.out.println("A soma é: " + objCalculo.som(x, y));
		
		System.out.println("Subtraindo");
		System.out.println("A subtração é: " + objCalculo.sub(x, y));
		
		System.out.println("Multiplicando");
		System.out.println("A multiplicação é: " + objCalculo.mult(x, y));

		System.out.println("Dividindo");
		System.out.println("A divisão é: " + objCalculo.div(z, w));
		
		System.out.println("Exponenciando");
		System.out.println("O exponencial é: " + objCalculo.exp(z, w));
	}
}