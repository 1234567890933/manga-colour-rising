package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class uk2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nd2 f7724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ al2 f7725c;

    public uk2(al2 al2Var, nd2 nd2Var) {
        this.f7725c = al2Var;
        this.f7724b = nd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bl2 bl2Var = this.f7725c.f3522b;
        nd2 nd2Var = this.f7724b;
        so soVar = ((yp) bl2Var).k.get();
        if (!((Boolean) ct2.j.f.a(w2.d1)).booleanValue() || soVar == null || nd2Var == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("frameRate", String.valueOf(nd2Var.m));
        map.put("bitRate", String.valueOf(nd2Var.f6248c));
        int i = nd2Var.k;
        int i2 = nd2Var.l;
        StringBuilder sb = new StringBuilder(23);
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        map.put("resolution", sb.toString());
        map.put("videoMime", nd2Var.f);
        map.put("videoSampleMime", nd2Var.g);
        map.put("videoCodec", nd2Var.f6249d);
        soVar.c("onMetadataEvent", map);
    }
}
