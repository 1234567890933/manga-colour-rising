package c.d.b.a.e.a;

import android.view.View;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class z01 implements c.d.b.a.a.v.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public c.d.b.a.a.v.h f8667a;

    @Override // c.d.b.a.a.v.h
    public final synchronized void a() {
        c.d.b.a.a.v.h hVar = this.f8667a;
        if (hVar != null) {
            hVar.a();
        }
    }

    @Override // c.d.b.a.a.v.h
    public final synchronized void b() {
        c.d.b.a.a.v.h hVar = this.f8667a;
        if (hVar != null) {
            hVar.b();
        }
    }

    @Override // c.d.b.a.a.v.h
    public final synchronized void c(View view) {
        c.d.b.a.a.v.h hVar = this.f8667a;
        if (hVar != null) {
            hVar.c(view);
        }
    }
}
