package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class m31 implements o81<n31> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f5969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mg1 f5971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f5972d;

    public m31(dt1 dt1Var, Context context, mg1 mg1Var, ViewGroup viewGroup) {
        this.f5969a = dt1Var;
        this.f5970b = context;
        this.f5971c = mg1Var;
        this.f5972d = viewGroup;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<n31> zza() {
        return this.f5969a.d(new Callable(this) { // from class: c.d.b.a.e.a.l31

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final m31 f5764a;

            {
                this.f5764a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                m31 m31Var = this.f5764a;
                Context context = m31Var.f5970b;
                hs2 hs2Var = m31Var.f5971c.f6046e;
                ArrayList arrayList = new ArrayList();
                View view = m31Var.f5972d;
                while (view != null) {
                    Object parent = view.getParent();
                    if (parent == null) {
                        break;
                    }
                    int iIndexOfChild = parent instanceof ViewGroup ? ((ViewGroup) parent).indexOfChild(view) : -1;
                    Bundle bundle = new Bundle();
                    bundle.putString("type", parent.getClass().getName());
                    bundle.putInt("index_of_child", iIndexOfChild);
                    arrayList.add(bundle);
                    if (!(parent instanceof View)) {
                        break;
                    }
                    view = (View) parent;
                }
                return new n31(context, hs2Var, arrayList);
            }
        });
    }
}
