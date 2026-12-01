package c.d.b.a.f.b;

import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class x6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e6 f9827c;

    public x6(e6 e6Var, AtomicReference atomicReference) {
        this.f9827c = e6Var;
        this.f9826b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        double dDoubleValue;
        synchronized (this.f9826b) {
            try {
                AtomicReference atomicReference = this.f9826b;
                e6 e6Var = this.f9827c;
                c cVar = e6Var.f9757a.g;
                p3 p3VarJ = e6Var.j();
                p3VarJ.t();
                String str = p3VarJ.f9656c;
                l3<Double> l3Var = r.O;
                Objects.requireNonNull(cVar);
                if (str != null) {
                    String strD = cVar.f9322c.d(str, l3Var.f9552a);
                    if (!TextUtils.isEmpty(strD)) {
                        try {
                            dDoubleValue = l3Var.a(Double.valueOf(Double.parseDouble(strD))).doubleValue();
                        } catch (NumberFormatException unused) {
                            dDoubleValue = l3Var.a(null).doubleValue();
                        }
                    }
                    atomicReference.set(Double.valueOf(dDoubleValue));
                    this.f9826b.notify();
                }
                dDoubleValue = l3Var.a(null).doubleValue();
                atomicReference.set(Double.valueOf(dDoubleValue));
                this.f9826b.notify();
            } catch (Throwable th) {
                this.f9826b.notify();
                throw th;
            }
        }
    }
}
