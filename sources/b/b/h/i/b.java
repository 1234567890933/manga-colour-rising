package b.b.h.i;

import android.content.Context;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayoutInflater f847e;
    public m.a f;
    public int g;
    public int h;
    public n i;
    public int j;

    public b(Context context, int i, int i2) {
        this.f844b = context;
        this.f847e = LayoutInflater.from(context);
        this.g = i;
        this.h = i2;
    }

    @Override // b.b.h.i.m
    public int Y() {
        return this.j;
    }

    @Override // b.b.h.i.m
    public boolean f0(g gVar, i iVar) {
        return false;
    }

    @Override // b.b.h.i.m
    public boolean g0(g gVar, i iVar) {
        return false;
    }

    @Override // b.b.h.i.m
    public void h0(m.a aVar) {
        this.f = aVar;
    }
}
