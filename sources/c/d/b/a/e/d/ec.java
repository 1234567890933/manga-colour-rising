package c.d.b.a.e.d;

import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ec extends kc {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<Bundle> f8947b = new AtomicReference<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8948c;

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0002, code lost:
    
        r4 = r4.get("r");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> T h0(Bundle bundle, Class<T> cls) {
        Object obj;
        if (bundle == null || obj == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException e2) {
            Log.w("AM", String.format("Unexpected object type. Expected, Received".concat(": %s, %s"), cls.getCanonicalName(), obj.getClass().getCanonicalName()), e2);
            throw e2;
        }
    }

    @Override // c.d.b.a.e.d.hc
    public final void I(Bundle bundle) {
        synchronized (this.f8947b) {
            try {
                this.f8947b.set(bundle);
                this.f8948c = true;
                this.f8947b.notify();
            } catch (Throwable th) {
                this.f8947b.notify();
                throw th;
            }
        }
    }

    public final String J1(long j) {
        return (String) h0(P1(j), String.class);
    }

    public final Bundle P1(long j) {
        Bundle bundle;
        synchronized (this.f8947b) {
            if (!this.f8948c) {
                try {
                    this.f8947b.wait(j);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = this.f8947b.get();
        }
        return bundle;
    }
}
