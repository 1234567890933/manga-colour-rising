package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class ba2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f3665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f3667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f3668e;

    public ba2(Context context, String str, View view, Activity activity) {
        this.f3665b = context;
        this.f3666c = str;
        this.f3667d = view;
        this.f3668e = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ea2.z.b(this.f3665b, this.f3666c, this.f3667d, this.f3668e);
        } catch (Exception e2) {
            ea2.B.c(2021, -1L, e2);
        }
    }
}
