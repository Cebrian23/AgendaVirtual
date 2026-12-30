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
import model.Usuario;
import model.UsuarioContacto;
import model.UsuarioContactoId;
import service.UsuarioContactoService;

@RestController
@RequestMapping("/persona_contacto")
public class UsuarioContactoController {
    private final UsuarioContactoService service;
	
	public UsuarioContactoController(UsuarioContactoService service) {
		this.service = service;
	}

    @GetMapping
	public ResponseEntity<List<UsuarioContacto>> obtenerContactosUsuarios() {
		return ResponseEntity.ok(service.obtenerContactosUsuarios());
	}

    @GetMapping("/{id}")
    public ResponseEntity<List<UsuarioContacto>> obtenerContactosUsuario(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.obtenerContactosUsuario(id));
        }
        catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
	public ResponseEntity<UsuarioContacto> crearContactoUsuario(@RequestBody Usuario usuario, @RequestBody Contacto contacto) {
		try {
			return ResponseEntity.ok(service.crearContactoUsuario(usuario, contacto));
		}
		catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().build();
		}
	}
	
	@PutMapping
	public ResponseEntity<UsuarioContacto> actualizarContactoUsuario(@RequestBody UsuarioContacto contacto) {
        try {
            return ResponseEntity.ok(service.actualizarContactoUsuario(contacto));
        }
        catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarContactoUsuario(@PathVariable UsuarioContactoId id) {
        try {
            service.eliminarContactoUsuario(id);
        
            return ResponseEntity.ok().build();
        }
        catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
	}
}
