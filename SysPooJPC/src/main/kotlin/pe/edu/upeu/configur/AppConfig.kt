package pe.edu.upeu.configur

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.domain.EntityScan
import org.springframework.data.jpa.repository.config.EnableJpaRepositories

@SpringBootApplication(scanBasePackages = ["pe.edu.upeu"])
@EnableJpaRepositories(basePackages = ["pe.edu.upeu.repositorio"])
@EntityScan(basePackages = ["pe.edu.upeu.modelo"])
open class AppConfig