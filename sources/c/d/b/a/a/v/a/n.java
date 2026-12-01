package c.d.b.a.a.v.a;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import c.d.b.a.a.v.b.g1;
import c.d.b.a.a.v.b.j0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends c.d.b.a.a.v.b.z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f3030b;

    public /* synthetic */ n(o oVar) {
        this.f3030b = oVar;
    }

    @Override // c.d.b.a.a.v.b.z
    public final void a() {
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        j0 j0Var = uVar.u;
        Bitmap bitmap = j0Var.f3078a.get(Integer.valueOf(this.f3030b.f3032d.p.g));
        if (bitmap != null) {
            c.d.b.a.a.v.b.d dVar = uVar.f3186e;
            o oVar = this.f3030b;
            Activity activity = oVar.f3031c;
            c.d.b.a.a.v.l lVar = oVar.f3032d.p;
            final Drawable drawableD = dVar.d(activity, bitmap, lVar.f3168e, lVar.f);
            g1.i.post(new Runnable(this, drawableD) { // from class: c.d.b.a.a.v.a.m

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final n f3028b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final Drawable f3029c;

                {
                    this.f3028b = this;
                    this.f3029c = drawableD;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    n nVar = this.f3028b;
                    nVar.f3030b.f3031c.getWindow().setBackgroundDrawable(this.f3029c);
                }
            });
        }
    }
}
