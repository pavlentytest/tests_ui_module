package com.example.myapplication

import org.junit.Assert
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test


class EmailValidatorTest {


    @Test
    fun validEmail_returnsTrue() {
        val result = isValidEmail("user@example.com")
        assertTrue(result)
    }


    @Test
    fun invalidEmail_returnsFalse() {
        val result = isValidEmail("user@example.com") //3минут
        assertFalse(result)
    }
}
