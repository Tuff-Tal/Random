package Random;

import java.util.Random;
import java.util.Scanner;

public class Adivinhação {
	public static void main(String[] args) {

		int Num, Num2;

		Scanner Sendo = new Scanner(System.in);

		System.out.println("Tente adivinhar o valor que a máquina irá gerar:");
		Num2 = Sendo.nextInt();
		Sendo.close();

		Random Ippo = new Random();

		Num = Ippo.nextInt(13) + 1;

		if (Num == Num2) {
			System.out.println("Brabo demais");
			System.out.println("O número era:" + Num);
		}

		else if (Num2 == Num + 1) {
			System.out.println("Oloco, passou perto");
			System.out.println("O número era:" + Num);
		}

		else if (Num2 == Num - 1) {
			System.out.println("Nossa! essa foi quase!!!");
			System.out.println("O número era:" + Num);
		}

		else {
			System.out.println("Muito ruim, errou feio!");
			System.out.println("O número era:" + Num);
		}
	}

}
