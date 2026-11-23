package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Usuario;

public interface AgendaRepository 
	extends JpaRepository<Usuario, Long> {
	//
}
