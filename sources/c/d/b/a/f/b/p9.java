package c.d.b.a.f.b;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class p9 implements y9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m9 f9666a;

    public p9(m9 m9Var) {
        this.f9666a = m9Var;
    }

    @Override // c.d.b.a.f.b.y9
    public final void a(String str, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.f9666a.j.l().f.a("AppId not known when logging error event");
        } else {
            this.f9666a.n().v(new r9(this, str, bundle));
        }
    }
}
