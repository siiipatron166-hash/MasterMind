
package Mastermind;

import java.util.Random;

public class KleurKeuze {
	
	/**
	 * Controleert of de ingevoerde kleur overeenkomt met een van de beschikbare kleuren.
	 * Hierbij maakt het niet uit of de gebruiker hoofdletters of kleine letters gebruikt.
	 *
	 * @param invoer De kleur die de gebruiker heeft ingevoerd.
	 * @return De geldige kleur uit de kleurenlijst.
	 * @throws IllegalArgumentException Als de ingevoerde kleur niet geldig is.
	 */
    public String controleerKleur(String invoer) {

        String[] kleuren = {
            "Rood", "Blauw", "Geel",
            "Paars", "Oranje", "Groen"
        };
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
        public String[] genereerCode(String[] kleuren, int lengte) {
            Random rand = new Random();
            String[] geheimeCodes = new String[lengte];

            for (int i = 0; i < lengte; i++) {
                int willekeurigeI = rand.nextInt(kleuren.length);
                geheimeCodes[i] = kleuren[willekeurigeI];
            }

            return geheimeCodes;
        }

   
        
    }

