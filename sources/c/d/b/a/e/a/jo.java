package c.d.b.a.e.a;

import android.content.Context;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class jo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final so f5455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f5456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io f5457d;

    public jo(Context context, ViewGroup viewGroup, ir irVar) {
        this.f5454a = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f5456c = viewGroup;
        this.f5455b = irVar;
        this.f5457d = null;
    }

    public final io a() {
        b.v.c.e("getAdVideoUnderlay must be called from the UI thread.");
        return this.f5457d;
    }
}
