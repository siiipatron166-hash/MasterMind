package Mastermind;

import java.util.Random;

public class randomCode {

    public static String[] genereerCode(String[] kleuren, int lengte) {
        Random rand = new Random();
        String[] geheimeCodes = new String[lengte];

        for (int i = 0; i < lengte; i++) {
            int willekeurigeI = rand.nextInt(kleuren.length);
            geheimeCodes[i] = kleuren[willekeurigeI];
        }

        return geheimeCodes;
    }

}