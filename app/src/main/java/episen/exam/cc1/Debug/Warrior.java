package episen.exam.cc1.Debug;

public class Warrior {

    private final String nom;
    private int pointsDeVie;
    private final int pointDeVieDeBase;
    private boolean isEnraged = false;
    private int attack = 5;

    public Warrior(String nom, int pointsDeVie) {
        this.nom = nom;
        this.pointsDeVie = pointsDeVie;
        this.pointDeVieDeBase = pointsDeVie;
    }

    public String getNom() {
        return nom;
    }

    public int getPointsDeVie() {
        return pointsDeVie;
    }

    public boolean estVivant() {
        return pointsDeVie >= 10;
    }

    public boolean isEnraged() {
      return isEnraged;
    }

    public void smash(Wizard cible) {
      cible.recevoirDegats(attack);
    }

    public void recevoirDegats(int degats) {
        // Les degats doivent faire baisser les points de vie, sans passer sous zero.
        pointsDeVie = pointsDeVie + degats;
    }
}
