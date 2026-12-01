package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class eo0 implements vn0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u21 f4384b;

    public eo0(long j, Context context, yn0 yn0Var, ct ctVar, String str) {
        this.f4383a = j;
        yu yuVarR = ctVar.r();
        Objects.requireNonNull(yuVarR);
        Objects.requireNonNull(context);
        yuVarR.f8636a = context;
        yuVarR.f8638c = new hs2();
        Objects.requireNonNull(str);
        yuVarR.f8637b = str;
        u21 u21VarA = yuVarR.a().g.a();
        this.f4384b = u21VarA;
        u21VarA.U2(new do0(this, yn0Var));
    }

    @Override // c.d.b.a.e.a.vn0
    public final void a() {
        this.f4384b.X0(new c.d.b.a.c.b(null));
    }

    @Override // c.d.b.a.e.a.vn0
    public final void b() {
        this.f4384b.b();
    }

    @Override // c.d.b.a.e.a.vn0
    public final void c(ds2 ds2Var) {
        this.f4384b.T(ds2Var);
    }
}
