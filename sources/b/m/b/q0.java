package b.m.b;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class q0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f1776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.f.a f1777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0.b f1779e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ View g;
    public final /* synthetic */ m h;
    public final /* synthetic */ m i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ ArrayList k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Rect m;

    public q0(t0 t0Var, b.f.a aVar, Object obj, r0.b bVar, ArrayList arrayList, View view, m mVar, m mVar2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
        this.f1776b = t0Var;
        this.f1777c = aVar;
        this.f1778d = obj;
        this.f1779e = bVar;
        this.f = arrayList;
        this.g = view;
        this.h = mVar;
        this.i = mVar2;
        this.j = z;
        this.k = arrayList2;
        this.l = obj2;
        this.m = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.f.a<String, View> aVarE = r0.e(this.f1776b, this.f1777c, this.f1778d, this.f1779e);
        if (aVarE != null) {
            this.f.addAll(aVarE.values());
            this.f.add(this.g);
        }
        r0.c(this.h, this.i, this.j, aVarE, false);
        Object obj = this.f1778d;
        if (obj != null) {
            this.f1776b.x(obj, this.k, this.f);
            View viewK = r0.k(aVarE, this.f1779e, this.l, this.j);
            if (viewK != null) {
                this.f1776b.j(viewK, this.m);
            }
        }
    }
}
