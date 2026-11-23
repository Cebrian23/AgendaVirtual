package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Contacto;

public interface ContactoRepository
	extends JpaRepository<Contacto, Long> {
	//
}
