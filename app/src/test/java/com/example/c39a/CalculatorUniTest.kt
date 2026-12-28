package com.example.c39a

import junit.framework.TestCase.assertEquals
import org.junit.Test

class CalculatorUnitTest {

    @Test
    fun addTest(){
        //GIVEN ... WHEN ... THEN ...

        val calculator = Calculator()

        val result = calculator.add(5,5)

        assertEquals(7,result)
    }


}