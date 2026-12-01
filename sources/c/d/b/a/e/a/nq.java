package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class nq implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qq f6326e;

    public nq(qq qqVar, String str, String str2, int i) {
        this.f6326e = qqVar;
        this.f6323b = str;
        this.f6324c = str2;
        this.f6325d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheComplete");
        map.put("src", this.f6323b);
        map.put("cachedSrc", this.f6324c);
        map.put("totalBytes", Integer.toString(this.f6325d));
        qq.q(this.f6326e, map);
    }
}
