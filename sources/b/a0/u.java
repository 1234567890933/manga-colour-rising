package b.a0;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AddedAbstractMethod"})
public abstract class u {
    public final p a(v vVar) {
        List listSingletonList = Collections.singletonList(vVar);
        b.a0.y.l lVar = (b.a0.y.l) this;
        if (listSingletonList.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        b.a0.y.g gVar = new b.a0.y.g(lVar, listSingletonList);
        if (gVar.h) {
            m.c().f(b.a0.y.g.j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", gVar.f454e)), new Throwable[0]);
        } else {
            b.a0.y.t.e eVar = new b.a0.y.t.e(gVar);
            ((b.a0.y.t.t.b) gVar.f450a.f468d).f690a.execute(eVar);
            gVar.i = eVar.f614c;
        }
        return gVar.i;
    }
}
