package com.studiopocket.core.video

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FrameBlendStateTest {

    @Test
    fun framePertamaDirenderTanpaCampuran() {
        val state = FrameBlendState()
        val frame = state.onTick(serial = 1)
        assertTrue(frame.newFrame)
        assertEquals(0, frame.writeBuffer)
        assertEquals(1f, frame.mix, 0f)
    }

    @Test
    fun tickDuplikatSebelumFrameKeduaTidakMencampur() {
        val state = FrameBlendState()
        state.onTick(serial = 1)
        val duplikat = state.onTick(serial = 1)
        assertFalse(duplikat.newFrame)
        assertEquals(1f, duplikat.mix, 0f)
        assertEquals(duplikat.currentBuffer, duplikat.previousBuffer)
    }

    @Test
    fun tickDuplikatSetelahDuaFrameMencampurDuaFrameTerakhir() {
        val state = FrameBlendState()
        val pertama = state.onTick(serial = 1)
        val kedua = state.onTick(serial = 2)
        assertTrue(kedua.newFrame)
        assertEquals(1 - pertama.currentBuffer, kedua.currentBuffer)
        assertEquals(pertama.currentBuffer, kedua.previousBuffer)

        val duplikat = state.onTick(serial = 2)
        assertFalse(duplikat.newFrame)
        assertEquals(0.5f, duplikat.mix, 0f)
        assertEquals(kedua.currentBuffer, duplikat.currentBuffer)
        assertEquals(kedua.previousBuffer, duplikat.previousBuffer)
    }

    @Test
    fun bufferBergantianSetiapFrameBaru() {
        val state = FrameBlendState()
        val a = state.onTick(1)
        val b = state.onTick(2)
        val c = state.onTick(3)
        assertEquals(0, a.writeBuffer)
        assertEquals(1, b.writeBuffer)
        assertEquals(0, c.writeBuffer)
    }

    @Test
    fun resetMengulangDariAwal() {
        val state = FrameBlendState()
        state.onTick(1)
        state.onTick(2)
        state.reset()
        val frame = state.onTick(3)
        assertTrue(frame.newFrame)
        assertEquals(0, frame.writeBuffer)
        assertEquals(1f, frame.mix, 0f)
    }
}
