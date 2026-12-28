package model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "UsuarioContacto")
public class UsuarioContacto {
    @EmbeddedId
    private UsuarioContactoId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("usuarioId")
    @JoinColumn(name = "usuarioId", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("contactoId")
    @JoinColumn(name = "contactoId", nullable = false)
    private Contacto contacto;
    
    @Column(nullable = false, length = 200)
    private String alias;
    
    public UsuarioContacto() {
    	this.alias = "";
    }
    
    public UsuarioContacto(Usuario usuario, Contacto contacto) {
    	this.id = new UsuarioContactoId(usuario.getId(), contacto.getId());
    	this.usuario = usuario;
    	this.contacto = contacto;
    	this.alias = "";
    }
    
    public UsuarioContacto(Usuario usuario, Contacto contacto, String alias) {
    	this.id = new UsuarioContactoId(usuario.getId(), contacto.getId());
    	this.usuario = usuario;
    	this.contacto = contacto;
    	this.alias = alias;
    }

    public Usuario getUsuario() {
    	return usuario;
    }

    public void setUsuario(Usuario usuario) {
    	this.usuario = usuario;
    }

    public Contacto getContacto() {
    	return contacto;
    }

    public void setContacto(Contacto contacto) {
    	this.contacto = contacto;
    }

    public String getAlias() {
    	return alias;
    }

    public void setAlias(String alias) {
    	this.alias = alias;
    }

    public UsuarioContactoId getId() {
    	return id;
    }

    public void setId(UsuarioContactoId id) {
    	this.id = id;
    }
}