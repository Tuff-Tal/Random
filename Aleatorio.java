package Random;

import java.util.Random;

public class Aleatorio {

	public static void main(String[] args) {

		int numero;

		Random Ippo = new Random();

		numero = Ippo.nextInt(9) + 1;

		System.out.println(numero);
	}

}
