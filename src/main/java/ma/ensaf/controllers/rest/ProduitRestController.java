package ma.ensaf.controllers.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ma.ensaf.dao.CategorieRepository;
import ma.ensaf.dao.FournisseurRepository;
import ma.ensaf.dao.ProduitRepository;
import ma.ensaf.dao.TagRepository;
import ma.ensaf.model.Categorie;
import ma.ensaf.model.Fournisseur;
import ma.ensaf.model.Produit;
import ma.ensaf.model.Tag;

@RestController
@RequestMapping("/api/produits")

public class ProduitRestController {
	@Autowired
	private ProduitRepository produitRepository;

	@Autowired
	private CategorieRepository categorieRepository;

	@Autowired
	private FournisseurRepository fournisseurRepository;

	@Autowired
	private TagRepository tagRepository;

	@GetMapping
	public List<Produit> getAllProduits() {
		return produitRepository.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Produit> getProduitById(@PathVariable Long id) {
		return produitRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Produit> createProduit(@RequestBody Produit produit) {
		// Associer la catégorie existante
		if (produit.getCategorie() != null && produit.getCategorie().getId() != null) {
			Categorie categorie = categorieRepository.findById(produit.getCategorie().getId())
					.orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
			produit.setCategorie(categorie);
		}

		// Associer le fournisseur existant
		if (produit.getFournisseur() != null && produit.getFournisseur().getId() != null) {
			Fournisseur fournisseur = fournisseurRepository.findById(produit.getFournisseur().getId())
					.orElseThrow(() -> new RuntimeException("Fournisseur introuvable"));
			produit.setFournisseur(fournisseur);
		}

		// Associer les tags existants
		if (produit.getTags() != null && !produit.getTags().isEmpty()) {
			List<Tag> tags = produit.getTags().stream().map(tag -> tagRepository.findById(tag.getId())
					.orElseThrow(() -> new RuntimeException("Tag introuvable"))).toList();
			produit.setTags(tags);
		}

		Produit savedProduit = produitRepository.save(produit);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedProduit);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Produit> updateProduit(@PathVariable Long id, @RequestBody Produit produit) {
		return produitRepository.findById(id).map(existingProduit -> {
			produit.setId(id);

			// Associer la catégorie
			if (produit.getCategorie() != null && produit.getCategorie().getId() != null) {
				Categorie categorie = categorieRepository.findById(produit.getCategorie().getId())
						.orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
				produit.setCategorie(categorie);
			}

			// Associer le fournisseur
			if (produit.getFournisseur() != null && produit.getFournisseur().getId() != null) {
				Fournisseur fournisseur = fournisseurRepository.findById(produit.getFournisseur().getId())
						.orElseThrow(() -> new RuntimeException("Fournisseur introuvable"));
				produit.setFournisseur(fournisseur);
			}

			// Associer les tags
			if (produit.getTags() != null && !produit.getTags().isEmpty()) {
				List<Tag> tags = produit.getTags().stream().map(tag -> tagRepository.findById(tag.getId())
						.orElseThrow(() -> new RuntimeException("Tag introuvable"))).toList();
				produit.setTags(tags);
			}

			// Mettre à jour le détail produit
			if (produit.getDetailProduit() != null) {
				produit.getDetailProduit().setId(existingProduit.getDetailProduit().getId());
			}

			Produit updatedProduit = produitRepository.save(produit);
			return ResponseEntity.ok(updatedProduit);
		}).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProduit(@PathVariable Long id) {
		return produitRepository.findById(id).map(produit -> {
			produitRepository.delete(produit);
			return ResponseEntity.noContent().<Void>build();
		}).orElse(ResponseEntity.notFound().build());
	}

}
