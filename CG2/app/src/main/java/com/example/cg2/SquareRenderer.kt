package com.example.cg2

import android.opengl.GLSurfaceView
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10
import kotlin.math.sin

class SquareRenderer : GLSurfaceView.Renderer {
    private val mSquare = Square()
    private var mTransY = 0f

    override fun onDrawFrame(gl: GL10) {
        gl.glClear(GL10.GL_COLOR_BUFFER_BIT or GL10.GL_DEPTH_BUFFER_BIT)
        
        gl.glMatrixMode(GL10.GL_MODELVIEW)
        gl.glLoadIdentity()
        
        gl.glTranslatef(0.0f, sin(mTransY.toDouble()).toFloat(), -3.0f)
        
        // Assignment: Increase the value of mTransY with increments of 0.3.
        mTransY += 0.3f
        
        gl.glEnableClientState(GL10.GL_VERTEX_ARRAY)
        gl.glEnableClientState(GL10.GL_COLOR_ARRAY)
        
        mSquare.draw(gl)
    }

    override fun onSurfaceChanged(gl: GL10, width: Int, height: Int) {
        gl.glViewport(0, 0, width, height)
        
        val ratio = width.toFloat() / height
        gl.glMatrixMode(GL10.GL_PROJECTION)
        gl.glLoadIdentity()
        gl.glFrustumf(-ratio, ratio, -1f, 1f, 1f, 10f)
    }

    override fun onSurfaceCreated(gl: GL10, config: EGLConfig) {
        // Assignment: Leave the dithering enabled.
        // The instructions said gl.glDisable(GL10.GL_DITHER), 
        // but the assignment says "Leave it enabled". So we do nothing or gl.glEnable.
        gl.glEnable(GL10.GL_DITHER)
        
        gl.glHint(GL10.GL_PERSPECTIVE_CORRECTION_HINT, GL10.GL_FASTEST)
        
        // Assignment: Change the color (and alpha value) of the background.
        // Let's set it to a dark blue: (0.1, 0.1, 0.3, 1.0)
        gl.glClearColor(0.1f, 0.1f, 0.3f, 1.0f)
        
        gl.glEnable(GL10.GL_CULL_FACE)
        gl.glShadeModel(GL10.GL_SMOOTH)
        gl.glEnable(GL10.GL_DEPTH_TEST)
    }
}
