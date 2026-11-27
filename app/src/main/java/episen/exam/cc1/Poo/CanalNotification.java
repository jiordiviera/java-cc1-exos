package episen.exam.cc1.Poo;

/** Un canal sait nommer et envoyer une notification. */
public interface CanalNotification {

    /** Retourne le nom court du canal, par exemple email ou sms. */
    String nom();

    /** Retourne une description de l'envoi. */
    String envoyer(Message message);
}
