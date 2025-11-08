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

import ma.ensaf.dao.TagRepository;
import ma.ensaf.model.Tag;

@RestController
@RequestMapping("/api/tags")

public class TagRestController {
	@Autowired
	private TagRepository tagRepository;

	@GetMapping
	public List<Tag> getAllTags() {
		return tagRepository.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Tag> getTagById(@PathVariable Long id) {
		return tagRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Tag> createTag(@RequestBody Tag tag) {
		Tag savedTag = tagRepository.save(tag);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedTag);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Tag> updateTag(@PathVariable Long id, @RequestBody Tag tag) {
		return tagRepository.findById(id).map(existingTag -> {
			tag.setId(id);
			Tag updatedTag = tagRepository.save(tag);
			return ResponseEntity.ok(updatedTag);
		}).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTag(@PathVariable Long id) {
		return tagRepository.findById(id).map(tag -> {
			tagRepository.delete(tag);
			return ResponseEntity.noContent().<Void>build();
		}).orElse(ResponseEntity.notFound().build());
	}

}
