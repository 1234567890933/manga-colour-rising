package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class qh2 implements oi2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oi2[] f6879b;

    public qh2(oi2[] oi2VarArr) {
        this.f6879b = oi2VarArr;
    }

    @Override // c.d.b.a.e.a.oi2
    public final boolean a(long j) {
        boolean zA;
        boolean z = false;
        do {
            long jZza = zza();
            if (jZza == Long.MIN_VALUE) {
                break;
            }
            zA = false;
            for (oi2 oi2Var : this.f6879b) {
                if (oi2Var.zza() == jZza) {
                    zA |= oi2Var.a(j);
                }
            }
            z |= zA;
        } while (zA);
        return true == z;
    }

    @Override // c.d.b.a.e.a.oi2
    public final long zza() {
        long jMin = Long.MAX_VALUE;
        for (oi2 oi2Var : this.f6879b) {
            long jZza = oi2Var.zza();
            if (jZza != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZza);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }
}
