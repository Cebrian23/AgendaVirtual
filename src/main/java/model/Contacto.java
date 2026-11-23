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
	
    Contacto(){
        setPrefijo("");
        setNumero("");
    }

    Contacto(String Prefijo, String Telefono) {
        setTelefono(Prefijo, Telefono);
    }
    
    public Long getId() {
    	return id;
    }
}
