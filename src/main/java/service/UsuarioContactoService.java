package service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import model.Contacto;
import model.Usuario;
import model.UsuarioContacto;
import model.UsuarioContactoId;
import repository.UsuarioContactoRepository;

@Service
public class UsuarioContactoService {
	private final UsuarioContactoRepository repository;

    public UsuarioContactoService(UsuarioContactoRepository repository) {
        this.repository = repository;
	}

    public List<UsuarioContacto> obtenerContactosUsuarios() {
        return repository.findAll();
    }

    public List<UsuarioContacto> obtenerContactosUsuario(Long id) {
        List<UsuarioContacto> repository_aux = repository.findAll();

        List <UsuarioContacto> dataUsuario = new ArrayList<UsuarioContacto>();

        for (UsuarioContacto data : repository_aux) {
            if(data.getUsuario().getId() == id) {
                dataUsuario.add(data);
            }
        }

        return dataUsuario;
    }

    public UsuarioContacto obteneContactoUsuario(UsuarioContactoId id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("No se encontró la relación con el ID proporcionado"));
    }

    public UsuarioContacto crearContactoUsuario(Usuario usuario, Contacto contacto) {
        UsuarioContacto usuarioContacto = new UsuarioContacto(usuario, contacto);

        return repository.save(usuarioContacto);
    }

    public UsuarioContacto actualizarContactoUsuario(UsuarioContacto usuarioContacto) {
        if (!repository.existsById(usuarioContacto.getId())) {
            throw new IllegalArgumentException("No se encontró la relación con el ID proporcionado");
        }
        
        return repository.save(usuarioContacto);
    }

    public void eliminarContactoUsuario(UsuarioContactoId id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("No se encontró la relación con el ID proporcionado");
        }

        repository.deleteById(id);
    }

    public void eliminarContactosUsuarioByUsuario(Long id) {
        List<UsuarioContacto> repositoryAux = repository.findAll();

        for(UsuarioContacto contacto : repositoryAux) {
            if(contacto.getUsuario().getId() == id) {
                eliminarContactoUsuario(contacto.getId());
            }
        }
    }
}
