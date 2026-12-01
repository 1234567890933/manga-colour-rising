package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f9854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f9855d;

    public z(a aVar, String str, long j) {
        this.f9855d = aVar;
        this.f9853b = str;
        this.f9854c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f9855d;
        String str = this.f9853b;
        long j = this.f9854c;
        aVar.b();
        b.v.c.f(str);
        Integer num = aVar.f9272c.get(str);
        if (num == null) {
            aVar.l().f.b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        k7 k7VarW = aVar.q().w(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            aVar.f9272c.put(str, Integer.valueOf(iIntValue));
            return;
        }
        aVar.f9272c.remove(str);
        Long l = aVar.f9271b.get(str);
        if (l == null) {
            aVar.l().f.a("First ad unit exposure time was never set");
        } else {
            long jLongValue = j - l.longValue();
            aVar.f9271b.remove(str);
            aVar.w(str, jLongValue, k7VarW);
        }
        if (aVar.f9272c.isEmpty()) {
            long j2 = aVar.f9273d;
            if (j2 == 0) {
                aVar.l().f.a("First ad exposure time was never set");
            } else {
                aVar.u(j - j2, k7VarW);
                aVar.f9273d = 0L;
            }
        }
    }
}
