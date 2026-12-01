package b.a0.y.q.e;

import android.content.Context;
import android.os.Build;
import b.a0.n;
import b.a0.y.s.p;

/* JADX INFO: loaded from: classes.dex */
public class d extends c<b.a0.y.q.b> {
    public d(Context context, b.a0.y.t.t.a aVar) {
        super(b.a0.y.q.f.g.a(context, aVar).f551c);
    }

    @Override // b.a0.y.q.e.c
    public boolean b(p pVar) {
        return pVar.j.f394a == n.CONNECTED;
    }

    @Override // b.a0.y.q.e.c
    public boolean c(b.a0.y.q.b bVar) {
        b.a0.y.q.b bVar2 = bVar;
        if (Build.VERSION.SDK_INT >= 26) {
            return (bVar2.f524a && bVar2.f525b) ? false : true;
        }
        return true ^ bVar2.f524a;
    }
}
