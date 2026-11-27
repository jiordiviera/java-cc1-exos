package episen.exam.cc1.Poo;

/**
 * Un message a envoyer : un destinataire et un contenu.
 * Le record genere automatiquement le constructeur, les accesseurs
 * destinataire() et contenu(), ainsi que equals, hashCode et toString.
 */
public record Message(String destinataire, String contenu) {
}
