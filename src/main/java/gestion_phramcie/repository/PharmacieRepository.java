package gestion_phramcie.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import gestion_phramcie.entity.Pharmacie;

public interface PharmacieRepository extends JpaRepository<Pharmacie, Long> {
}
