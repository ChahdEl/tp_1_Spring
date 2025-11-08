package ma.ensaf.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.ensaf.model.DetailProduit;

public interface DetailProduitRepository extends JpaRepository<DetailProduit, Long> {

}
