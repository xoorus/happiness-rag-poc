package com.demo.rag.happiness

import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import

@Import(TestcontainersConfiguration::class)
// Ce test vérifie seulement que l'application démarre : pas d'ingestion (qui appellera Ollama)
@SpringBootTest(properties = ["ingestion.on-startup=false"])
class HappinessApplicationTests {

	@Test
	fun contextLoads() {
	}

}
