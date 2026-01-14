package PERSO1;

public class Dichotomie {
     public static int chercheprenom(String[] tabNoms, String nomRecherche) {
    int gauche = 0;
        int droite = tabNoms.length - 1;

        while (gauche <= droite) {
            int milieu = gauche + (droite - gauche) / 2;

            int comparaison = nomRecherche.compareTo(tabNoms[milieu]);
            if (comparaison == 0) {
                return milieu;
            } else if (comparaison < 0) {
                droite = milieu - 1;
            } else {
                gauche = milieu + 1;
            }
        }
        return -1;
    }
}
