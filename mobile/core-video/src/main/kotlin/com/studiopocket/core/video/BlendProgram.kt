package com.studiopocket.core.video

import android.opengl.GLES30
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * Quad penuh yang mencampur dua tekstur 2D (frame asli sebelumnya dan terakhir)
 * untuk keluaran 60 fps dari sumber 30 fps. Dipakai hanya saat mode Blend 60 aktif.
 */
class BlendProgram {
    private var program = 0
    private var aPosition = 0
    private var aTexCoord = 0
    private var uPrev = 0
    private var uCur = 0
    private var uMix = 0

    private val vertices = ByteBuffer.allocateDirect(16 * 4)
        .order(ByteOrder.nativeOrder())
        .asFloatBuffer()
        .apply {
            // x, y, u, v
            put(
                floatArrayOf(
                    -1f, -1f, 0f, 0f,
                    1f, -1f, 1f, 0f,
                    -1f, 1f, 0f, 1f,
                    1f, 1f, 1f, 1f,
                ),
            )
            position(0)
        }

    init {
        val vs = """
            #version 300 es
            in vec2 aPosition;
            in vec2 aTexCoord;
            out vec2 vTexCoord;
            void main() {
                gl_Position = vec4(aPosition, 0.0, 1.0);
                vTexCoord = aTexCoord;
            }
        """.trimIndent()
        val fs = """
            #version 300 es
            precision mediump float;
            in vec2 vTexCoord;
            uniform sampler2D uPrev;
            uniform sampler2D uCur;
            uniform float uMix;
            out vec4 fragColor;
            void main() {
                vec4 a = texture(uPrev, vTexCoord);
                vec4 b = texture(uCur, vTexCoord);
                fragColor = mix(a, b, uMix);
            }
        """.trimIndent()
        program = GlShader.createProgram(vs, fs)
        aPosition = GLES30.glGetAttribLocation(program, "aPosition")
        aTexCoord = GLES30.glGetAttribLocation(program, "aTexCoord")
        uPrev = GLES30.glGetUniformLocation(program, "uPrev")
        uCur = GLES30.glGetUniformLocation(program, "uCur")
        uMix = GLES30.glGetUniformLocation(program, "uMix")
    }

    fun draw(previousTextureId: Int, currentTextureId: Int, mix: Float) {
        GLES30.glUseProgram(program)

        vertices.position(0)
        GLES30.glEnableVertexAttribArray(aPosition)
        GLES30.glVertexAttribPointer(aPosition, 2, GLES30.GL_FLOAT, false, 16, vertices)
        vertices.position(2)
        GLES30.glEnableVertexAttribArray(aTexCoord)
        GLES30.glVertexAttribPointer(aTexCoord, 2, GLES30.GL_FLOAT, false, 16, vertices)

        GLES30.glActiveTexture(GLES30.GL_TEXTURE0)
        GLES30.glBindTexture(GLES30.GL_TEXTURE_2D, previousTextureId)
        GLES30.glUniform1i(uPrev, 0)
        GLES30.glActiveTexture(GLES30.GL_TEXTURE1)
        GLES30.glBindTexture(GLES30.GL_TEXTURE_2D, currentTextureId)
        GLES30.glUniform1i(uCur, 1)
        GLES30.glUniform1f(uMix, mix.coerceIn(0f, 1f))

        GLES30.glDrawArrays(GLES30.GL_TRIANGLE_STRIP, 0, 4)

        GLES30.glDisableVertexAttribArray(aPosition)
        GLES30.glDisableVertexAttribArray(aTexCoord)
        GLES30.glActiveTexture(GLES30.GL_TEXTURE0)
        GLES30.glBindTexture(GLES30.GL_TEXTURE_2D, 0)
        GLES30.glActiveTexture(GLES30.GL_TEXTURE1)
        GLES30.glBindTexture(GLES30.GL_TEXTURE_2D, 0)
        GLES30.glActiveTexture(GLES30.GL_TEXTURE0)
        GLES30.glUseProgram(0)
    }

    fun release() {
        if (program != 0) {
            GLES30.glDeleteProgram(program)
            program = 0
        }
    }
}
