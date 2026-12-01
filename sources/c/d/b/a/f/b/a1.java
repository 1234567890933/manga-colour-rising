package c.d.b.a.f.b;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f9276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f9277d;

    public a1(a aVar, String str, long j) {
        this.f9277d = aVar;
        this.f9275b = str;
        this.f9276c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map;
        Object objValueOf;
        a aVar = this.f9277d;
        String str = this.f9275b;
        long j = this.f9276c;
        aVar.b();
        b.v.c.f(str);
        if (aVar.f9272c.isEmpty()) {
            aVar.f9273d = j;
        }
        Integer num = aVar.f9272c.get(str);
        if (num != null) {
            map = aVar.f9272c;
            objValueOf = Integer.valueOf(num.intValue() + 1);
        } else if (aVar.f9272c.size() >= 100) {
            aVar.l().i.a("Too many ads visible");
            return;
        } else {
            aVar.f9272c.put(str, 1);
            map = aVar.f9271b;
            objValueOf = Long.valueOf(j);
        }
        map.put(str, objValueOf);
    }
}
