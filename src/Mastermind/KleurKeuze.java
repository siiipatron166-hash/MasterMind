
package Mastermind;

import java.util.Random;
import java.util.Scanner;

public class KleurKeuze {
	
	String[] kleuren = {
            "Rood", "Blauw", "Geel",
            "Paars", "Oranje", "Groen"
        };
	
	public void beginScherm(int codeLengte ) {
		
		System.out.println("MasterMind");
		System.out.println("CodeMaker: Computer");
		System.out.println("CodeKraker: Jij ");
		System.out.println("Je kan kiezen uit de kleuren: Rood, Blauw, Geel, Paars, Oranje, Groen");
		System.out.println("De geheime code bestaat uit " + codeLengte + " kleuren.");	
	}
	
	/**
	 * Controleert of de ingevoerde kleur overeenkomt met een van de beschikbare kleuren.
	 * Hierbij maakt het niet uit of de gebruiker hoofdletters of kleine letters gebruikt.
	 *
	 * @param invoer De kleur die de gebruiker heeft ingevoerd.
	 * @return De geldige kleur uit de kleurenlijst.
	 * @throws IllegalArgumentException Als de ingevoerde kleur niet geldig is.
	 */
    public String controleerKleur(String invoer) {

      
        //for each	
        for (String kleur : kleuren) {
        	//vergelijken en hoofd- en kleine letters kunnen
            if (invoer.equalsIgnoreCase(kleur)) {
                return kleur;
            }
        }

        throw new IllegalArgumentException(
            "Gebruik alleen de beschikbare kleuren en geen getallen!"
        ); }
    
    	
    /**
     * Genereert een geheime code met willekeurige kleuren uit de beschikbare kleurenlijst.
     *
     * @param kleuren De lijst met beschikbare kleuren waaruit gekozen wordt.
     * @param lengte Het aantal kleuren waaruit de geheime code moet bestaan.
     * @return Een array met de willekeurig gekozen kleuren voor de geheime code.
     */
        public String[] genereerCode(int lengte) {
            Random rand = new Random();
            String[] geheimeCodes = new String[lengte];

            for (int i = 0; i < lengte; i++) {
                int willekeurigeI = rand.nextInt(kleuren.length);
                geheimeCodes[i] = kleuren[willekeurigeI];
            }

            return geheimeCodes;
        }
        
        /**
         * Leest invoer van de gebruiker en controleert of er nog invoer beschikbaar is.
         *
         * @param sc De Scanner waarmee de gebruiker invoer geeft.
         * @return De ingevoerde tekst.
         * @throws NoSuchElementException Als er geen invoer meer beschikbaar is.
         */
        public String leesInvoer(Scanner sc) {
            return sc.next();
        }

   
        
    }

