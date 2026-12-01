package c.d.b.a.e.a;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class vp0 implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public SensorManager f7992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Sensor f7993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7995e;
    public up0 f;

    @GuardedBy("this")
    public boolean g;

    public vp0(Context context) {
        this.f7991a = context;
    }

    public final void a() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                o2<Boolean> o2Var = w2.k5;
                ct2 ct2Var = ct2.j;
                if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                    if (this.f7992b == null) {
                        SensorManager sensorManager2 = (SensorManager) this.f7991a.getSystemService("sensor");
                        this.f7992b = sensorManager2;
                        if (sensorManager2 == null) {
                            b.v.c.t1("Shake detection failed to initialize. Failed to obtain accelerometer.");
                            return;
                        }
                        this.f7993c = sensorManager2.getDefaultSensor(1);
                    }
                    if (!this.g && (sensorManager = this.f7992b) != null && (sensor = this.f7993c) != null) {
                        sensorManager.registerListener(this, sensor, 2);
                        this.f7994d = c.d.b.a.a.v.u.B.j.a() - ((long) ((Integer) ct2Var.f.a(w2.m5)).intValue());
                        this.g = true;
                        b.v.c.w0("Listening for shake gestures.");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        o2<Boolean> o2Var = w2.k5;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0] / 9.80665f;
            float f2 = fArr[1] / 9.80665f;
            float f3 = fArr[2] / 9.80665f;
            if (((float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f))) < ((Float) ct2Var.f.a(w2.l5)).floatValue()) {
                return;
            }
            long jA = c.d.b.a.a.v.u.B.j.a();
            if (this.f7994d + ((long) ((Integer) ct2Var.f.a(w2.m5)).intValue()) > jA) {
                return;
            }
            if (this.f7994d + ((long) ((Integer) ct2Var.f.a(w2.n5)).intValue()) < jA) {
                this.f7995e = 0;
            }
            b.v.c.w0("Shake detected.");
            this.f7994d = jA;
            int i = this.f7995e + 1;
            this.f7995e = i;
            up0 up0Var = this.f;
            if (up0Var != null) {
                if (i == ((Integer) ct2Var.f.a(w2.o5)).intValue()) {
                    ((kp0) up0Var).c(new ip0());
                }
            }
        }
    }
}
