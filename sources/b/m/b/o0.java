package b.m.b;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class o0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f1768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f1769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f1770e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ ArrayList g;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ Object i;

    public o0(Object obj, t0 t0Var, View view, m mVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
        this.f1767b = obj;
        this.f1768c = t0Var;
        this.f1769d = view;
        this.f1770e = mVar;
        this.f = arrayList;
        this.g = arrayList2;
        this.h = arrayList3;
        this.i = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj = this.f1767b;
        if (obj != null) {
            this.f1768c.o(obj, this.f1769d);
            this.g.addAll(r0.h(this.f1768c, this.f1767b, this.f1770e, this.f, this.f1769d));
        }
        if (this.h != null) {
            if (this.i != null) {
                ArrayList<View> arrayList = new ArrayList<>();
                arrayList.add(this.f1769d);
                this.f1768c.p(this.i, this.h, arrayList);
            }
            this.h.clear();
            this.h.add(this.f1769d);
        }
    }
}
