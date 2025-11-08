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
import ma.ensaf.model.Categorie;

@RestController
@RequestMapping("/api/categories")

public class CategorieRestController {
	@Autowired
	private CategorieRepository categorieRepository;

	@GetMapping
	public List<Categorie> getAllCategories() {
		return categorieRepository.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Categorie> getCategorieById(@PathVariable Long id) {
		return categorieRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Categorie> createCategorie(@RequestBody Categorie categorie) {
		Categorie savedCategorie = categorieRepository.save(categorie);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedCategorie);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Categorie> updateCategorie(@PathVariable Long id, @RequestBody Categorie categorie) {
		return categorieRepository.findById(id).map(existingCategorie -> {
			categorie.setId(id);
			Categorie updatedCategorie = categorieRepository.save(categorie);
			return ResponseEntity.ok(updatedCategorie);
		}).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCategorie(@PathVariable Long id) {
		return categorieRepository.findById(id).map(categorie -> {
			categorieRepository.delete(categorie);
			return ResponseEntity.noContent().<Void>build();
		}).orElse(ResponseEntity.notFound().build());
	}
}
