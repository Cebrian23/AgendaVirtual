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
	public List<Contacto> obtenerContactos() {
		return service.obtenerContactos();
	}

    @GetMapping("/{id}")
    public Contacto obtenerContacto(@PathVariable Long id) {
        return service.obtenerContacto(id);
    }
	
	@PostMapping
	public Contacto crearContacto(@RequestBody Contacto contacto) {
		return service.crearContacto(contacto);
	}
	
	@PutMapping
	public ResponseEntity<Contacto> actualizarContacto(@RequestBody Contacto contacto){
		return ResponseEntity.ok(service.actualizarContacto(contacto));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarContacto(@PathVariable Long id){
		service.eliminarContacto(id);
        return ResponseEntity.noContent().build();
	}
}
