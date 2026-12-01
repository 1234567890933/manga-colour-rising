package b.m.b;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class v0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f1821c;

    public v0(t0 t0Var, ArrayList arrayList, Map map) {
        this.f1820b = arrayList;
        this.f1821c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.f1820b.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f1820b.get(i);
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            view.setTransitionName((String) this.f1821c.get(view.getTransitionName()));
        }
    }
}
