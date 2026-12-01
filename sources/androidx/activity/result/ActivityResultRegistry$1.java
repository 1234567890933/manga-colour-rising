package androidx.activity.result;

import b.p.d;
import b.p.e;
import b.p.g;

/* JADX INFO: loaded from: classes.dex */
public class ActivityResultRegistry$1 implements e {
    @Override // b.p.e
    public void d(g gVar, d.a aVar) {
        if (d.a.ON_START.equals(aVar) || d.a.ON_STOP.equals(aVar) || d.a.ON_DESTROY.equals(aVar)) {
            throw null;
        }
    }
}
