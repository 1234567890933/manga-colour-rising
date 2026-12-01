package c.d.b.a.e.d;

import android.database.ContentObserver;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y1 f8883a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(y1 y1Var) {
        super(null);
        this.f8883a = y1Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        y1 y1Var = this.f8883a;
        synchronized (y1Var.f9245d) {
            y1Var.f9246e = null;
            l2.j.incrementAndGet();
        }
        synchronized (y1Var) {
            Iterator<z1> it = y1Var.f.iterator();
            while (it.hasNext()) {
                it.next().zza();
            }
        }
    }
}
