package gestion_phramcie.service;

import java.util.List;

import org.springframework.stereotype.Service;

import gestion_phramcie.entity.Pharmacie;
import gestion_phramcie.repository.PharmacieRepository;

@Service
public class PharmacieService {

    private final PharmacieRepository repository;

    public PharmacieService(PharmacieRepository repository) {
        this.repository = repository;
    }

    public List<Pharmacie> getAll() {
        return repository.findAll();
    }

    public Pharmacie save(Pharmacie pharmacie) {
        return repository.save(pharmacie);
    }

    public PharmacieRepository getRepository() {
        return repository;
    }
}
