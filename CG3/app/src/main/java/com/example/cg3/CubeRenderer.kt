package com.example.cg3

import android.opengl.GLSurfaceView
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

class CubeRenderer : GLSurfaceView.Renderer {
    private val mCube = Cube()
    private var mAngle = 0f
    private var mTransY = 0f

    override fun onSurfaceCreated(gl: GL10, config: EGLConfig) {
        gl.glDisable(GL10.GL_DITHER)
        gl.glHint(GL10.GL_PERSPECTIVE_CORRECTION_HINT, GL10.GL_FASTEST)

        gl.glClearColor(0f, 0f, 0f, 1f)
        gl.glEnable(GL10.GL_CULL_FACE)
        gl.glShadeModel(GL10.GL_SMOOTH)
        gl.glEnable(GL10.GL_DEPTH_TEST)

        // Assignment: Change culling to front faces
        gl.glCullFace(GL10.GL_FRONT)
    }

    override fun onSurfaceChanged(gl: GL10, width: Int, height: Int) {
        gl.glViewport(0, 0, width, height)

        gl.glMatrixMode(GL10.GL_PROJECTION)
        gl.glLoadIdentity()

        // Assignment: Change fieldOfView to 10 degrees (10/57.3 radians)
        val fieldOfView = 10.0f / 57.3f
        val aspectRatio = width.toFloat() / height.toFloat()
        
        // Assignment: Reset zFar to 1000 and set zNear to 6.0
        val zNear = 6.0f
        val zFar = 1000.0f
        
        val size = zNear * Math.tan((fieldOfView / 2.0f).toDouble()).toFloat()
        gl.glFrustumf(-size, size, -size / aspectRatio, size / aspectRatio, zNear, zFar)

        gl.glMatrixMode(GL10.GL_MODELVIEW)
    }

    override fun onDrawFrame(gl: GL10) {
        gl.glClear(GL10.GL_COLOR_BUFFER_BIT or GL10.GL_DEPTH_BUFFER_BIT)

        gl.glMatrixMode(GL10.GL_MODELVIEW)
        gl.glLoadIdentity()

        // Assignment: Change the order of rotations and translation
        // Original order was translation then rotation (applied as rotation then translation)
        // We now do rotation then translation (applied as translation then rotation)
        
        // Rotations
        gl.glRotatef(mAngle, 0.0f, 1.0f, 0.0f)
        gl.glRotatef(mAngle, 1.0f, 0.0f, 0.0f)
        
        // Translation with z = -20
        gl.glTranslatef(0.0f, Math.sin(mTransY.toDouble()).toFloat(), -20.0f)

        // Assignment: glScalef to affect only geometry (last transformation call)
        gl.glScalef(1f, 2f, 1f)

        gl.glEnableClientState(GL10.GL_VERTEX_ARRAY)
        gl.glEnableClientState(GL10.GL_COLOR_ARRAY)

        mCube.draw(gl)

        mTransY += 0.075f
        mAngle += 0.4f
    }
}
