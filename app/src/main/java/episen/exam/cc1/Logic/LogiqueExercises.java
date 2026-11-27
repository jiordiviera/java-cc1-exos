package episen.exam.cc1.Logic;

import java.util.ArrayList;
import java.util.List;

public class LogiqueExercises {

    /** Retourne le plus grand des deux nombres. */
    public int maximum(int a, int b) {
        return Math.max(a, b);
    }

    /** Retourne le nombre de valeurs strictement positives du tableau. */
    public int compterPositifs(int[] valeurs) {
        int compteur = 0;
        for (int v : valeurs) {
            if (v > 0) {
                compteur++;
            }
        }
        return compteur;
    }

    /** Retourne la somme des nombres de la liste. Une liste vide donne 0. */
    public int somme(List<Integer> nombres) {
        int total = 0;
        for (int n : nombres) {
            total += n;
        }
        return total;
    }

    /** Retourne une ArrayList avec les nombres pairs, dans le meme ordre. */
    public ArrayList<Integer> filtrerPairs(List<Integer> nombres) {
        ArrayList<Integer> pairs = new ArrayList<>();
        for (int n : nombres) {
            if (n % 2 == 0) {
                pairs.add(n);
            }
        }
        return pairs;
    }

    /** Retourne true si la chaine texte est une des valeurs */
    public boolean contient(String[] valeurs, String texte) {
        for (String v : valeurs) {
            if (v.equals(texte)) {
                return true;
            }
        }
        return false;
    }

    /** Retourne l'indice de la premiere valeur egale a recherche, ou -1. */
    public int premierIndice(int[] valeurs, int recherche) {
        for (int i = 0; i < valeurs.length; i++) {
            if (valeurs[i] == recherche) {
                return i;
            }
        }
        return -1;
    }

    /** Renvoie un noeud papillon de coté 2*n, par exemple pour n = 3
     *
     *          ******
     *           ****
     *            **
     *           ****
     *          ******
     * 
     * On pourra utiliser System.lineSeparator() pour faire un retour a la ligne dans la String
     */
    public String papillon(int n) {
        StringBuilder sb = new StringBuilder();
        // 2n - 1 lignes : l'espacement va de 0 a n-1 puis redescend a 0
        for (int ligne = 0; ligne < 2 * n - 1; ligne++) {
            int espaces = ligne < n ? ligne : 2 * n - 2 - ligne;
            int etoiles = 2 * (n - espaces);
            sb.repeat(" ", espaces);
            sb.repeat("*", etoiles);
            if (ligne < 2 * n - 2) {
                sb.append(System.lineSeparator());
            }
        }
        return sb.toString();
    }
}
