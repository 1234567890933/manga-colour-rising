package c.d.b.a.e.a;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class yo0 implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final SensorManager f8593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Sensor f8594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8595c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f8596d = Float.valueOf(0.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8597e = c.d.b.a.a.v.u.B.j.a();
    public int f = 0;
    public boolean g = false;
    public boolean h = false;

    @Nullable
    public xo0 i = null;

    @GuardedBy("this")
    public boolean j = false;

    public yo0(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.f8593a = sensorManager;
        if (sensorManager != null) {
            this.f8594b = sensorManager.getDefaultSensor(4);
        } else {
            this.f8594b = null;
        }
    }

    public final void a() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            if (((Boolean) ct2.j.f.a(w2.p5)).booleanValue()) {
                if (!this.j && (sensorManager = this.f8593a) != null && (sensor = this.f8594b) != null) {
                    sensorManager.registerListener(this, sensor, 2);
                    this.j = true;
                    b.v.c.w0("Listening for flick gestures.");
                }
                if (this.f8593a == null || this.f8594b == null) {
                    b.v.c.t1("Flick detection failed to initialize. Failed to obtain gyroscope.");
                }
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        o2<Boolean> o2Var = w2.p5;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            long jA = c.d.b.a.a.v.u.B.j.a();
            if (this.f8597e + ((long) ((Integer) ct2Var.f.a(w2.r5)).intValue()) < jA) {
                this.f = 0;
                this.f8597e = jA;
                this.g = false;
                this.h = false;
                this.f8595c = this.f8596d.floatValue();
            }
            Float fValueOf = Float.valueOf((sensorEvent.values[1] * 4.0f) + this.f8596d.floatValue());
            this.f8596d = fValueOf;
            float fFloatValue = fValueOf.floatValue();
            float f = this.f8595c;
            o2<Float> o2Var2 = w2.q5;
            if (fFloatValue > ((Float) ct2Var.f.a(o2Var2)).floatValue() + f) {
                this.f8595c = this.f8596d.floatValue();
                this.h = true;
            } else if (this.f8596d.floatValue() < this.f8595c - ((Float) ct2Var.f.a(o2Var2)).floatValue()) {
                this.f8595c = this.f8596d.floatValue();
                this.g = true;
            }
            if (this.f8596d.isInfinite()) {
                this.f8596d = Float.valueOf(0.0f);
                this.f8595c = 0.0f;
            }
            if (this.g && this.h) {
                b.v.c.w0("Flick detected.");
                this.f8597e = jA;
                int i = this.f + 1;
                this.f = i;
                this.g = false;
                this.h = false;
                xo0 xo0Var = this.i;
                if (xo0Var != null) {
                    if (i == ((Integer) ct2Var.f.a(w2.s5)).intValue()) {
                        ((kp0) xo0Var).c(new jp0());
                    }
                }
            }
        }
    }
}
