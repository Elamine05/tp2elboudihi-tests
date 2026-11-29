
package ma.emsi.elboudihi.tp2.tests;

import ma.emsi.elboudihi.tp2.tests.outil.meteo.MeteoTool;

public class TestMeteo {

    public static void main(String[] args) {

        MeteoTool meteoTool = new MeteoTool();

        // Coordonnees de Rome
        double latitude = 41.89;
        double longitude = 12.49;

        int nbJoursDebut = 0;
        int nbJours = 3;

        boolean pluiePrevue = meteoTool.isPluiePrevue(
                latitude,
                longitude,
                nbJoursDebut,
                nbJours
        );

        System.out.println("Ville : Rome");
        System.out.println("Latitude : " + latitude);
        System.out.println("Longitude : " + longitude);
        System.out.println("Duree du sejour : " + nbJours + " jours");
        System.out.println("Pluie prevue : " + pluiePrevue);
    }
}
