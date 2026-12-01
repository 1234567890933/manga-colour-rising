package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(17)
public final class mk2 extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f6080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f6081e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final lk2 f6082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6083c;

    public /* synthetic */ mk2(lk2 lk2Var, SurfaceTexture surfaceTexture) {
        super(surfaceTexture);
        this.f6082b = lk2Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    public static synchronized boolean a(Context context) {
        if (!f6081e) {
            int i = hk2.f5025a;
            if (i >= 17) {
                boolean z = false;
                String strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                if (strEglQueryString != null && strEglQueryString.contains("EGL_EXT_protected_content")) {
                    if (i == 24) {
                        String str = hk2.f5028d;
                        if ((!str.startsWith("SM-G950") && !str.startsWith("SM-G955")) || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                }
                f6080d = z;
            }
            f6081e = true;
        }
        return f6080d;
    }

    public static mk2 b(Context context, boolean z) {
        if (hk2.f5025a < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
        boolean z2 = false;
        wh1.h1(!z || a(context));
        lk2 lk2Var = new lk2();
        lk2Var.start();
        lk2Var.f5880c = new Handler(lk2Var.getLooper(), lk2Var);
        synchronized (lk2Var) {
            lk2Var.f5880c.obtainMessage(1, z ? 1 : 0, 0).sendToTarget();
            while (lk2Var.g == null && lk2Var.f == null && lk2Var.f5882e == null) {
                try {
                    lk2Var.wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = lk2Var.f;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = lk2Var.f5882e;
        if (error == null) {
            return lk2Var.g;
        }
        throw error;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f6082b) {
            try {
                if (!this.f6083c) {
                    this.f6082b.f5880c.sendEmptyMessage(3);
                    this.f6083c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
