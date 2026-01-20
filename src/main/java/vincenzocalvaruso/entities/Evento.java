package vincenzocalvaruso.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

//- id (chiave primaria)
//- titolo
//- dataEvento (per le date meglio usare LocalDate)
//- descrizione
//- tipoEvento [PUBBLICO, PRIVATO]
//- numeroMassimoPartecipanti

@Entity
@Table(name = "eventi")
public class Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "titolo", nullable = false, length = 30)
    private String titolo;
    @Column(name = "dataEvento", nullable = false)
    private LocalDate dataEvento;
    @Column(name = "descrizione", nullable = false, length = 50)
    private String descrizione;
    @Enumerated(EnumType.STRING)
    private tipoEvento tipoEvento;

    public Evento() {
    }

    public Evento(String titolo, LocalDate dataEvento, String descrizione, tipoEvento tipoEvento) {
        this.titolo = titolo;
        this.dataEvento = dataEvento;
        this.descrizione = descrizione;
        this.tipoEvento = tipoEvento;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public LocalDate getDataEvento() {
        return dataEvento;
    }

    public void setDataEvento(LocalDate dataEvento) {
        this.dataEvento = dataEvento;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public tipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(tipoEvento tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    @Override
    public String toString() {
        return "Evento{" +
                "id=" + id +
                ", titolo='" + titolo + '\'' +
                ", dataEvento=" + dataEvento +
                ", descrizione='" + descrizione + '\'' +
                ", tipoEvento=" + tipoEvento +
                '}';
    }
}
