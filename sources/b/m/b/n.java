package b.m.b;

import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class n implements b.t.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f1762a;

    public n(p pVar) {
        this.f1762a = pVar;
    }

    @Override // b.t.a.b
    public Bundle a() {
        Bundle bundle = new Bundle();
        while (p.q(this.f1762a.p(), b.p.d.b.CREATED)) {
        }
        this.f1762a.j.d(b.p.d.a.ON_STOP);
        Parcelable parcelableA0 = this.f1762a.i.f1829a.f1859e.a0();
        if (parcelableA0 != null) {
            bundle.putParcelable("android:support:fragments", parcelableA0);
        }
        return bundle;
    }
}
