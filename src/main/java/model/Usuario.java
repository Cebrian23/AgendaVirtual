package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Usuarios")
public class Usuario extends DatosTelefono {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	@Column(nullable = false, length = 100)
	private String nombre;
	@Column(length = 150)
	private String apellidos;
	@Column(nullable = false, unique = true, length = 150)
    private String email;
	@Column(nullable = false, length = 150)
    private String password;
    
    public Usuario() {
    	setNombre("");
    	setApellidos("");
    	setPrefijo("");
    	setNumero("");
    	this.email = "";
    	this.password = "";
    }

    public Usuario(String Nombre, String Apellidos,
    		String Email, String Password) {
    	setNombre(Nombre);
    	setApellidos(Apellidos);
    	setPrefijo("");
    	setNumero("");
    	this.email = Email;
    	this.password = Password;
    }
    
    public Usuario(String Nombre, String Apellidos,
    		String Prefijo, String Telefono,
    		String Email, String Password) {
        setNombre(Nombre);
    	setApellidos(Apellidos);
    	setTelefono(Prefijo, Telefono);
    	setEmail(Email);
    	this.password = Password;
    }
    
    public void setNombre(String Nombre) {
    	this.nombre = Nombre;
    }
    
    public String getNombre() {
    	return nombre;
    }
    
    public void setApellidos(String Apellidos) {
    	this.apellidos = Apellidos;
    }
    
    public String getApellidos() {
    	return apellidos;
    }
    
    public void setEmail(String Email) {
        this.email = Email;
    }
    
    public String getEmail() {
    	return email;
    }
    
    public void setPassword(String Password) {
    	this.password = Password;
    }
    
    public String getPassword() {
    	return password;
    }
    
    public Long getId() {
    	return id;
    }

    public void setId(Long id) {
    	this.id = id;
    }
}
