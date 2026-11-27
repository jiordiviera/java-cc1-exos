package episen.exam.cc1;

import org.junit.jupiter.api.Test;

import episen.exam.cc1.Poo.EmailNotification;
import episen.exam.cc1.Poo.Message;

import static org.assertj.core.api.Assertions.assertThat;

class EmailNotificationTest {

    @Test
    void emailAnnonceSonNomEtFormateLeMessage() {
        EmailNotification email = new EmailNotification();
        Message message = new Message("lea@example.test", "Bonjour Lea");

        assertThat(email.nom()).isEqualTo("email");
        assertThat(email.envoyer(message))
                .isEqualTo("EMAIL vers lea@example.test : Bonjour Lea");
    }
}
