package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class cx implements f8<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fx f3996a;

    public cx(fx fxVar) {
        this.f3996a = fxVar;
    }

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map<String, String> map) {
        if (fx.b(this.f3996a, map)) {
            this.f3996a.f4657c.execute(new Runnable(this) { // from class: c.d.b.a.e.a.bx

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final cx f3811b;

                {
                    this.f3811b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f3811b.f3996a.f4658d.a();
                }
            });
        }
    }
}
