package entity;

public class Reservation {
    private static int compteurId = 1;

    private int id;
    private String nomClient;
    private int numeroChambre;
    private int nombreNuits;
    private TypeChambre typeChambre;
    private StatutReservation statut;

    public Reservation(String nomClient, int numeroChambre, int nombreNuits, TypeChambre typeChambre) {
        this.id = compteurId++;
        this.nomClient = nomClient;
        this.numeroChambre = numeroChambre;
        this.nombreNuits = nombreNuits;
        this.typeChambre = typeChambre;
        this.statut = StatutReservation.VALIDEE;
    
  
    public int getId() { return id; }
    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }
    public int getNumeroChambre() { return numeroChambre; }
    public void setNumeroChambre(int numeroChambre) { this.numeroChambre = numeroChambre; }
    public int getNombreNuits() { return nombreNuits; }
    public void setNombreNuits(int nombreNuits) { this.nombreNuits = nombreNuits; }
    public TypeChambre getTypeChambre() { return typeChambre; }
    public void setTypeChambre(TypeChambre typeChambre) { this.typeChambre = typeChambre; }
    public StatutReservation getStatut() { return statut; }
    public void setStatut(StatutReservation statut) { this.statut = statut; }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", client='" + nomClient + '\'' +
                ", chambre=" + numeroChambre +
                ", nuits=" + nombreNuits +
                ", type=" + typeChambre +
                ", prix/nuit=" + typeChambre.getPrixNuit() +
                ", statut=" + statut +
                '}';
    }
}
