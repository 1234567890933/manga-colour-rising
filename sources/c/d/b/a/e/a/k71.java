package c.d.b.a.e.a;

import android.os.Bundle;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class k71 implements o81<l71> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f5572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f5573b;

    public k71(dt1 dt1Var, Bundle bundle) {
        this.f5572a = dt1Var;
        this.f5573b = bundle;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<l71> zza() {
        return this.f5572a.d(new Callable(this) { // from class: c.d.b.a.e.a.j71

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final k71 f5335a;

            {
                this.f5335a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new l71(this.f5335a.f5573b);
            }
        });
    }
}
