package gestion_phramcie.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pharmacie")
public class Pharmacie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String aicha;
    private String dakar;
    private String telephone;
    private String email;

    public Pharmacie() {
    }

    public Pharmacie(String aicha, String dakar, String telephone, String email) {
        this.aicha = aicha;
        this.dakar = dakar;
        this.telephone = telephone;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getAicha() {
        return aicha;
    }

    public void setAicha(String aicha) {
        this.aicha = aicha;
    }

    public String getDakar() {
        return dakar;
    }

    public void setDakar(String dakar) {
        this.dakar = dakar;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
