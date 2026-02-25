package aula03Variaveis;

import java.util.Scanner;

public class Conversor {

	public static void main(String[] args) {
		double celsius, fahrenheit;

		Scanner ler = new Scanner(System.in);

		System.out.println("digite o primeiro valor: ");
		fahrenheit = ler.nextInt();

		celsius = ((fahrenheit - 32) * 5) / 9;
		System.out.println("seu valor em celsius é " + celsius);
		ler.close();
	}

}
