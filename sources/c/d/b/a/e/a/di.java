package c.d.b.a.e.a;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class di implements Callable<ci> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f4112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fi f4113b;

    public di(fi fiVar, Context context) {
        this.f4113b = fiVar;
        this.f4112a = context;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0038  */
    @Override // java.util.concurrent.Callable
    public final ci call() {
        ci ciVarA;
        ei eiVar = this.f4113b.f4559a.get(this.f4112a);
        if (eiVar != null) {
            if (y3.f8475a.d().longValue() + eiVar.f4333a < c.d.b.a.a.v.u.B.j.a()) {
                ciVarA = new bi(this.f4112a).a();
            } else {
                ciVarA = new bi(this.f4112a, eiVar.f4334b).a();
            }
        } else {
            ciVarA = new bi(this.f4112a).a();
        }
        this.f4113b.f4559a.put(this.f4112a, new ei(ciVarA));
        return ciVarA;
    }
}
