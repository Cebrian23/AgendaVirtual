package model;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class DatosTelefono {
	@Column(length = 5)
    private String prefijo;
	@Column(unique = true, length = 20)
    private String telefono;
    
    public void setTelefono(String Prefijo, String Telefono) {
        this.prefijo = Prefijo;
        this.telefono = Telefono;
    }
    
    public String getTelefono() {
    	return (prefijo + telefono);
    }
    
    public void setPrefijo(String Prefijo) {
    	this.prefijo = Prefijo;
    }
    
    public String getPrefijo() {
    	return prefijo;
    }
    
    public void setNumero(String Telefono) {
		this.telefono = Telefono;
    }
    
    public String getNumero() {
    	return telefono;
    }
}
