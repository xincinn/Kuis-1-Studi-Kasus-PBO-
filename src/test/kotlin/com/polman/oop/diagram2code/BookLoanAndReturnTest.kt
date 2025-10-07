package com.polman.oop.diagram2code

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class BookLoanAndReturnTest {

    @Test
    fun `loan menurunkan stok hingga nol lalu gagal jika habis`() {
        val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
        val m2 = Member("M002", "Budi", MemberLevel.PLATINUM)
        val b = Book("B003", "Kotlin in Action", "Jemerov", 2017, totalCount = 2)


        assertTrue(b.loan(m1))
        assertEquals(1, b.available())


        assertTrue(b.loan(m2))
        assertEquals(0, b.available())


        assertFalse(b.loan(m1))
        assertEquals(0, b.available())
        assertFalse(b.inStock())
    }

    @Test
    fun `returnOne menambah stok jika belum penuh dan melempar exception jika over-capacity`() {
        val m = Member("M010", "Danu", MemberLevel.REGULAR)
        val b = Book("B010", "Refactoring", "Martin Fowler", 1999, totalCount = 1)


        assertTrue(b.loan(m))
        assertEquals(0, b.available())


        b.returnOne()
        assertEquals(1, b.available())


        val ex = assertThrows<IllegalArgumentException> {
            b.returnOne()
        }

        assertTrue(
            ex.message?.contains("sudah tersedia", ignoreCase = true) == true ||
                    ex.message?.contains("penuh", ignoreCase = true) == true ||
                    ex.message?.contains("over", ignoreCase = true) == true,
            "Pesan exception harus mengindikasikan stok penuh"
        )
    }

    @Test
    fun `siklus pinjam-kembali berulang menjaga invarian 0-totalCount`() {
        val m = Member("M020", "Eka", MemberLevel.GOLD)
        val b = Book("B020", "Clean Architecture", "Robert C. Martin", 2017, totalCount = 2)

        repeat(5) {

            if (b.inStock()) {
                assertTrue(b.loan(m))
            }


            if (b.available() < b.totalCount) {
                b.returnOne()
            }


            assertTrue(b.available() in 0..b.totalCount)
        }


        assertEquals(2, b.available())
    }
}
