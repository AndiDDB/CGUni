package com.example.cg3

import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import javax.microedition.khronos.opengles.GL10

class Cube {
    private val vertices = floatArrayOf(
        -1.0f,  1.0f,  1.0f,
         1.0f,  1.0f,  1.0f,
         1.0f, -1.0f,  1.0f,
        -1.0f, -1.0f,  1.0f,
        -1.0f,  1.0f, -1.0f,
         1.0f,  1.0f, -1.0f,
         1.0f, -1.0f, -1.0f,
        -1.0f, -1.0f, -1.0f
    )

    private val colors = byteArrayOf(
        0, 0, 0, 255.toByte(),
        255.toByte(), 0, 0, 255.toByte(),
        255.toByte(), 255.toByte(), 0, 255.toByte(),
        0, 255.toByte(), 0, 255.toByte(),
        0, 0, 255.toByte(), 255.toByte(),
        255.toByte(), 0, 255.toByte(), 255.toByte(),
        255.toByte(), 255.toByte(), 255.toByte(), 255.toByte(),
        0, 255.toByte(), 255.toByte(), 255.toByte()
    )

    private val tFan1 = byteArrayOf(
        1, 0, 3,
        1, 3, 2,
        1, 2, 6,
        1, 6, 5,
        1, 5, 4,
        1, 4, 0
    )

    private val tFan2 = byteArrayOf(
        7, 4, 5,
        7, 5, 6,
        7, 6, 2,
        7, 2, 3,
        7, 3, 0,
        7, 0, 4
    )

    private val mFVertexBuffer: FloatBuffer
    private val mColorBuffer: ByteBuffer
    private val mTFan1: ByteBuffer
    private val mTFan2: ByteBuffer

    init {
        val vbb = ByteBuffer.allocateDirect(vertices.size * 4)
        vbb.order(ByteOrder.nativeOrder())
        mFVertexBuffer = vbb.asFloatBuffer()
        mFVertexBuffer.put(vertices)
        mFVertexBuffer.position(0)

        mColorBuffer = ByteBuffer.allocateDirect(colors.size)
        mColorBuffer.put(colors)
        mColorBuffer.position(0)

        mTFan1 = ByteBuffer.allocateDirect(tFan1.size)
        mTFan1.put(tFan1)
        mTFan1.position(0)

        mTFan2 = ByteBuffer.allocateDirect(tFan2.size)
        mTFan2.put(tFan2)
        mTFan2.position(0)
    }

    fun draw(gl: GL10) {
        gl.glFrontFace(GL10.GL_CW)
        gl.glVertexPointer(3, GL10.GL_FLOAT, 0, mFVertexBuffer)
        gl.glColorPointer(4, GL10.GL_UNSIGNED_BYTE, 0, mColorBuffer)
        
        gl.glDrawElements(GL10.GL_TRIANGLE_FAN, 6 * 3, GL10.GL_UNSIGNED_BYTE, mTFan1)
        gl.glDrawElements(GL10.GL_TRIANGLE_FAN, 6 * 3, GL10.GL_UNSIGNED_BYTE, mTFan2)
    }
}
