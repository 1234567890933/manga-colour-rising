package c.d.b.a.e.a;

import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class p21 implements b70 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<v0> f6597b = new AtomicReference<>();

    @Override // c.d.b.a.e.a.b70
    public final void k(final js2 js2Var) {
        hu0.d(this.f6597b, new ed1(js2Var) { // from class: c.d.b.a.e.a.o21

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final js2 f6397a;

            {
                this.f6397a = js2Var;
            }

            @Override // c.d.b.a.e.a.ed1
            public final void a(Object obj) {
                ((v0) obj).i1(this.f6397a);
            }
        });
    }
}
