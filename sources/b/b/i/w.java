package b.b.i;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class w extends j0 {
    public final /* synthetic */ x.d k;
    public final /* synthetic */ x l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, View view, x.d dVar) {
        super(view);
        this.l = xVar;
        this.k = dVar;
    }

    @Override // b.b.i.j0
    public b.b.h.i.p b() {
        return this.k;
    }

    @Override // b.b.i.j0
    @SuppressLint({"SyntheticAccessor"})
    public boolean c() {
        if (this.l.getInternalPopup().c()) {
            return true;
        }
        this.l.b();
        return true;
    }
}
