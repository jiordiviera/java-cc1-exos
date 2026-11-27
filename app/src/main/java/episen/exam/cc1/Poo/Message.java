package episen.exam.cc1.Poo;

/**
 * TODO: remplace cette classe par un record avec les champs destinataire et contenu.
 * Garde le constructeur et les methodes d'acces utilises par les tests.
 */
public class Message {
    private final String destinataire;
    private final String contenu;

    public Message(String destinataire, String contenu) {
        this.destinataire = destinataire;
        this.contenu = contenu;
    }

    public String destinataire() {
        return destinataire;
    }

    public String contenu() {
        return contenu;
    }
}
