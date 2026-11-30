package model;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class DatosTelefono {
	@Column(length = 5)
    private String prefijo;
	@Column(unique = true, length = 20)
    private String numero;
    
    public void setTelefono(String Prefijo, String Numero) {
        this.prefijo = Prefijo;
        this.numero = Numero;
    }
    
    public String getTelefono() {
    	return (this.prefijo + this.numero);
    }
    
    public void setPrefijo(String Prefijo) {
    	this.prefijo = Prefijo;
    }
    
    public String getPrefijo() {
    	return prefijo;
    }
    
    public void setNumero(String Numero) {
		this.numero = Numero;
    }
    
    public String getNumero() {
    	return numero;
    }
}
