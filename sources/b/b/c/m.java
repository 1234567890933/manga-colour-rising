package b.b.c;

import android.view.View;
import b.i.j.w;
import b.i.j.y;

/* JADX INFO: loaded from: classes.dex */
public class m implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f741b;

    public class a extends y {
        public a() {
        }

        @Override // b.i.j.x
        public void b(View view) {
            m.this.f741b.q.setAlpha(1.0f);
            m.this.f741b.t.d(null);
            m.this.f741b.t = null;
        }

        @Override // b.i.j.y, b.i.j.x
        public void c(View view) {
            m.this.f741b.q.setVisibility(0);
        }
    }

    public m(j jVar) {
        this.f741b = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f741b;
        jVar.r.showAtLocation(jVar.q, 55, 0, 0);
        this.f741b.J();
        if (!this.f741b.W()) {
            this.f741b.q.setAlpha(1.0f);
            this.f741b.q.setVisibility(0);
            return;
        }
        this.f741b.q.setAlpha(0.0f);
        j jVar2 = this.f741b;
        w wVarB = b.i.j.p.b(jVar2.q);
        wVarB.a(1.0f);
        jVar2.t = wVarB;
        w wVar = this.f741b.t;
        a aVar = new a();
        View view = wVar.f1584a.get();
        if (view != null) {
            wVar.e(view, aVar);
        }
    }
}
