package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class de2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nd2 f4092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ he2 f4093c;

    public de2(he2 he2Var, nd2 nd2Var) {
        this.f4093c = he2Var;
        this.f4092b = nd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ie2 ie2Var = this.f4093c.f4974b;
        nd2 nd2Var = this.f4092b;
        so soVar = ((yp) ie2Var).k.get();
        if (!((Boolean) ct2.j.f.a(w2.d1)).booleanValue() || soVar == null || nd2Var == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("audioMime", nd2Var.f);
        map.put("audioSampleMime", nd2Var.g);
        map.put("audioCodec", nd2Var.f6249d);
        soVar.c("onMetadataEvent", map);
    }
}
