package model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("contactoId")
    private Contacto contacto;
    
    @Column(nullable = false, length = 200)
    private String alias;
    
    UsuarioContacto(){}
    
    UsuarioContacto(Usuario usuario, Contacto contacto){
    	this.id = new UsuarioContactoId(usuario.getId(), contacto.getId());
    	this.usuario = usuario;
    	this.contacto = contacto;
    	this.alias = "";
    }
    
    UsuarioContacto(Usuario usuario, Contacto contacto, String alias){
    	this.id = new UsuarioContactoId(usuario.getId(), contacto.getId());
    	this.usuario = usuario;
    	this.contacto = contacto;
    	this.alias = alias;
    }
}