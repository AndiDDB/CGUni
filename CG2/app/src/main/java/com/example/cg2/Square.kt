package com.example.cg2

import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import javax.microedition.khronos.opengles.GL10
import javax.microedition.khronos.opengles.GL11

class Square {
    private val mFVertexBuffer: FloatBuffer
    private val mColorBuffer: ByteBuffer
    private val mIndexBuffer: ByteBuffer

    init {
        // Assignment: Replace the first number in the vertices array with -2.0, instead of -1.0.
        val vertices = floatArrayOf(
            -2.0f, -1.0f,
            1.0f, -1.0f,
            -1.0f, 1.0f,
            1.0f, 1.0f
        )

        val maxColor = 255.toByte()
        // Assignment: Replace the color of the bouncy square with blue.
        val colors = byteArrayOf(
            0, 0, maxColor, maxColor,
            0, 0, maxColor, maxColor,
            0, 0, maxColor, maxColor,
            0, 0, maxColor, maxColor
        )

        val indices = byteArrayOf(
            0, 3, 1,
            0, 2, 3
        )

        val vbb = ByteBuffer.allocateDirect(vertices.size * 4)
        vbb.order(ByteOrder.nativeOrder())
        mFVertexBuffer = vbb.asFloatBuffer()
        mFVertexBuffer.put(vertices)
        mFVertexBuffer.position(0)

        mColorBuffer = ByteBuffer.allocateDirect(colors.size)
        mColorBuffer.put(colors)
        mColorBuffer.position(0)

        mIndexBuffer = ByteBuffer.allocateDirect(indices.size)
        mIndexBuffer.put(indices)
        mIndexBuffer.position(0)
    }

    fun draw(gl: GL10) {
        gl.glFrontFace(GL11.GL_CW)
        gl.glVertexPointer(2, GL11.GL_FLOAT, 0, mFVertexBuffer)
        gl.glColorPointer(4, GL11.GL_UNSIGNED_BYTE, 0, mColorBuffer)
        
        // Assignment: In the glDrawElements call, use GL_LINE_LOOP
        gl.glDrawElements(GL11.GL_LINE_LOOP, 6, GL11.GL_UNSIGNED_BYTE, mIndexBuffer)
        
        gl.glFrontFace(GL11.GL_CCW)
    }
}
