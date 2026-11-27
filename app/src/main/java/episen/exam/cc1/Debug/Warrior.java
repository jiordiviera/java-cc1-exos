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
        return pointsDeVie > 0;
    }

    public boolean isEnraged() {
      return isEnraged;
    }

    public void smash(Wizard cible) {
      if (isEnraged) {
        cible.recevoirDegats(attack * 2);
      } else {
        cible.recevoirDegats(attack);
      }
    }

    public void recevoirDegats(int degats) {
        // Les degats doivent faire baisser les points de vie, sans passer sous zero.
        pointsDeVie = Math.max(0, pointsDeVie - degats);
        // En dessous d'1/4 des PV de base, le guerrier devient enrage.
        // (pointsDeVie * 4 < base) evite l'arrondi de la division entiere base / 4.
        if (pointsDeVie * 4 < pointDeVieDeBase) {
            isEnraged = true;
        }
    }
}
