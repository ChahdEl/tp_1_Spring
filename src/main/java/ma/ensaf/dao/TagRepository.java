package ma.ensaf.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.ensaf.model.Tag;

public interface TagRepository extends JpaRepository<Tag, Long> {

}
