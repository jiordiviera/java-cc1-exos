package episen.exam.cc1.Poo;

/**
 * Une classe d'email
 * Ses messages sont au format "EMAIL vers <destinataire> : <contenu>"
 */
public class EmailNotification implements CanalNotification {

    @Override
    public String nom() {
        return "email";
    }

    @Override
    public String envoyer(Message message) {
        return "EMAIL vers " + message.destinataire() + " : " + message.contenu();
    }
}
