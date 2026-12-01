package c.d.b.a.e.d;

import android.database.ContentObserver;

/* JADX INFO: loaded from: classes.dex */
public final class f2 extends ContentObserver {
    public f2() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        l2.j.incrementAndGet();
    }
}
