package org.example.compilerpluginskotlininspection.spring

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
open class ExplicitOpenConfiguration {

    @Bean
    open fun greetingMessage(): String {
        return "Hello, World!"
    }

    @Bean
    open fun appName(): String {
        return "CompilerPluginsDemo"
    }
}
