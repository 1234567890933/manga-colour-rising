package b.a0.y.q.e;

import android.content.Context;
import android.os.Build;
import b.a0.n;
import b.a0.y.s.p;

/* JADX INFO: loaded from: classes.dex */
public class g extends c<b.a0.y.q.b> {
    public g(Context context, b.a0.y.t.t.a aVar) {
        super(b.a0.y.q.f.g.a(context, aVar).f551c);
    }

    @Override // b.a0.y.q.e.c
    public boolean b(p pVar) {
        n nVar = pVar.j.f394a;
        return nVar == n.UNMETERED || (Build.VERSION.SDK_INT >= 30 && nVar == n.TEMPORARILY_UNMETERED);
    }

    @Override // b.a0.y.q.e.c
    public boolean c(b.a0.y.q.b bVar) {
        b.a0.y.q.b bVar2 = bVar;
        return !bVar2.f524a || bVar2.f526c;
    }
}
