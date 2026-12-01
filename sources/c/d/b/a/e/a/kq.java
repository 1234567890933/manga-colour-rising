package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class kq implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f5698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5700e;
    public final /* synthetic */ qq f;

    public kq(qq qqVar, String str, String str2, int i, int i2) {
        this.f = qqVar;
        this.f5697b = str;
        this.f5698c = str2;
        this.f5699d = i;
        this.f5700e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.f5697b);
        map.put("cachedSrc", this.f5698c);
        map.put("bytesLoaded", Integer.toString(this.f5699d));
        map.put("totalBytes", Integer.toString(this.f5700e));
        map.put("cacheReady", "0");
        qq.q(this.f, map);
    }
}
