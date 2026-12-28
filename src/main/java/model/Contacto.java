package model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Contactos")
public class Contacto extends DatosTelefono {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
    public Contacto() {
        setPrefijo("");
        setNumero("");
    }

    public Contacto(String Prefijo, String Numero) {
        setTelefono(Prefijo, Numero);
    }
    
    public Long getId() {
    	return id;
    }

    public void setId(Long id) {
    	this.id = id;
    }
}
