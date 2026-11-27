package episen.exam.cc1.Poo;

/**
 * Une classe de "sms"
 * Ses messages sont au format: "SMS vers <destinataire> : <contenu>"
 */
public class SmsNotification implements CanalNotification {

    @Override
    public String nom() {
        return "sms";
    }

    @Override
    public String envoyer(Message message) {
        return "SMS vers " + message.destinataire() + " : " + message.contenu();
    }
}
