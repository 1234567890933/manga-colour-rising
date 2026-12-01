package b.m.b;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class u0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f1819c;

    public u0(t0 t0Var, ArrayList arrayList, Map map) {
        this.f1818b = arrayList;
        this.f1819c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int size = this.f1818b.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f1818b.get(i);
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            String transitionName = view.getTransitionName();
            if (transitionName != null) {
                Iterator it = this.f1819c.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (transitionName.equals(entry.getValue())) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
                view.setTransitionName(str);
            }
        }
    }
}
