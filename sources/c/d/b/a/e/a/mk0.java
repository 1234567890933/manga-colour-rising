package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class mk0 implements l50 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ir f6079b;

    public mk0(ir irVar) {
        this.f6079b = irVar;
    }

    @Override // c.d.b.a.e.a.l50
    public final void k(Context context) {
        ir irVar = this.f6079b;
        if (irVar != null) {
            irVar.onResume();
        }
    }

    @Override // c.d.b.a.e.a.l50
    public final void n(Context context) {
        ir irVar = this.f6079b;
        if (irVar != null) {
            irVar.destroy();
        }
    }

    @Override // c.d.b.a.e.a.l50
    public final void s(Context context) {
        ir irVar = this.f6079b;
        if (irVar != null) {
            irVar.onPause();
        }
    }
}
