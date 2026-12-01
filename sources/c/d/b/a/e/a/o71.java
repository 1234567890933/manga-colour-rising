package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class o71 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6422b;

    public o71(String str, String str2) {
        this.f6421a = str;
        this.f6422b = str2;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(Bundle bundle) {
        bundle.putString("request_id", ((Boolean) ct2.j.f.a(w2.o4)).booleanValue() ? this.f6422b : this.f6421a);
    }
}
