package model;

import java.io.Serializable;

import jakarta.persistence.Embeddable;

@Embeddable
public class UsuarioContactoId implements Serializable {
    private Long usuarioId;
    private Long contactoId;
    
    public UsuarioContactoId() {}

    public UsuarioContactoId(Long usuarioId, Long contactoId) {
		this.usuarioId = usuarioId;
		this.contactoId = contactoId;
	}
    
    public Long getUsuarioId() {
    	return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
    	this.usuarioId = usuarioId;
    }
    
    public Long getContactoId() {
    	return contactoId;
    }

    public void setContactoId(Long contactoId) {
    	this.contactoId = contactoId;
    }

    @Override
    public boolean equals(Object object) {
    	if (this == object) {
    		return true;
    	}

    	if (!(object instanceof UsuarioContactoId)) {
    		return false;
    	}

    	UsuarioContactoId aux = (UsuarioContactoId) object;

    	return java.util.Objects.equals(usuarioId, aux.usuarioId)
    		&& java.util.Objects.equals(contactoId, aux.contactoId);
    }

    @Override
    public int hashCode() {
    	return java.util.Objects.hash(usuarioId, contactoId);
    }
}