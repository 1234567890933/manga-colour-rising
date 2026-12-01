package c.d.b.a.e.a;

import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class al2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f3521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bl2 f3522b;

    public al2(Handler handler, bl2 bl2Var) {
        Objects.requireNonNull(handler);
        this.f3521a = handler;
        this.f3522b = bl2Var;
    }

    public final void a(int i, int i2, int i3, float f) {
        this.f3521a.post(new wk2(this, i, i2, i3, f));
    }
}
