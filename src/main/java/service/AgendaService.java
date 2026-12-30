package service;

import java.util.List;

import org.springframework.stereotype.Service;

import model.Usuario;
import repository.AgendaRepository;

@Service
public class AgendaService {
	private final AgendaRepository repository;
    private final UsuarioContactoService serviceUsuarioContacto;
	private final APIsNinja apiNinja;

	public AgendaService(AgendaRepository repository, UsuarioContactoService serviceUsuarioContacto, APIsNinja apiNinja) {
        this.repository = repository;
        this.serviceUsuarioContacto = serviceUsuarioContacto;
        this.apiNinja = apiNinja;
	}

	public List<Usuario> obtenerPersonas() {
	    return repository.findAll();
	}

    public Usuario obtenerPersona(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("No se encontró la persona con el ID proporcionado"));
    }

	public Usuario crearPersona(Usuario usuario) {
	    if (!apiNinja.validarEmail(usuario.getEmail())) {
		    throw new IllegalArgumentException("El correo electrónico no es válido");
	    }
        
	    if (usuario.getPrefijo() != "" && usuario.getNumero() != "" && !apiNinja.validarTelefono(usuario.getPrefijo(), usuario.getNumero())) {
	    	throw new IllegalArgumentException("El teléfono no es válido");
	    }

        if(!Validations.validarPassword(usuario.getPassword())) {
            throw new IllegalArgumentException("La contraseña no es válida");
        }

	    return repository.save(usuario);
	}

    public Usuario actualizarPersona(Usuario usuario) {
        if (!repository.existsById(usuario.getId())) {
            throw new IllegalArgumentException("No se encontró la persona con el ID proporcionado");
        }

        if (!apiNinja.validarEmail(usuario.getEmail())) {
            throw new IllegalArgumentException("El correo electrónico no es válido");
        }

        if (usuario.getPrefijo() != "" && usuario.getNumero() != "" && !apiNinja.validarTelefono(usuario.getPrefijo(), usuario.getNumero())) {
            throw new IllegalArgumentException("El teléfono no es válido");
        }

        if(!Validations.validarPassword(usuario.getPassword())) {
            throw new IllegalArgumentException("La contraseña no es válida");
        }

        return repository.save(usuario);
    }

    public void eliminarPersona(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("No se encontró la persona con el ID proporcionado");
        }

        serviceUsuarioContacto.eliminarContactosUsuarioByUsuario(id);

        repository.deleteById(id);
    }
}
