package controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import model.Contacto;
import service.ContactoService;

@RestController
@RequestMapping("/contactos")
public class ContactoController {
	private final ContactoService service;
	
	public ContactoController(ContactoService service) {
		this.service = service;
	}
	
	@GetMapping
	public ResponseEntity<List<Contacto>> obtenerContactos() {
		return ResponseEntity.ok(service.obtenerContactos());
	}

    @GetMapping("/{id}")
    public ResponseEntity<Contacto> obtenerContacto(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.obtenerContacto(id));
        }
        catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
	
	@PostMapping
	public ResponseEntity<Contacto> crearContacto(@RequestBody Contacto contacto) {
		try {
			return ResponseEntity.ok(service.crearContacto(contacto));
		}
		catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().build();
		}
	}
	
	@PutMapping
	public ResponseEntity<Contacto> actualizarContacto(@RequestBody Contacto contacto) {
        try {
            return ResponseEntity.ok(service.actualizarContacto(contacto));
        }
        catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarContacto(@PathVariable Long id) {
        try {
            service.eliminarContacto(id);
        
            return ResponseEntity.ok().build();
        }
        catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
	}
}
