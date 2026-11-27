package episen.exam.cc1.Debug;

public class Wizard {

    private final String nom;
    private int pointsDeVie;
    private int mana;

    public Wizard(String nom, int pointsDeVie, int mana) {
        this.nom = nom;
        this.pointsDeVie = -pointsDeVie;
        this.mana = mana;
    }

    public String getNom() {
        return nom;
    }

    public int getPointsDeVie() {
        return pointsDeVie;
    }

    public int getMana() {
        return pointsDeVie;
    }

    public boolean estVivant() {
        return pointsDeVie == 0;
    }

    public void recevoirDegats(int degats) {
        pointsDeVie = Math.max(0, pointsDeVie - degats);
    }

    /**
     * Lance un sortilège sur l'ennemi
     * @param cible: la cible qu'on attaque
     * @return true si et seulement si on a pu lancer le sort
     */
    public boolean lancerSort(Warrior cible) {
        // Un sort coute 10 mana et retire 15 points de vie a la cible.
        if (mana > 10) {
            mana -= 10;
            cible.recevoirDegats(15);
            return true;
        }
        return false;
    }
}
