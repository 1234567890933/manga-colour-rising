package c.d.b.a.e.a;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i50 extends q80<k50> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5124c;

    public i50(Set<la0<k50>> set) {
        super(set);
        this.f5124c = false;
    }

    public final synchronized void zza() {
        if (this.f5124c) {
            return;
        }
        K0(h50.f4924a);
        this.f5124c = true;
    }
}
