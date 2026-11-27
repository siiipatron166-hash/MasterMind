
package Mastermind;

import java.util.Random;

public class KleurKeuze {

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

