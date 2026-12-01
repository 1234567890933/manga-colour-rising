package c.d.b.a.e.a;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class nm1 implements km1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final km1 f6307a;

    public nm1(km1 km1Var) {
        this.f6307a = km1Var;
    }

    @Override // c.d.b.a.e.a.km1
    public final void a(View view, JSONObject jSONObject, jm1 jm1Var, boolean z) {
        ArrayList arrayList = new ArrayList();
        bm1 bm1Var = bm1.f3751c;
        if (bm1Var != null) {
            Collection<ql1> collectionB = bm1Var.b();
            int size = collectionB.size();
            IdentityHashMap identityHashMap = new IdentityHashMap(size + size + 3);
            Iterator<ql1> it = collectionB.iterator();
            while (it.hasNext()) {
                View viewG = it.next().g();
                if (viewG != null && viewG.isAttachedToWindow() && viewG.isShown()) {
                    View view2 = viewG;
                    while (true) {
                        if (view2 == null) {
                            View rootView = viewG.getRootView();
                            if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                identityHashMap.put(rootView, rootView);
                                float z2 = rootView.getZ();
                                int size2 = arrayList.size();
                                while (size2 > 0) {
                                    int i = size2 - 1;
                                    if (((View) arrayList.get(i)).getZ() <= z2) {
                                        break;
                                    } else {
                                        size2 = i;
                                    }
                                }
                                arrayList.add(size2, rootView);
                                break;
                            }
                            break;
                        }
                        if (view2.getAlpha() == 0.0f) {
                            break;
                        }
                        Object parent = view2.getParent();
                        view2 = parent instanceof View ? (View) parent : null;
                    }
                }
            }
        }
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            ((cn1) jm1Var).a((View) arrayList.get(i2), this.f6307a, jSONObject);
        }
    }

    @Override // c.d.b.a.e.a.km1
    public final JSONObject c(View view) {
        throw null;
    }
}
