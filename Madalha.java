package Random;

import java.util.Scanner;

public class Madalha {
	public static void main(String[] args) {

		int distancia;

		Scanner Ippo = new Scanner(System.in);

		System.out.println("Informe o valor da distância alcançada pelo foguete:");
		distancia = Ippo.nextInt();

		Ippo.close();

		if (distancia < 50) {
			System.out.println("Não ganhou medalha");
		} else if (distancia < 99) {
			System.out.println("Ganhou bronze, o esforço valeu a pena");
		} else if (distancia < 149) {
			System.out.println("Ganhou medalha de prata");
		} else {
			System.out.println("Medalha de ouro, parabéns pela dedicação!");
		}

	}

}
