package c.d.b.a.e.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class oq implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f6530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qq f6531e;

    public oq(qq qqVar, String str, String str2, long j) {
        this.f6531e = qqVar;
        this.f6528b = str;
        this.f6529c = str2;
        this.f6530d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheComplete");
        map.put("src", this.f6528b);
        map.put("cachedSrc", this.f6529c);
        map.put("totalDuration", Long.toString(this.f6530d));
        qq.q(this.f6531e, map);
    }
}
