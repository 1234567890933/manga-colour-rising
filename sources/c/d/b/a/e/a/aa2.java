package c.d.b.a.e.a;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class aa2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f3442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f3443c;

    public aa2(Context context, View view) {
        this.f3442b = context;
        this.f3443c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ea2.z.f(this.f3442b, this.f3443c, null);
        } catch (Exception e2) {
            ea2.B.c(2020, -1L, e2);
        }
    }
}
