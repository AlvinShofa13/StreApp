package com.studiopocket.core.video

/**
 * Penentu frame keluaran untuk mode Blend 60.
 *
 * Saat sumber hanya mengirim 30 fps, tick keluaran 60 fps yang tidak mendapat frame baru
 * memakai campuran 50:50 antara dua frame asli terakhir. Ini bukan interpolasi gerak;
 * hanya mengurangi patahan langkah (dengan konsekuensi bayangan ganda).
 *
 * Murni (tanpa Android) agar bisa diuji JUnit.
 */
internal class FrameBlendState {

    data class Frame(
        /** true bila tick ini menerima frame sumber baru dan harus merender ulang komposisi. */
        val newFrame: Boolean,
        /** Buffer tujuan render komposisi; -1 bila tidak perlu render. */
        val writeBuffer: Int,
        /** Buffer berisi frame asli terakhir. */
        val currentBuffer: Int,
        /** Buffer berisi frame asli sebelumnya; sama dengan current bila belum ada. */
        val previousBuffer: Int,
        /** Bobot buffer terakhir pada campuran; 1.0 berarti frame asli saja. */
        val mix: Float,
    )

    private var lastSerial = Long.MIN_VALUE
    private var currentBuffer = 0
    private var previousBuffer = 1
    private var frameCount = 0

    fun reset() {
        lastSerial = Long.MIN_VALUE
        currentBuffer = 0
        previousBuffer = 1
        frameCount = 0
    }

    fun onTick(serial: Long): Frame {
        if (serial != lastSerial) {
            lastSerial = serial
            val adaSebelumnya = frameCount > 0
            val tulis = if (adaSebelumnya) 1 - currentBuffer else currentBuffer
            previousBuffer = currentBuffer
            currentBuffer = tulis
            frameCount++
            return Frame(
                newFrame = true,
                writeBuffer = tulis,
                currentBuffer = currentBuffer,
                previousBuffer = if (adaSebelumnya) previousBuffer else currentBuffer,
                mix = 1f,
            )
        }
        val adaDuaFrame = frameCount >= 2
        return Frame(
            newFrame = false,
            writeBuffer = -1,
            currentBuffer = currentBuffer,
            previousBuffer = if (adaDuaFrame) previousBuffer else currentBuffer,
            mix = if (adaDuaFrame) 0.5f else 1f,
        )
    }
}
