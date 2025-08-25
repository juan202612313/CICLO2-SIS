package pe.edu.upeu.syspook

import javafx.application.Application
import javafx.fxml.FXMLLoader
import javafx.scene.Parent
import javafx.scene.Scene
import javafx.stage.Stage
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.builder.SpringApplicationBuilder
import org.springframework.context.ConfigurableApplicationContext


@SpringBootApplication
class SysPooMkApplication : Application() { // 1. SysPooKApplication debe heredar de Application

	private lateinit var configurableApplicationContext: ConfigurableApplicationContext

	// 2. Override del método init() para inicializar el contexto de Spring
	override fun init() {
		configurableApplicationContext = SpringApplicationBuilder(SysPooMkApplication::class.java)
			.run(*parameters.raw.toTypedArray())
	}

	// 3. Override del método start() para mostrar la ventana de JavaFX
	override fun start(stage: Stage) {
		val loader = FXMLLoader(javaClass.getResource("/fxml/maingui.fxml"))
		loader.setControllerFactory { configurableApplicationContext.getBean(it) }
		val root: Parent = loader.load()

		stage.scene = Scene(root)
		stage.title = "Demo FXML + Kotlin"
		stage.show()
	}

	// 4. Override del método stop() para cerrar el contexto de Spring
	override fun stop() {
		configurableApplicationContext.close()
	}
}

fun main(args: Array<String>) {
	Application.launch(SysPooMkApplication::class.java, *args) // 5. Lanzar solo la aplicación JavaFX
}
