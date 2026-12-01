package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class mv0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public wf1 f6155c = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, ms2> f6154b = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<ms2> f6153a = Collections.synchronizedList(new ArrayList());

    public final void a(wf1 wf1Var, long j, xr2 xr2Var) {
        String str = wf1Var.v;
        if (this.f6154b.containsKey(str)) {
            if (this.f6155c == null) {
                this.f6155c = wf1Var;
            }
            ms2 ms2Var = this.f6154b.get(str);
            ms2Var.f6137c = j;
            ms2Var.f6138d = xr2Var;
        }
    }
}
