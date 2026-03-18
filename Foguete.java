package Random;

import java.util.Scanner;

public class Foguete {

	public static void main(String[] args) {

		double agua, garrafa, porcentagem;

		Scanner Ippo = new Scanner(System.in);

		System.out.println("Informe a quantia de água preenchido na garrafa em ml:");
		agua = Ippo.nextDouble();

		garrafa = 2;

		porcentagem = (((agua / 1000) / garrafa) * 100);
		Ippo.close();

		if (porcentagem < 20) {
			System.out.println(porcentagem + "%" + " Há grandes chances de uma provável explosão!");
		}

		else if (porcentagem > 60) {
			System.out.println(porcentagem + "%" + "Ta pesadão,irá cair por terra!");
		} else if (porcentagem > 50) {
			System.out.println(porcentagem + "%" + " Aceitável");
		} else if (porcentagem > 30) {
			System.out.println(porcentagem + "%" + " Ideal");
		} else {
			System.out.println(porcentagem + "%" + "Não é ideal");
		}
	}

}
