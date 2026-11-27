package episen.exam.cc1.Poo;

import java.util.ArrayList;
import java.util.List;

/** Utilise un canal sans dependre d'une classe concrete. */
/** TODO: Implémente les fonctions nécessaire pour qu'on puisse utiliser le NotificationService avec
 * des Email et des SMS facilement. Pourquoi passer par CanalNotification.java plutôt qu'utiliser directement
 * EmailNotification ou SMSNotification dans cette classe ?
 * Se referer aux tests pour voir ce qui est attendu en terme de comportement
 */
public class NotificationService {

  private final List<CanalNotification> canaux;

  /** Recoit les canaux disponibles. La liste est copiee pour rester privee. */
  public NotificationService(List<CanalNotification> canaux) {
    this.canaux = new ArrayList<>(canaux);
  }

  /** Cree le service avec ses deux canaux de base. */
  public static NotificationService creerParDefaut() {
    return new NotificationService(List.of(new EmailNotification(), new SmsNotification()));
  }

  /** Retourne les noms des canaux dans leur ordre de creation. */
  public List<String> canauxDisponibles() {
    List<String> noms = new ArrayList<>();
    for (CanalNotification canal : canaux) {
      noms.add(canal.nom());
    }
    return noms;
  }

  /** Envoie le message avec le canal demande, sans tenir compte de la casse (majuscules). */
  public String envoyer(String nomCanal, Message message) {
    for (CanalNotification canal : canaux) {
      if (canal.nom().equalsIgnoreCase(nomCanal)) {
        return canal.envoyer(message);
      }
    }
    throw new IllegalArgumentException("Canal inconnu : " + nomCanal);
  }

  /** Envoie sur tout les canaux dans l'ordre, avec un tiret: "-" entre chaque message */
  public String broadcast(Message message) {
    List<String> envois = new ArrayList<>();
    for (CanalNotification canal : canaux) {
      envois.add(canal.envoyer(message));
    }
    return String.join("-", envois);
  }
}
