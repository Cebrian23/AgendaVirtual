package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import model.UsuarioContacto;
import model.UsuarioContactoId;

public interface UsuarioContactoRepository
    extends JpaRepository<UsuarioContacto, UsuarioContactoId> {
    //
}
