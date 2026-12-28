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

import model.Usuario;
import service.AgendaService;

@RestController
@RequestMapping("/personas")
public class AgendaController {
    private final AgendaService service;

    public AgendaController(AgendaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> obtenerPersonas() {
        return ResponseEntity.ok(service.obtenerPersonas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerPersona(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.obtenerPersona(id));
        }
        catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    
    @PostMapping
	public ResponseEntity<Usuario> crearPersona(@RequestBody Usuario usuario) {
        try {
            return ResponseEntity.ok(service.crearPersona(usuario));
        }
        catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
	
	@PutMapping
	public ResponseEntity<Usuario> actualizarPersona(@RequestBody Usuario usuario) {
        try {
            return ResponseEntity.ok(service.actualizarPersona(usuario));
        }
        catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarPersona(@PathVariable Long id) {
        try {
            service.eliminarPersona(id);

            return ResponseEntity.ok().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
	}
}