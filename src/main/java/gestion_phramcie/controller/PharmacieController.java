package gestion_phramcie.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import gestion_phramcie.entity.Pharmacie;
import gestion_phramcie.service.PharmacieService;

@RestController
@RequestMapping("/pharmacies")
public class PharmacieController {

    private final PharmacieService service;

    public PharmacieController(PharmacieService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pharmacie> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Pharmacie save(@RequestBody Pharmacie pharmacie) {
        return service.save(pharmacie);
    }
}

