package com.polman.oop.diagram2code

class Book(
    val id: String,
    val title: String,
    val author: String,
    val year: Int,
    val totalCount: Int
) : Loanable {

    private var availableCount: Int = totalCount

    init {
        require(id.isNotBlank()) { "Book.id tidak boleh kosong" }
        require(title.isNotBlank()) { "Book.title tidak boleh kosong" }
        require(author.isNotBlank()) { "Book.author tidak boleh kosong" }
        require(year in 1400..2100) { "Book.year harus di antara 1400 dan 2100" }
        require(totalCount >= 0) { "Book.totalCount tidak boleh negatif" }

        availableCount = totalCount
    }

    fun inStock(): Boolean {
        return availableCount > 0
    }

    override fun loan(to: Member): Boolean {

        return if (inStock()) {
            availableCount--
            true
        } else {
            false
        }
    }

    fun returnOne() {
        if (availableCount >= totalCount) {
            throw IllegalArgumentException("Stok sudah penuh, tidak bisa menambah lagi!")
        }
        availableCount++
    }

    fun available(): Int {

        return availableCount
    }

    fun info(): String {
       
        return "Book[id=$id, title=$title, author=$author, year=$year, stock=$availableCount/$totalCount]"
        }
}
