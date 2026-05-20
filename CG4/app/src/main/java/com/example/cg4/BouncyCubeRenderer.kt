package com.example.cg4

import android.opengl.GLSurfaceView
import android.opengl.GLU
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

class BouncyCubeRenderer : GLSurfaceView.Renderer {
    private val mCube = Cube()
    private var mAngle = 0f

    companion object {
        const val SS_SUNLIGHT = GL10.GL_LIGHT0
    }

    override fun onSurfaceCreated(gl: GL10, config: EGLConfig?) {
        gl.glDisable(GL10.GL_DITHER)
        gl.glHint(GL10.GL_PERSPECTIVE_CORRECTION_HINT, GL10.GL_FASTEST)
        gl.glClearColor(0f, 0f, 0f, 1f)
        gl.glEnable(GL10.GL_CULL_FACE)
        gl.glShadeModel(GL10.GL_SMOOTH)
        gl.glEnable(GL10.GL_DEPTH_TEST)

        gl.glDepthMask(false)
        initLighting(gl)
    }

    private fun initLighting(gl: GL10) {
        val green = floatArrayOf(0.0f, 1.0f, 0.0f, 1.0f)
        val red = floatArrayOf(1.0f, 0.0f, 0.0f, 1.0f)
        val blue = floatArrayOf(0.0f, 0.0f, 1.0f, 1.0f)
        val yellow = floatArrayOf(1.0f, 1.0f, 0.0f, 1.0f)
        val position = floatArrayOf(10.0f, 0.0f, 3.0f, 1.0f)

        // Light settings
        gl.glLightfv(SS_SUNLIGHT, GL10.GL_POSITION, makeFloatBuffer(position))
        gl.glLightfv(SS_SUNLIGHT, GL10.GL_DIFFUSE, makeFloatBuffer(green))
        gl.glLightfv(SS_SUNLIGHT, GL10.GL_SPECULAR, makeFloatBuffer(red))
        gl.glLightfv(SS_SUNLIGHT, GL10.GL_AMBIENT, makeFloatBuffer(blue))
        
        // Attenuation
        gl.glLightf(SS_SUNLIGHT, GL10.GL_LINEAR_ATTENUATION, 0.025f)

        // Material settings
        gl.glMaterialfv(GL10.GL_FRONT_AND_BACK, GL10.GL_DIFFUSE, makeFloatBuffer(green))
        gl.glMaterialfv(GL10.GL_FRONT_AND_BACK, GL10.GL_SPECULAR, makeFloatBuffer(red))
        gl.glMaterialf(GL10.GL_FRONT_AND_BACK, GL10.GL_SHININESS, 25f)
        gl.glMaterialfv(GL10.GL_FRONT_AND_BACK, GL10.GL_AMBIENT, makeFloatBuffer(blue))
        // gl.glMaterialfv(GL10.GL_FRONT_AND_BACK, GL10.GL_EMISSION, makeFloatBuffer(yellow))

        gl.glShadeModel(GL10.GL_SMOOTH)
        gl.glEnable(GL10.GL_LIGHTING)
        gl.glEnable(SS_SUNLIGHT)
        
        // World Ambient
        val worldAmbient = floatArrayOf(0.2f, 0.2f, 0.2f, 1.0f)
        gl.glLightModelfv(GL10.GL_LIGHT_MODEL_AMBIENT, makeFloatBuffer(worldAmbient))
    }

    override fun onSurfaceChanged(gl: GL10, width: Int, height: Int) {
        gl.glViewport(0, 0, width, height)
        val ratio = width.toFloat() / height
        gl.glMatrixMode(GL10.GL_PROJECTION)
        gl.glLoadIdentity()
        gl.glFrustumf(-ratio, ratio, -1f, 1f, 1f, 10f)
    }

    override fun onDrawFrame(gl: GL10) {
        gl.glClear(GL10.GL_COLOR_BUFFER_BIT or GL10.GL_DEPTH_BUFFER_BIT)
        gl.glMatrixMode(GL10.GL_MODELVIEW)
        gl.glLoadIdentity()
        GLU.gluLookAt(gl, 0f, 0f, 5f, 0f, 0f, 0f, 0f, 1f, 0f)

        gl.glRotatef(mAngle, 0f, 1f, 0f)
        gl.glRotatef(mAngle * 0.25f, 1f, 0f, 0f)

        mCube.draw(gl)

        mAngle += 1.2f
    }

    private fun makeFloatBuffer(array: FloatArray): FloatBuffer {
        val bb = ByteBuffer.allocateDirect(array.size * 4)
        bb.order(ByteOrder.nativeOrder())
        val fb = bb.asFloatBuffer()
        fb.put(array)
        fb.position(0)
        return fb
    }
}
