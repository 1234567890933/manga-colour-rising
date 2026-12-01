package c.d.b.a.e.a;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class wd0 extends i5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ke0 f8129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.d.b.a.c.a f8130c;

    public wd0(ke0 ke0Var) {
        this.f8129b = ke0Var;
    }

    public static float D3(c.d.b.a.c.a aVar) {
        Drawable drawable;
        if (aVar == null || (drawable = (Drawable) c.d.b.a.c.b.J1(aVar)) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) {
            return 0.0f;
        }
        return drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
    }

    @Override // c.d.b.a.e.a.j5
    public final c.d.b.a.c.a g() {
        c.d.b.a.c.a aVar = this.f8130c;
        if (aVar != null) {
            return aVar;
        }
        l5 l5VarW = this.f8129b.w();
        if (l5VarW == null) {
            return null;
        }
        return l5VarW.a();
    }

    @Override // c.d.b.a.e.a.j5
    public final a1 h() {
        if (((Boolean) ct2.j.f.a(w2.M3)).booleanValue()) {
            return this.f8129b.s();
        }
        return null;
    }
}
