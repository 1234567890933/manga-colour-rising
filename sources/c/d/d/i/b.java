package c.d.d.i;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f10405a;

    public b(Context context) {
        d dVar;
        synchronized (d.class) {
            if (d.f10410b == null) {
                d.f10410b = new d(context);
            }
            dVar = d.f10410b;
        }
        this.f10405a = dVar;
    }

    @Override // c.d.d.i.c
    public c.a a(String str) {
        boolean zA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zA2 = this.f10405a.a(str, jCurrentTimeMillis);
        d dVar = this.f10405a;
        synchronized (dVar) {
            zA = dVar.a("fire-global", jCurrentTimeMillis);
        }
        if (zA2 && zA) {
            return c.a.COMBINED;
        }
        if (zA) {
            return c.a.GLOBAL;
        }
        return zA2 ? c.a.SDK : c.a.NONE;
    }
}
