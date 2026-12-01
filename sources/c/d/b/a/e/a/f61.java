package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class f61 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f4492a;

    public f61(Boolean bool) {
        this.f4492a = bool;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        Boolean bool = this.f4492a;
        if (bool != null) {
            bundle2.putBoolean("hw_accel", bool.booleanValue());
        }
    }
}
