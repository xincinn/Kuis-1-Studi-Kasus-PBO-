package com.polman.oop.diagram2code

abstract class Person(
    val id: String,
    name: String
) {
    var name: String = name
        set(value) {
            val trimmed = value.trim()
            validateName(trimmed)
            field = trimmed
        }


    init {
        require(id.isNotBlank()) { "id tidak boleh kosong" }
        val trimmedName = name.trim()
        validateName(trimmedName)
        this.name = trimmedName
    }

    protected fun validateName(n: String) {
        val trimmed = n.trim()
        require(trimmed.isNotBlank()) { "name cannot be blank" }
        require(trimmed.length in 2..100) { "name must have length between 2 and 100 characters" }
    }


    abstract fun showInfo(): String

    abstract fun calculateFee(daysLate: Int): Double
}