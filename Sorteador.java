package Random;

import java.util.Random;

public class Sorteador {
	public static void main(String[] args) {

		int NumeroDoAluno;

		Random Ippo = new Random();

		NumeroDoAluno = Ippo.nextInt(30) + 1;

		System.out.println("O número sorteado foi: " +NumeroDoAluno);
	}

}
