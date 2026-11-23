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
    public List<Usuario> obtenerPersonas() {
        return service.obtenerPersonas();
    }

    @GetMapping("/{id}")
    public Usuario obtenerPersona(@PathVariable Long id) {
        return service.obtenerPersona(id);
    }
    
    
    @PostMapping
	public Usuario crearPersona(@RequestBody Usuario usuario) {
    	return service.crearPersona(usuario);
    }
	
	@PutMapping
	public ResponseEntity<Usuario> actualizarPersona(@RequestBody Usuario usuario){
		return ResponseEntity.ok(service.actualizarPersona(usuario));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarPersona(@PathVariable Long id){
		service.eliminarPersona(id);
        return ResponseEntity.noContent().build();
	}
}