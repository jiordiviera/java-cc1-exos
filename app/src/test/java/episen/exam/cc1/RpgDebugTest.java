package episen.exam.cc1;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

import episen.exam.cc1.Debug.Combat;
import episen.exam.cc1.Debug.Warrior;
import episen.exam.cc1.Debug.Wizard;

class RpgDebugTest {

    @Test
    void unWizardPeutLancerUnSortAvecExactementDixMana() {
        Wizard wizard = new Wizard("Merlin", 30, 10);
        Warrior warrior = new Warrior("Conan", 40);

        assertThat(wizard.lancerSort(warrior)).isTrue();
        assertThat(wizard.getMana()).isZero();
    }

    @Test
    void lesDegatsFontBaisserLesPointsDeVieSansPasserSousZero() {
        Warrior warrior = new Warrior("Conan", 40);

        warrior.recevoirDegats(8);
        assertThat(warrior.getPointsDeVie()).isEqualTo(32);

        warrior.recevoirDegats(100);
        assertThat(warrior.getPointsDeVie()).isZero();
    }

    @Test
    void leCombatSeTermineQuandUnSeulPersonnageEstVaincu() {
        Wizard wizard = new Wizard("Merlin", 20, 30);
        Warrior warrior = new Warrior("Conan", 40);
        Combat combat = new Combat(wizard, warrior);

        assertThat(combat.estTermine()).isFalse();
        wizard.recevoirDegats(20);
        assertThat(combat.estTermine()).isTrue();
    }

    @Test
    void unWarriorDoitDevenirEnrageQuandIlEstProcheDeLaMort() {
        Warrior warrior = new Warrior("Conan", 40);
        assertThat(warrior.isEnraged()).isFalse();

        // 40 -> 10 PV : exactement 1/4, pas encore en dessous
        warrior.recevoirDegats(30);
        assertThat(warrior.getPointsDeVie()).isEqualTo(10);
        assertThat(warrior.isEnraged()).isFalse();

        // 10 -> 9 PV : en dessous de 1/4, il devient enrage
        warrior.recevoirDegats(1);
        assertThat(warrior.isEnraged()).isTrue();
    }

    @Test
    void unWarriorDoubleSesDegatsQuandIlEstEnrage() {
        Warrior warrior = new Warrior("Conan", 40);
        Wizard wizard = new Wizard("Merlin", 100, 0);

        // Attaque de base : 5 degats
        warrior.smash(wizard);
        int degatsDeBase = 100 - wizard.getPointsDeVie();
        assertThat(degatsDeBase).isEqualTo(5);

        // On rend le warrior enrage (40 -> 5 PV)
        warrior.recevoirDegats(35);
        assertThat(warrior.isEnraged()).isTrue();

        int pvAvant = wizard.getPointsDeVie();
        warrior.smash(wizard);
        assertThat(pvAvant - wizard.getPointsDeVie()).isEqualTo(2 * degatsDeBase);
    }
}
