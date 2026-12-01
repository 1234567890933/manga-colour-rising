package b.r.b;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView.m f1994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1995b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1996c = new Rect();

    public s(RecyclerView.m mVar, q qVar) {
        this.f1994a = mVar;
    }

    public static s a(RecyclerView.m mVar, int i) {
        if (i == 0) {
            return new q(mVar);
        }
        if (i == 1) {
            return new r(mVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public int m() {
        if (Integer.MIN_VALUE == this.f1995b) {
            return 0;
        }
        return l() - this.f1995b;
    }

    public abstract int n(View view);

    public abstract int o(View view);

    public abstract void p(int i);
}
