package vincenzocalvaruso;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import vincenzocalvaruso.dao.EventiDAO;
import vincenzocalvaruso.entities.Evento;
import vincenzocalvaruso.entities.tipoEvento;

import java.time.LocalDate;

public class Application {
    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("gestioneeventi");

    public static void main(String[] args) {
        EntityManager entityManager = entityManagerFactory.createEntityManager(); // Oggetto speciale che gestisce tutte le interazioni con il DB
        EventiDAO eventiDAO = new EventiDAO(entityManager);

        //Creo nuovi records da inserire nel DB
        Evento concerto = new Evento(
                "Rock in Rome",
                LocalDate.of(2024, 6, 15),
                "Concerto live dei Rolling Stones",
                tipoEvento.PUBBLICO
        );
        Evento cena = new Evento(
                "Gala Aziendale",
                LocalDate.now().plusMonths(1), // Tra un mese esatto
                "Cena di fine anno presso Hotel Excelsior",
                tipoEvento.PRIVATO
        );
        Evento sport = new Evento(
                "Padel Pro Cup",
                LocalDate.parse("2024-09-20"),
                "Torneo regionale aperto a tutti",
                tipoEvento.PUBBLICO
        );

        //Inserisco gli eventi appena creati nel DB
        //Commentati perchè altrimenti ogni volta che testeremo il codice, salverebbe nuovi record
//        eventiDAO.save(concerto);
//        eventiDAO.save(cena);
//        eventiDAO.save(sport);


        //Testo il metodo .getById per trovare un record nel DB tramite il suo id
        try {
            Evento cercaEvento = eventiDAO.getById(2);
            System.out.println(cercaEvento.toString());
        } catch (RecodNotFoundException ex) {
            System.out.println(ex.getMessage());
        }


        //Testo il metodo .delete per trovare un record nel DB tramite il suo id ed eliminarlo.
        try {
            eventiDAO.delete(3);
        } catch (RecodNotFoundException ex) {
            System.out.println(ex.getMessage());
        }


        //Come da buona prassi termino tutte le attività per non lasciare memoria occupata.
        entityManager.close();
        entityManagerFactory.close();

    }
}
