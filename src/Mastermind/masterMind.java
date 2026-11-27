package Mastermind;

import java.util.Scanner;

public class masterMind {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		KleurKeuze kleurControle = new KleurKeuze();
		KleurKeuze randomCode = new KleurKeuze();

		String codeMaker = "CodeMaker";
		String codeKraker = "CodeKraker";

		int zwartePionnen = 0;
		int wittePionnen = 0;

		// pins
		String[] kleuren = { "Rood", "Blauw", "Geel", "Paars", "Oranje", "Groen" };

		// Geheime code
		String[] geheimeCodes = randomCode.genereerCode(kleuren, 4);

		System.out.println("MasterMind");

		System.out.println("CodeMaker: " + codeMaker);
		System.out.println("CodeKraker: " + codeKraker);

		System.out.println("De geheime code bestaat uit" + geheimeCodes.length + " kleuren.");

		// beurt

		for (int beurt = 1; beurt <= 10; beurt++) {
			boolean[] gebruikt = new boolean[geheimeCodes.length];
			String[] pogingen = new String[geheimeCodes.length];

			System.out.println();
			System.out.println("Dit is beurt: " + beurt);

			// Zwarte en witte pionnen
			zwartePionnen = 0;
			wittePionnen = 0;

			for (int poging = 0; poging < pogingen.length; poging++) {

				boolean geldigeKleur = false;
				//! is not
				while (!geldigeKleur) {

					System.out.println("Rij " + beurt + " vakje " + (poging + 1));

					String invoer = sc.next();

					try {

						pogingen[poging] = kleurControle.controleerKleur(invoer);

						geldigeKleur = true;

					} catch (IllegalArgumentException e) {

						System.out.println(e.getMessage());
						System.out.println("Probeer opnieuw!");

					}
				}
			}

			for (int i = 0; i < pogingen.length; i++) {
				String message = "Fout";
				if (pogingen[i].equals(geheimeCodes[i])) {

					message = "Zwart";
					zwartePionnen++;
					gebruikt[i] = true;

				}
				// vergelijken secretcode
				else {
					for (int j = 0; j < geheimeCodes.length; j++) {
						if (pogingen[i].equals(geheimeCodes[j])) {
							message = "Wit";
							wittePionnen++;
							gebruikt[j] = true;
							break;
						}
					}

				}
				System.out.println(message);
			}

//			 wanneer gewonnen wanneer verloren bepalen
			if (zwartePionnen == pogingen.length) {

				System.out.println();
				System.out.println("Je hebt gewonnen!");
				System.out.println("Aantal pogingen: " + beurt);

				break;
			}

			if (beurt == 10) {

				System.out.println();
				System.out.println("Je hebt verloren!");
				System.out.println("De geheime code was:");

				for (int i = 0; i < 4; i++) {

					System.out.println(geheimeCodes[i]);

				}
			}
		}

		System.out.println();
		System.out.println("----- EINDE SPEL -----");

		sc.close();
	}
}