package org.example.compilerpluginskotlininspection.jpa

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "orders")
class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    var id: Long? = null

    var product: String? = null
    var quantity: Int = 0

    // Empty constructor with empty braces — should also trigger the fix
    constructor() {}

    constructor(product: String, quantity: Int) {
        this.product = product
        this.quantity = quantity
    }
}
