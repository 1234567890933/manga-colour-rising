package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.TextureView;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public abstract class ao extends TextureView implements vo {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mo f3534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wo f3535c;

    public ao(Context context) {
        super(context);
        this.f3534b = new mo();
        this.f3535c = new wo(context, this);
    }

    public void A(int i) {
    }

    public void B(int i) {
    }

    public abstract String e();

    public abstract void g(zn znVar);

    public abstract void h(String str);

    public abstract void i();

    public abstract void j();

    public abstract void k();

    @Override // c.d.b.a.e.a.vo
    public abstract void l();

    public abstract int m();

    public abstract int n();

    public abstract void o(int i);

    public abstract void p(float f, float f2);

    public abstract int q();

    public abstract int r();

    public abstract long s();

    public abstract long t();

    public abstract long u();

    public abstract int v();

    public void w(String str, String[] strArr) {
        h(str);
    }

    public void x(int i) {
    }

    public void y(int i) {
    }

    public void z(int i) {
    }
}
