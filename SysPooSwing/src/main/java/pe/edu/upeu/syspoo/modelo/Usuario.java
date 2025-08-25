package pe.edu.upeu.syspoo.modelo;


/*import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;*/
import lombok.Data;

@Data
//@Entity
public class Usuario {
    /*@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    public Long id;*/
    public String nombre;
    public String dni;
    @Override
    public String toString() { return nombre; }
    // Getters y setters
}