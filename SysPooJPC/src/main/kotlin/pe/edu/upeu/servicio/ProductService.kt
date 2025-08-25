package pe.edu.upeu.servicio

import pe.edu.upeu.modelo.Product
import org.springframework.stereotype.Service

import pe.edu.upeu.repositorio.ProductRepository

@Service
class ProductService(private val repo: ProductRepository) {

    fun listAll(): List<Product> = repo.findAll()

    fun save(product: Product): Product = repo.save(product)

    fun delete(id: Long) = repo.deleteById(id)
}