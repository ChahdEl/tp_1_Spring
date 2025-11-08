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

import ma.ensaf.dao.FournisseurRepository;
import ma.ensaf.model.Fournisseur;

@RestController
@RequestMapping("/api/fournisseurs")
public class FournisseurRestController {

	@Autowired
	private FournisseurRepository fournisseurRepository;

	@GetMapping
	public List<Fournisseur> getAllFournisseurs() {
		return fournisseurRepository.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Fournisseur> getFournisseurById(@PathVariable Long id) {
		return fournisseurRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Fournisseur> createFournisseur(@RequestBody Fournisseur fournisseur) {
		Fournisseur savedFournisseur = fournisseurRepository.save(fournisseur);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedFournisseur);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Fournisseur> updateFournisseur(@PathVariable Long id, @RequestBody Fournisseur fournisseur) {
		return fournisseurRepository.findById(id).map(existingFournisseur -> {
			fournisseur.setId(id);
			Fournisseur updatedFournisseur = fournisseurRepository.save(fournisseur);
			return ResponseEntity.ok(updatedFournisseur);
		}).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteFournisseur(@PathVariable Long id) {
		return fournisseurRepository.findById(id).map(fournisseur -> {
			fournisseurRepository.delete(fournisseur);
			return ResponseEntity.noContent().<Void>build();
		}).orElse(ResponseEntity.notFound().build());
	}

}
