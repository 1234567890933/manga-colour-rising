package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class c71 implements o81<d71> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f3846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<String> f3848c;

    public c71(dt1 dt1Var, Context context, Set<String> set) {
        this.f3846a = dt1Var;
        this.f3847b = context;
        this.f3848c = set;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<d71> zza() {
        return this.f3846a.d(new Callable(this) { // from class: c.d.b.a.e.a.b71

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final c71 f3650a;

            {
                this.f3650a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                c71 c71Var = this.f3650a;
                Objects.requireNonNull(c71Var);
                if (((Boolean) ct2.j.f.a(w2.O2)).booleanValue()) {
                    Set<String> set = c71Var.f3848c;
                    if (set.contains("rewarded") || set.contains("interstitial") || set.contains("native") || set.contains("banner")) {
                        return new d71(c.d.b.a.a.v.u.B.v.d0(c71Var.f3847b));
                    }
                }
                return new d71(null);
            }
        });
    }
}
