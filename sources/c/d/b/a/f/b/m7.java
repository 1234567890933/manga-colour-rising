package c.d.b.a.f.b;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class m7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f9595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k7 f9596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k7 f9597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f9598e;
    public final /* synthetic */ j7 f;

    public m7(j7 j7Var, Bundle bundle, k7 k7Var, k7 k7Var2, long j) {
        this.f = j7Var;
        this.f9595b = bundle;
        this.f9596c = k7Var;
        this.f9597d = k7Var2;
        this.f9598e = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j7 j7Var = this.f;
        Bundle bundle = this.f9595b;
        k7 k7Var = this.f9596c;
        k7 k7Var2 = this.f9597d;
        long j = this.f9598e;
        Objects.requireNonNull(j7Var);
        if (bundle != null) {
            bundle.remove("screen_name");
            bundle.remove("screen_class");
        }
        j7Var.B(k7Var, k7Var2, j, true, j7Var.f().z(null, "screen_view", bundle, null, true));
    }
}
