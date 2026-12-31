package com.example.spotify_activity

import junit.framework.TestCase.assertEquals
import org.junit.Test

class CalculatorUnitTest {
    @Test
    fun addTest(){
        // GIVEN calculator class
        // WHEN adding two numbers
        // THEN the result should be the sum of the two numbers
    val calcualtor= Calculator()
        //WHEN
        val result = calcualtor.add(5,3)
        //THEN
        assertEquals(8,result)
    }
}