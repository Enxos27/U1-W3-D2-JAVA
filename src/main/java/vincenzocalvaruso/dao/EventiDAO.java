package vincenzocalvaruso.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import vincenzocalvaruso.RecodNotFoundException;
import vincenzocalvaruso.entities.Evento;

public class EventiDAO {
    private final EntityManager entityManager;

    public EventiDAO(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(Evento evento) {
        // L'EntityManager creare una nuova transazione
        EntityTransaction transaction = entityManager.getTransaction();

        // Faccio partire la transazione
        transaction.begin();


        // Uso il  metodo .persist() dell'EntityManager
        entityManager.persist(evento);

        // Per salvare effettivamente devo fare il COMMIT della transazione
        transaction.commit();

        //Messaggio di avvenuto salvataggio
        System.out.println("L'evento " + evento.getTitolo() + " è stato salvato correttamente nel DB!");

    }

    public Evento getById(long id) {
        //Cerco l'emlemento con il metodo .find(), se non lo trovo lancio un eccezione, altrimenti lo restituisco.
        Evento trovato = entityManager.find(Evento.class, id);
        if (trovato == null) throw new RecodNotFoundException(id);
        return trovato;
    }

    public void delete(long id) {
        //Riciclo il metodo .getById precedentemente creato e testato
        Evento trovato = this.getById(id);
        EntityTransaction transaction = entityManager.getTransaction();

        // Faccio partire la transazione
        transaction.begin();


        // Uso il  metodo .remove() dell'EntityManager per rimuovere il record precedentemente trovato
        entityManager.remove(trovato);

        // Per salvare effettivamente devo fare il COMMIT della transazione
        transaction.commit();

        //Messaggio di avvenuta eliminazione
        System.out.println("L'evento con id " + id + " è stato eliminato correttamente dal DB!");

    }
}
