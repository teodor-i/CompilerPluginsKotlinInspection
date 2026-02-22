package org.example.compilerpluginskotlininspection.spring

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication

@SpringBootApplication
open class ExplicitOpenApplication {
    fun main(args: Array<String>) {
        SpringApplication.run(ExplicitOpenApplication::class.java, *args)
    }
}
