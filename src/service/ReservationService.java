package service;

import entity.Reservation;
import entity.StatutReservation;
import java.util.ArrayList;
import java.util.List;

public class ReservationService {
    private static ArrayList<Reservation> reservations = new ArrayList<>();
    public boolean ajouterReservation(String nom, int numChambre, int nuits, entity.TypeChambre type) {
       
        if (numChambre <= 0 || nuits <= 0) {
            return false; 
        }
        Reservation r = new Reservation(nom, numChambre, nuits, type);
        reservations.add(r);
        return true;
    }

    public List<Reservation> getReservationsActives() {
        ArrayList<Reservation> actives = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getStatut() == StatutReservation.VALIDEE) {
                actives.add(r);
            }
        }
        return actives;
    }

    public boolean annulerReservation(int id) {
        Reservation r = searchById(id);
        if (r == null) {
            throw new IllegalArgumentException("Reservation ID " + id + " introuvable");
        }
        r.setStatut(StatutReservation.ANNULEE);
        return true;
    }

    public double calculerCA() {
        double total = 0;
        for (Reservation r : getReservationsActives()) {
            total += r.getTypeChambre().getPrixNuit() * r.getNombreNuits();
        }
        return total;
    }

    public List<Reservation> getReservationsPlusLongSejour() {
        List<Reservation> actives = getReservationsActives();
        List<Reservation> resultat = new ArrayList<>();
        if (actives.isEmpty()) return resultat;

        int maxNuits = 0;
        for (Reservation r : actives) {
            if (r.getNombreNuits() > maxNuits) {
                maxNuits = r.getNombreNuits();
            }
        }
        for (Reservation r : actives) {
            if (r.getNombreNuits() == maxNuits) {
                resultat.add(r);
            }
        }
        return resultat;
    }

    private Reservation searchById(int id) {
        for (Reservation r : reservations) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }
}
