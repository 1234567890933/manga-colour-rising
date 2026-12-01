package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class lq implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f5904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f5905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f5906e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ long h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ qq l;

    public lq(qq qqVar, String str, String str2, long j, long j2, long j3, long j4, long j5, boolean z, int i, int i2) {
        this.l = qqVar;
        this.f5903b = str;
        this.f5904c = str2;
        this.f5905d = j;
        this.f5906e = j2;
        this.f = j3;
        this.g = j4;
        this.h = j5;
        this.i = z;
        this.j = i;
        this.k = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.f5903b);
        map.put("cachedSrc", this.f5904c);
        map.put("bufferedDuration", Long.toString(this.f5905d));
        map.put("totalDuration", Long.toString(this.f5906e));
        if (((Boolean) ct2.j.f.a(w2.d1)).booleanValue()) {
            map.put("qoeLoadedBytes", Long.toString(this.f));
            map.put("qoeCachedBytes", Long.toString(this.g));
            map.put("totalBytes", Long.toString(this.h));
            map.put("reportTime", Long.toString(c.d.b.a.a.v.u.B.j.a()));
        }
        map.put("cacheReady", true != this.i ? "0" : "1");
        map.put("playerCount", Integer.toString(this.j));
        map.put("playerPreparedCount", Integer.toString(this.k));
        qq.q(this.l, map);
    }
}
