package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class mq implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6124e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ qq k;

    public mq(qq qqVar, String str, String str2, int i, int i2, long j, long j2, boolean z, int i3, int i4) {
        this.k = qqVar;
        this.f6121b = str;
        this.f6122c = str2;
        this.f6123d = i;
        this.f6124e = i2;
        this.f = j;
        this.g = j2;
        this.h = z;
        this.i = i3;
        this.j = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.f6121b);
        map.put("cachedSrc", this.f6122c);
        map.put("bytesLoaded", Integer.toString(this.f6123d));
        map.put("totalBytes", Integer.toString(this.f6124e));
        map.put("bufferedDuration", Long.toString(this.f));
        map.put("totalDuration", Long.toString(this.g));
        map.put("cacheReady", true != this.h ? "0" : "1");
        map.put("playerCount", Integer.toString(this.i));
        map.put("playerPreparedCount", Integer.toString(this.j));
        qq.q(this.k, map);
    }
}
