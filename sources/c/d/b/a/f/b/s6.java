package c.d.b.a.f.b;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class s6 implements y9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e6 f9719a;

    public s6(e6 e6Var) {
        this.f9719a = e6Var;
    }

    @Override // c.d.b.a.f.b.y9
    public final void a(String str, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.f9719a.H("auto", "_err", bundle);
        } else {
            this.f9719a.f9757a.g();
            throw null;
        }
    }
}
