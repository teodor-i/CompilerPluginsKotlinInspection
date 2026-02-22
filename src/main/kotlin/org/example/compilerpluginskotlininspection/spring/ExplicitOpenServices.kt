package org.example.compilerpluginskotlininspection.spring

import org.springframework.stereotype.Component
import org.springframework.stereotype.Controller
import org.springframework.stereotype.Service
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ResponseBody

@Service
open class CustomerService {
    open fun findAll(): List<String> {
        return listOf("Alice", "Bob")
    }
}

@Component
open class NotificationSender {
    open fun send(message: String) {
        println("Sending: $message")
    }
}

@Controller
open class HomeController {
    @GetMapping("/")
    @ResponseBody
    open fun home(): String {
        return "Welcome!"
    }
}
