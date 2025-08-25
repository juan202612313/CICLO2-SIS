package pe.edu.upeu.repositorio

import pe.edu.upeu.modelo.Product
import org.springframework.data.jpa.repository.JpaRepository



interface ProductRepository : JpaRepository<Product, Long>