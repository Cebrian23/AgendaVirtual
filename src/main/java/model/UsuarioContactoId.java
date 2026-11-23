package model;

import java.io.Serializable;

import jakarta.persistence.Embeddable;

@Embeddable
public class UsuarioContactoId implements Serializable {
    private Long usuarioId;
    private Long contactoId;
    
    UsuarioContactoId() {}

    public UsuarioContactoId(Long usuarioId, Long contactoId) {
		this.usuarioId = usuarioId;
		this.contactoId = contactoId;
	}
    
    public Long getUsuarioId() {
    	return usuarioId;
    }
    
    public Long getContactoId() {
    	return contactoId;
    }
}