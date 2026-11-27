package episen.exam.cc1.Debug;

/**
 * Une "simulation" de Combat entre deux personnages, un Wizard (Magicien) et un (Warior) Guerrier
 * Les personnages ont des points de vie et une attaque leur fait perdre des points de vie.
 * Le combat se termine si un des personnages est mort (n'a plus de point de vie)
 */
public class Combat {

    private final Wizard wizard;
    private final Warrior warrior;

    public Combat(Wizard wizard, Warrior warrior) {
        this.wizard = wizard;
        this.warrior = warrior;
    }

    /** Le combat est fini des qu'un des deux personnages est vaincu. */
    public boolean estTermine() {
        return !wizard.estVivant() || !warrior.estVivant();
    }
}
