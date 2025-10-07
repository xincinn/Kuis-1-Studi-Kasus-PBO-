package com.polman.oop.diagram2code

import com.polman.oop.diagram2code.*


fun main() {
    println("=== TEMPLATE OOP: Uji Manual ===")

    val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
    val m2 = Member("M002", "Budi", MemberLevel.PLATINUM)
    val lib = Librarian("L001", "Sari", "LIB-777")

    println(m1.showInfo())
    println(m2.showInfo())
    println(lib.showInfo())


    m1.name = "Ani Putri "
    println("Nama m1: '${m1.name}'")


    println("Fee REGULAR (3 hari): ${m1.calculateFee(3)}")
    println("Fee PLATINUM (3 hari): ${m2.calculateFee(3)}")
    println("Fee Librarian (3 hari): ${lib.calculateFee(3)}")


    val b1 = Book("B001", "Clean Code", "Robert C. Martin", 2008, 2)
    println(b1.info())
    println("inStock(m1) = ${b1.loan(m1)} -> stok=${b1.available()}")
    println("inStock(m2) = ${b1.loan(m2)} -> stok=${b1.available()}")
    println("inStock(lagi) (habis) = ${b1.loan(m1)} -> stok=${b1.available()}")


    println("Setelah returnOne -> stok=${b1.available()}")
    try {
        b1.returnOne()
        b1.returnOne() // Jika stok penuh, harus lempar exception
        b1.returnOne() // Over-capacity -> exception
    } catch (e: IllegalArgumentException) {
        println("OK: exception over-capacity -> ${e.message}")
        }
}