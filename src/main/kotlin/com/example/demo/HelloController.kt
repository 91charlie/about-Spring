package com.example.demo
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ResponseBody


@Controller
class HelloController {

    @GetMapping("/hello")
    @ResponseBody
    public fun hello(): String {
        return  "Hello Spring Boots"
    }
}

@Entity
class Question(
    @Id
    @GeneratedValue(GenerationType.IDENTITY)
    val id: Int? = null,
    @Column
    val contents: String
)