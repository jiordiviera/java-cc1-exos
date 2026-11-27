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
        // TODO: Ecris ici un test unitaire
        // Il doit vérifier qu'un Warrior, lorsque ses PV passent en dessous de 1/4 de ses PV de base
        // Qu'il devient enragé
    }

    @Test
    void unWarriorDoubleSesDegatsQuandIlEstEnrage() {
        // TODO: Ecris ici un test unitaire
        // Il doit vérifier qu'un Warrior enragé enleve deux fois plus de pv
        // Qu'avec son attaque de base !
    }
}
