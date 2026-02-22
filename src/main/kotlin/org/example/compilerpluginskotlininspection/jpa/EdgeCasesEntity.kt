package org.example.compilerpluginskotlininspection.jpa

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

/**
 * Edge cases that should NOT trigger the "Add Kotlin JPA compiler plugin" fix.
 */

// Case 1: Primary constructor — should NOT trigger the fix (doesn't make code more bulky)
@Entity
class ProductEntity() {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    var id: Long? = null

    var name: String? = null
}

// Case 2: Constructor with body containing code — should NOT trigger this fix
@Entity
class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    var id: Long? = null

    var name: String? = null
    var normalizedName: String? = null

    constructor() {
        normalizedName = name?.lowercase()
    }

    constructor(name: String) {
        this.name = name
        this.normalizedName = name.lowercase()
    }
}
