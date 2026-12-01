package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ej2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ri2 f4342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cj2 f4343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final td2[] f4345d;

    public ej2(ri2 ri2Var, cj2 cj2Var, Object obj, td2[] td2VarArr) {
        this.f4342a = ri2Var;
        this.f4343b = cj2Var;
        this.f4344c = obj;
        this.f4345d = td2VarArr;
    }

    public final boolean a(ej2 ej2Var, int i) {
        return ej2Var != null && hk2.a(this.f4343b.f3907b[i], ej2Var.f4343b.f3907b[i]) && hk2.a(this.f4345d[i], ej2Var.f4345d[i]);
    }
}
