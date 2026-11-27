package episen.exam.cc1;

import org.junit.jupiter.api.Test;

import episen.exam.cc1.Poo.CanalNotification;
import episen.exam.cc1.Poo.EmailNotification;
import episen.exam.cc1.Poo.Message;
import episen.exam.cc1.Poo.NotificationService;
import episen.exam.cc1.Poo.SmsNotification;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NotificationServiceTest {

    @Test
    void leServiceDeBaseProposeLesDeuxCanaux() {
        NotificationService service = NotificationService.creerParDefaut();
        assertThat(service.canauxDisponibles()).containsExactly("email", "sms");
    }

    @Test
    void leServiceChoisitLeCanalDemande() {
        NotificationService service = NotificationService.creerParDefaut();
        Message message = new Message("lea@example.test", "Bonjour");

        assertThat(service.envoyer("EMAIL", message))
                .isEqualTo("EMAIL vers lea@example.test : Bonjour");
        assertThat(service.envoyer("sms", message))
                .isEqualTo("SMS vers lea@example.test : Bonjour");
    }


    //TODO: A décommenter quand vous avez un peu avancé !
    // @Test
    // void leServiceBroadcastPartout() {
    //     NotificationService service = new NotificationService(
    //       List.of(new SmsNotification(),
    //       new EmailNotification())
    //     );

    //     Message message = new Message("lea@example.test", "Bonjour");

    //     String resultat = service.broadcast(message);

    //     assertThat(resultat).isEqualTo("SMS vers lea@example.test : Bonjour" + "-" + "EMAIL vers lea@example.test : Bonjour");
    // }

    @Test
    void leServiceRefuseUnCanalInconnu() {
        NotificationService service = NotificationService.creerParDefaut();
        Message message = new Message("lea@example.test", "Bonjour");

        assertThatThrownBy(() -> service.envoyer("courrier", message))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("courrier");
    }

    @Test
    void leServiceAccepteUnNouveauCanalSansLeModifier() {
        CanalNotification canalTest = new CanalNotification() {
            @Override
            public String nom() {
                return "test";
            }

            @Override
            public String envoyer(Message message) {
                return "TEST vers " + message.destinataire() + " : " + message.contenu();
            }
        };
        NotificationService service = new NotificationService(List.of(canalTest));

        assertThat(service.canauxDisponibles()).containsExactly("test");
        assertThat(service.envoyer("test", new Message("client-1", "OK")))
                .isEqualTo("TEST vers client-1 : OK");
    }
}
