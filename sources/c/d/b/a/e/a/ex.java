package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ex implements f8<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fx f4433a;

    public ex(fx fxVar) {
        this.f4433a = fxVar;
    }

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map<String, String> map) {
        if (fx.b(this.f4433a, map)) {
            this.f4433a.f4657c.execute(new Runnable(this) { // from class: c.d.b.a.e.a.dx

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final ex f4211b;

                {
                    this.f4211b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    kx kxVar = this.f4211b.f4433a.f4658d;
                    synchronized (kxVar) {
                        kxVar.b();
                        kxVar.j = true;
                    }
                }
            });
        }
    }
}
