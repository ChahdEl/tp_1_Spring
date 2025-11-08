package ma.ensaf.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.ensaf.model.Fournisseur;

public interface FournisseurRepository extends JpaRepository<Fournisseur, Long> {

}
