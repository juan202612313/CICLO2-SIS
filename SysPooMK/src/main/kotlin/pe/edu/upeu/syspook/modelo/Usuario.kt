package pe.edu.upeu.syspook.modelo

import lombok.Data

//@Entity
data class Usuario(
    /*@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id,*/
    var nombre: String,
    var dni: String
) {
    // Si necesitas un método toString() personalizado
    override fun toString(): String {
        return this.nombre
    }
}