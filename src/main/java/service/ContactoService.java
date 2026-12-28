package service;

import java.util.List;

import org.springframework.stereotype.Service;

import model.Contacto;
import repository.ContactoRepository;

@Service
public class ContactoService {
	private final ContactoRepository repository;
	private final APIsNinja apiNinja;
	
	public ContactoService(ContactoRepository repository, APIsNinja apiNinja) {
		this.repository = repository;
		this.apiNinja = apiNinja;
	}
	
	public List<Contacto> obtenerContactos() {
		return repository.findAll();
	}

    public Contacto obtenerContacto(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("No se encontró el contacto con el ID proporcionado"));
    }

	public Contacto crearContacto(Contacto contacto) {
		if (contacto.getPrefijo() != "" && contacto.getNumero() != "" && !apiNinja.validarTelefono(contacto.getPrefijo(), contacto.getNumero())) {
			throw new IllegalArgumentException("El teléfono no es válido");
		}

		return repository.save(contacto);
	}

    public Contacto actualizarContacto(Contacto contacto) {
        if (!repository.existsById(contacto.getId())) {
            throw new IllegalArgumentException("No se encontró el contacto con el ID proporcionado");
        }

        if (contacto.getPrefijo() != "" && contacto.getNumero() != "" && !apiNinja.validarTelefono(contacto.getPrefijo(), contacto.getNumero())) {
            throw new IllegalArgumentException("El teléfono no es válido");
        }

        return repository.save(contacto);
    }

    public void eliminarContacto(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("No se encontró el contacto con el ID proporcionado");
        }

        repository.deleteById(id);
    }
}
