package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.HandlerThread;
import android.util.Log;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public final class qo extends Thread implements SurfaceTexture.OnFrameAvailableListener, oo {
    public static final float[] C = {-1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f};
    public volatile boolean A;
    public volatile boolean B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final po f6920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f6921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f6922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f6923e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[] i;
    public float j;
    public float k;
    public float l;
    public int m;
    public int n;
    public SurfaceTexture o;
    public SurfaceTexture p;
    public int q;
    public int r;
    public int s;
    public final FloatBuffer t;
    public final CountDownLatch u;
    public final Object v;
    public EGL10 w;
    public EGLDisplay x;
    public EGLContext y;
    public EGLSurface z;

    public qo(Context context) {
        super("SphericalVideoProcessor");
        float[] fArr = C;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.t = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr).position(0);
        this.f6921c = new float[9];
        this.f6922d = new float[9];
        this.f6923e = new float[9];
        this.f = new float[9];
        this.g = new float[9];
        this.h = new float[9];
        this.i = new float[9];
        this.j = Float.NaN;
        po poVar = new po(context);
        this.f6920b = poVar;
        poVar.h = this;
        this.u = new CountDownLatch(1);
        this.v = new Object();
    }

    public static final void e(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb = new StringBuilder(str.length() + 21);
            sb.append(str);
            sb.append(": glError ");
            sb.append(iGlGetError);
            Log.e("SphericalVideoRenderer", sb.toString());
        }
    }

    public static final void f(float[] fArr, float[] fArr2, float[] fArr3) {
        fArr[0] = (fArr2[2] * fArr3[6]) + (fArr2[1] * fArr3[3]) + (fArr2[0] * fArr3[0]);
        fArr[1] = (fArr2[2] * fArr3[7]) + (fArr2[1] * fArr3[4]) + (fArr2[0] * fArr3[1]);
        fArr[2] = (fArr2[2] * fArr3[8]) + (fArr2[1] * fArr3[5]) + (fArr2[0] * fArr3[2]);
        fArr[3] = (fArr2[5] * fArr3[6]) + (fArr2[4] * fArr3[3]) + (fArr2[3] * fArr3[0]);
        fArr[4] = (fArr2[5] * fArr3[7]) + (fArr2[4] * fArr3[4]) + (fArr2[3] * fArr3[1]);
        fArr[5] = (fArr2[5] * fArr3[8]) + (fArr2[4] * fArr3[5]) + (fArr2[3] * fArr3[2]);
        fArr[6] = (fArr2[8] * fArr3[6]) + (fArr2[7] * fArr3[3]) + (fArr2[6] * fArr3[0]);
        fArr[7] = (fArr2[8] * fArr3[7]) + (fArr2[7] * fArr3[4]) + (fArr2[6] * fArr3[1]);
        fArr[8] = (fArr2[8] * fArr3[8]) + (fArr2[7] * fArr3[5]) + (fArr2[6] * fArr3[2]);
    }

    public static final void g(float[] fArr, float f) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        double d2 = f;
        fArr[4] = (float) Math.cos(d2);
        fArr[5] = (float) (-Math.sin(d2));
        fArr[6] = 0.0f;
        fArr[7] = (float) Math.sin(d2);
        fArr[8] = (float) Math.cos(d2);
    }

    public static final void h(float[] fArr, float f) {
        double d2 = f;
        fArr[0] = (float) Math.cos(d2);
        fArr[1] = (float) (-Math.sin(d2));
        fArr[2] = 0.0f;
        fArr[3] = (float) Math.sin(d2);
        fArr[4] = (float) Math.cos(d2);
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
    }

    public static final int i(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        e("createShader");
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            e("shaderSource");
            GLES20.glCompileShader(iGlCreateShader);
            e("compileShader");
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            e("getShaderiv");
            if (iArr[0] == 0) {
                StringBuilder sb = new StringBuilder(37);
                sb.append("Could not compile shader ");
                sb.append(i);
                sb.append(":");
                Log.e("SphericalVideoRenderer", sb.toString());
                Log.e("SphericalVideoRenderer", GLES20.glGetShaderInfoLog(iGlCreateShader));
                GLES20.glDeleteShader(iGlCreateShader);
                e("deleteShader");
                return 0;
            }
        }
        return iGlCreateShader;
    }

    public final void a(int i, int i2) {
        synchronized (this.v) {
            this.n = i;
            this.m = i2;
            this.A = true;
            this.v.notifyAll();
        }
    }

    public final void b() {
        synchronized (this.v) {
            this.B = true;
            this.p = null;
            this.v.notifyAll();
        }
    }

    public final void c(float f, float f2) {
        int i = this.n;
        int i2 = this.m;
        float f3 = i > i2 ? i : i2;
        this.k -= (f * 1.7453293f) / f3;
        float f4 = this.l - ((f2 * 1.7453293f) / f3);
        this.l = f4;
        if (f4 < -1.5707964f) {
            this.l = -1.5707964f;
            f4 = -1.5707964f;
        }
        if (f4 > 1.5707964f) {
            this.l = 1.5707964f;
        }
    }

    public final boolean d() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.z;
        boolean zEglDestroyContext = false;
        if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            zEglDestroyContext = this.w.eglDestroySurface(this.x, this.z) | this.w.eglMakeCurrent(this.x, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            this.z = null;
        }
        EGLContext eGLContext = this.y;
        if (eGLContext != null) {
            zEglDestroyContext |= this.w.eglDestroyContext(this.x, eGLContext);
            this.y = null;
        }
        EGLDisplay eGLDisplay = this.x;
        if (eGLDisplay == null) {
            return zEglDestroyContext;
        }
        boolean zEglTerminate = this.w.eglTerminate(eGLDisplay);
        this.x = null;
        return zEglTerminate | zEglDestroyContext;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.s++;
        synchronized (this.v) {
            this.v.notifyAll();
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:6:0x001f  */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        int iGlCreateProgram;
        if (this.p == null) {
            b.v.c.n1("SphericalVideoProcessor started with no output texture.");
            this.u.countDown();
            return;
        }
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.w = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.x = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay != EGL10.EGL_NO_DISPLAY && this.w.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
            int[] iArr = new int[1];
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            EGLConfig eGLConfig = (this.w.eglChooseConfig(this.x, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12325, 16, 12344}, eGLConfigArr, 1, iArr) && iArr[0] > 0) ? eGLConfigArr[0] : null;
            if (eGLConfig == null) {
                z = false;
            } else {
                EGLContext eGLContextEglCreateContext = this.w.eglCreateContext(this.x, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
                this.y = eGLContextEglCreateContext;
                if (eGLContextEglCreateContext == null || eGLContextEglCreateContext == EGL10.EGL_NO_CONTEXT) {
                    z = false;
                } else {
                    EGLSurface eGLSurfaceEglCreateWindowSurface = this.w.eglCreateWindowSurface(this.x, eGLConfig, this.p, null);
                    this.z = eGLSurfaceEglCreateWindowSurface;
                    if (eGLSurfaceEglCreateWindowSurface == null || eGLSurfaceEglCreateWindowSurface == EGL10.EGL_NO_SURFACE || !this.w.eglMakeCurrent(this.x, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, this.y)) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
            }
        } else {
            z = false;
        }
        o2<String> o2Var = w2.I0;
        ct2 ct2Var = ct2.j;
        int i = i(35633, !((String) ct2Var.f.a(o2Var)).equals(o2Var.f6395c) ? (String) ct2Var.f.a(o2Var) : "attribute highp vec3 aPosition;varying vec3 pos;void main() {  gl_Position = vec4(aPosition, 1.0);  pos = aPosition;}");
        if (i == 0) {
            iGlCreateProgram = 0;
        } else {
            o2<String> o2Var2 = w2.J0;
            int i2 = i(35632, !((String) ct2Var.f.a(o2Var2)).equals(o2Var2.f6395c) ? (String) ct2Var.f.a(o2Var2) : "#extension GL_OES_EGL_image_external : require\n#define INV_PI 0.3183\nprecision highp float;varying vec3 pos;uniform samplerExternalOES uSplr;uniform mat3 uVMat;uniform float uFOVx;uniform float uFOVy;void main() {  vec3 ray = vec3(pos.x * tan(uFOVx), pos.y * tan(uFOVy), -1);  ray = (uVMat * ray).xyz;  ray = normalize(ray);  vec2 texCrd = vec2(    0.5 + atan(ray.x, - ray.z) * INV_PI * 0.5, acos(ray.y) * INV_PI);  gl_FragColor = vec4(texture2D(uSplr, texCrd).xyz, 1.0);}");
            if (i2 == 0) {
                iGlCreateProgram = 0;
            } else {
                iGlCreateProgram = GLES20.glCreateProgram();
                e("createProgram");
                if (iGlCreateProgram != 0) {
                    GLES20.glAttachShader(iGlCreateProgram, i);
                    e("attachShader");
                    GLES20.glAttachShader(iGlCreateProgram, i2);
                    e("attachShader");
                    GLES20.glLinkProgram(iGlCreateProgram);
                    e("linkProgram");
                    int[] iArr2 = new int[1];
                    GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr2, 0);
                    e("getProgramiv");
                    if (iArr2[0] != 1) {
                        Log.e("SphericalVideoRenderer", "Could not link program: ");
                        Log.e("SphericalVideoRenderer", GLES20.glGetProgramInfoLog(iGlCreateProgram));
                        GLES20.glDeleteProgram(iGlCreateProgram);
                        e("deleteProgram");
                        iGlCreateProgram = 0;
                    } else {
                        GLES20.glValidateProgram(iGlCreateProgram);
                        e("validateProgram");
                    }
                }
            }
        }
        this.q = iGlCreateProgram;
        GLES20.glUseProgram(iGlCreateProgram);
        e("useProgram");
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.q, "aPosition");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 3, 5126, false, 12, (Buffer) this.t);
        e("vertexAttribPointer");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        e("enableVertexAttribArray");
        int[] iArr3 = new int[1];
        GLES20.glGenTextures(1, iArr3, 0);
        e("genTextures");
        int i3 = iArr3[0];
        GLES20.glBindTexture(36197, i3);
        e("bindTextures");
        GLES20.glTexParameteri(36197, 10240, 9729);
        e("texParameteri");
        GLES20.glTexParameteri(36197, 10241, 9729);
        e("texParameteri");
        GLES20.glTexParameteri(36197, 10242, 33071);
        e("texParameteri");
        GLES20.glTexParameteri(36197, 10243, 33071);
        e("texParameteri");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.q, "uVMat");
        this.r = iGlGetUniformLocation;
        GLES20.glUniformMatrix3fv(iGlGetUniformLocation, 1, false, new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f}, 0);
        int i4 = this.q;
        if (!z || i4 == 0) {
            String strValueOf = String.valueOf(GLUtils.getEGLErrorString(this.w.eglGetError()));
            String strConcat = strValueOf.length() != 0 ? "EGL initialization failed: ".concat(strValueOf) : new String("EGL initialization failed: ");
            b.v.c.n1(strConcat);
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(new Throwable(strConcat), "SphericalVideoProcessor.run.1");
            d();
            this.u.countDown();
            return;
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(i3);
        this.o = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.u.countDown();
        po poVar = this.f6920b;
        if (poVar.g == null) {
            Sensor defaultSensor = poVar.f6723a.getDefaultSensor(11);
            if (defaultSensor == null) {
                b.v.c.n1("No Sensor of TYPE_ROTATION_VECTOR");
            } else {
                HandlerThread handlerThread = new HandlerThread("OrientationMonitor");
                handlerThread.start();
                op1 op1Var = new op1(handlerThread.getLooper());
                poVar.g = op1Var;
                if (!poVar.f6723a.registerListener(poVar, defaultSensor, 0, op1Var)) {
                    b.v.c.n1("SensorManager.registerListener failed.");
                    poVar.a();
                }
            }
        }
        try {
            try {
                this.A = true;
                while (!this.B) {
                    while (this.s > 0) {
                        this.o.updateTexImage();
                        this.s--;
                    }
                    if (this.f6920b.b(this.f6921c)) {
                        if (Float.isNaN(this.j)) {
                            float[] fArr = this.f6921c;
                            float[] fArr2 = {0.0f, 1.0f, 0.0f};
                            float f = fArr[0];
                            float f2 = fArr2[0];
                            float f3 = fArr[1];
                            float f4 = fArr2[1];
                            float f5 = (f3 * f4) + (f * f2);
                            float f6 = fArr[2];
                            float f7 = fArr2[2];
                            float[] fArr3 = {(f6 * f7) + f5, (fArr[5] * f7) + (fArr[4] * f4) + (fArr[3] * f2), (fArr[8] * f7) + (fArr[7] * f4) + (fArr[6] * f2)};
                            this.j = -(((float) Math.atan2(fArr3[1], fArr3[0])) - 1.5707964f);
                        }
                        h(this.h, this.j + this.k);
                    } else {
                        g(this.f6921c, -1.5707964f);
                        h(this.h, this.k);
                    }
                    g(this.f6922d, 1.5707964f);
                    f(this.f6923e, this.h, this.f6922d);
                    f(this.f, this.f6921c, this.f6923e);
                    g(this.g, this.l);
                    f(this.i, this.g, this.f);
                    GLES20.glUniformMatrix3fv(this.r, 1, false, this.i, 0);
                    GLES20.glDrawArrays(5, 0, 4);
                    e("drawArrays");
                    GLES20.glFinish();
                    this.w.eglSwapBuffers(this.x, this.z);
                    if (this.A) {
                        GLES20.glViewport(0, 0, this.n, this.m);
                        e("viewport");
                        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.q, "uFOVx");
                        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(this.q, "uFOVy");
                        int i5 = this.n;
                        int i6 = this.m;
                        if (i5 > i6) {
                            GLES20.glUniform1f(iGlGetUniformLocation2, 0.87266463f);
                            GLES20.glUniform1f(iGlGetUniformLocation3, (this.m * 0.87266463f) / this.n);
                        } else {
                            GLES20.glUniform1f(iGlGetUniformLocation2, (i5 * 0.87266463f) / i6);
                            GLES20.glUniform1f(iGlGetUniformLocation3, 0.87266463f);
                        }
                        this.A = false;
                    }
                    try {
                        synchronized (this.v) {
                            try {
                                if (!this.B && !this.A && this.s == 0) {
                                    this.v.wait();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (InterruptedException unused) {
                    }
                }
                this.f6920b.a();
                this.o.setOnFrameAvailableListener(null);
                this.o = null;
                d();
            } catch (Throwable th2) {
                this.f6920b.a();
                this.o.setOnFrameAvailableListener(null);
                this.o = null;
                d();
                throw th2;
            }
        } catch (IllegalStateException unused2) {
            b.v.c.t1("SphericalVideoProcessor halted unexpectedly.");
            this.f6920b.a();
            this.o.setOnFrameAvailableListener(null);
            this.o = null;
            d();
        } catch (Throwable th3) {
            b.v.c.p1("SphericalVideoProcessor died.", th3);
            am amVar2 = c.d.b.a.a.v.u.B.g;
            ih.c(amVar2.f3527e, amVar2.f).a(th3, "SphericalVideoProcessor.run.2");
            this.f6920b.a();
            this.o.setOnFrameAvailableListener(null);
            this.o = null;
            d();
        }
    }
}
