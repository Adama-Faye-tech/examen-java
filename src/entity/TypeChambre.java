package entity;

public enum TypeChambre {
    STANDARD(20000),
    CONFORT(50000),
    SUITE(100000);

    private final int prixNuit;

    TypeChambre(int prixNuit) {
        this.prixNuit = prixNuit;
    }

    public int getPrixNuit() {
        return prixNuit;
    }
}
