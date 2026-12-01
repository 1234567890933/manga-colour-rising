package c.d.b.a.e.a;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.view.Display;
import android.view.WindowManager;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class po implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SensorManager f6723a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Display f6725c;

    @GuardedBy("sensorThreadLock")
    public float[] f;
    public Handler g;
    public oo h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f6726d = new float[9];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f6727e = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6724b = new Object();

    public po(Context context) {
        this.f6723a = (SensorManager) context.getSystemService("sensor");
        this.f6725c = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    public final void a() {
        if (this.g == null) {
            return;
        }
        this.f6723a.unregisterListener(this);
        this.g.post(new no());
        this.g = null;
    }

    public final boolean b(float[] fArr) {
        synchronized (this.f6724b) {
            float[] fArr2 = this.f;
            if (fArr2 == null) {
                return false;
            }
            System.arraycopy(fArr2, 0, fArr, 0, 9);
            return true;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (fArr[0] == 0.0f && fArr[1] == 0.0f && fArr[2] == 0.0f) {
            return;
        }
        synchronized (this.f6724b) {
            if (this.f == null) {
                this.f = new float[9];
            }
        }
        SensorManager.getRotationMatrixFromVector(this.f6726d, fArr);
        int rotation = this.f6725c.getRotation();
        if (rotation == 1) {
            SensorManager.remapCoordinateSystem(this.f6726d, 2, 129, this.f6727e);
        } else if (rotation == 2) {
            SensorManager.remapCoordinateSystem(this.f6726d, 129, 130, this.f6727e);
        } else if (rotation != 3) {
            System.arraycopy(this.f6726d, 0, this.f6727e, 0, 9);
        } else {
            SensorManager.remapCoordinateSystem(this.f6726d, 130, 1, this.f6727e);
        }
        float[] fArr2 = this.f6727e;
        float f = fArr2[1];
        fArr2[1] = fArr2[3];
        fArr2[3] = f;
        float f2 = fArr2[2];
        fArr2[2] = fArr2[6];
        fArr2[6] = f2;
        float f3 = fArr2[5];
        fArr2[5] = fArr2[7];
        fArr2[7] = f3;
        synchronized (this.f6724b) {
            System.arraycopy(this.f6727e, 0, this.f, 0, 9);
        }
        oo ooVar = this.h;
        if (ooVar != null) {
            qo qoVar = (qo) ooVar;
            synchronized (qoVar.v) {
                qoVar.v.notifyAll();
            }
        }
    }
}
