package episen.exam.cc1;

import org.junit.jupiter.api.Test;

import episen.exam.cc1.Logic.LogiqueExercises;

import java.util.List;
import java.util.ArrayList;

import static org.assertj.core.api.Assertions.assertThat;

class LogiqueExercisesTest {

    private final LogiqueExercises exercices = new LogiqueExercises();

    @Test
    void maximumRetourneLePlusGrandNombre() {
        assertThat(exercices.maximum(8, 3)).isEqualTo(8);
        assertThat(exercices.maximum(-2, 4)).isEqualTo(4);
        assertThat(exercices.maximum(5, 5)).isEqualTo(5);
    }

    @Test
    void compterPositifsIgnoreZeroEtLesValeursNegatives() {
        assertThat(exercices.compterPositifs(new int[]{-2, 0, 3, 7, -1})).isEqualTo(2);
        assertThat(exercices.compterPositifs(new int[]{})).isZero();
    }

    @Test
    void sommeAdditionneTousLesNombresDeLaListe() {
        assertThat(exercices.somme(List.of(2, 3, 5))).isEqualTo(10);
        assertThat(exercices.somme(List.of())).isZero();
        assertThat(exercices.somme(List.of(-2, 2))).isZero();
    }

    @Test
    void filtrerPairsGardeLesPairsDansLeBonOrdre() {
        assertThat(exercices.filtrerPairs(List.of(5, 2, 8, 3, 4)))
                .isInstanceOf(ArrayList.class)
                .containsExactly(2, 8, 4);
        assertThat(exercices.filtrerPairs(List.of(1, 3, 5))).isEmpty();
    }

    @Test
    void contientChercheUnTexteDansLeTableau() {
        String[] animaux = {"chat", "chien", "lapin"};

        assertThat(exercices.contient(animaux, "chien")).isTrue();
        assertThat(exercices.contient(animaux, "tigre")).isFalse();
    }

    @Test
    void premierIndiceRetourneLePremierIndiceTrouve() {
        assertThat(exercices.premierIndice(new int[]{4, 7, 4, 9}, 4)).isEqualTo(0);
        assertThat(exercices.premierIndice(new int[]{4, 7, 4, 9}, 9)).isEqualTo(3);
        assertThat(exercices.premierIndice(new int[]{4, 7, 4, 9}, 2)).isEqualTo(-1);
        assertThat(exercices.premierIndice(new int[]{}, 2)).isEqualTo(-1);
    }
}
