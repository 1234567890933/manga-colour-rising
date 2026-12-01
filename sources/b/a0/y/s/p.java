package b.a0.y.s;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.a0.t f589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b.a0.f f592e;
    public b.a0.f f;
    public long g;
    public long h;
    public long i;
    public b.a0.d j;
    public int k;
    public b.a0.a l;
    public long m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public b.a0.q r;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b.a0.t f594b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f594b != aVar.f594b) {
                return false;
            }
            return this.f593a.equals(aVar.f593a);
        }

        public int hashCode() {
            return this.f594b.hashCode() + (this.f593a.hashCode() * 31);
        }
    }

    static {
        b.a0.m.e("WorkSpec");
    }

    public p(p pVar) {
        this.f589b = b.a0.t.ENQUEUED;
        b.a0.f fVar = b.a0.f.f405c;
        this.f592e = fVar;
        this.f = fVar;
        this.j = b.a0.d.i;
        this.l = b.a0.a.EXPONENTIAL;
        this.m = 30000L;
        this.p = -1L;
        this.r = b.a0.q.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f588a = pVar.f588a;
        this.f590c = pVar.f590c;
        this.f589b = pVar.f589b;
        this.f591d = pVar.f591d;
        this.f592e = new b.a0.f(pVar.f592e);
        this.f = new b.a0.f(pVar.f);
        this.g = pVar.g;
        this.h = pVar.h;
        this.i = pVar.i;
        this.j = new b.a0.d(pVar.j);
        this.k = pVar.k;
        this.l = pVar.l;
        this.m = pVar.m;
        this.n = pVar.n;
        this.o = pVar.o;
        this.p = pVar.p;
        this.q = pVar.q;
        this.r = pVar.r;
    }

    public p(String str, String str2) {
        this.f589b = b.a0.t.ENQUEUED;
        b.a0.f fVar = b.a0.f.f405c;
        this.f592e = fVar;
        this.f = fVar;
        this.j = b.a0.d.i;
        this.l = b.a0.a.EXPONENTIAL;
        this.m = 30000L;
        this.p = -1L;
        this.r = b.a0.q.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f588a = str;
        this.f590c = str2;
    }

    public long a() {
        long jCurrentTimeMillis;
        long j;
        if (this.f589b == b.a0.t.ENQUEUED && this.k > 0) {
            boolean z = this.l == b.a0.a.LINEAR;
            long j2 = this.m;
            long jScalb = z ? j2 * ((long) this.k) : (long) Math.scalb(j2, this.k - 1);
            j = this.n;
            jCurrentTimeMillis = Math.min(18000000L, jScalb);
        } else {
            if (c()) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long j3 = this.n;
                if (j3 == 0) {
                    j3 = this.g + jCurrentTimeMillis2;
                }
                long j4 = this.i;
                long j5 = this.h;
                if (j4 != j5) {
                    return j3 + j5 + (j3 == 0 ? j4 * (-1) : 0L);
                }
                return j3 + (j3 != 0 ? j5 : 0L);
            }
            jCurrentTimeMillis = this.n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            j = this.g;
        }
        return jCurrentTimeMillis + j;
    }

    public boolean b() {
        return !b.a0.d.i.equals(this.j);
    }

    public boolean c() {
        return this.h != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.g != pVar.g || this.h != pVar.h || this.i != pVar.i || this.k != pVar.k || this.m != pVar.m || this.n != pVar.n || this.o != pVar.o || this.p != pVar.p || this.q != pVar.q || !this.f588a.equals(pVar.f588a) || this.f589b != pVar.f589b || !this.f590c.equals(pVar.f590c)) {
            return false;
        }
        String str = this.f591d;
        if (str == null ? pVar.f591d == null : str.equals(pVar.f591d)) {
            return this.f592e.equals(pVar.f592e) && this.f.equals(pVar.f) && this.j.equals(pVar.j) && this.l == pVar.l && this.r == pVar.r;
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f590c.hashCode() + ((this.f589b.hashCode() + (this.f588a.hashCode() * 31)) * 31)) * 31;
        String str = this.f591d;
        int iHashCode2 = (this.f.hashCode() + ((this.f592e.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31;
        long j = this.g;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.h;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.i;
        int iHashCode3 = (this.l.hashCode() + ((((this.j.hashCode() + ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31)) * 31) + this.k) * 31)) * 31;
        long j4 = this.m;
        int i3 = (iHashCode3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.n;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.o;
        int i5 = (i4 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.p;
        return this.r.hashCode() + ((((i5 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.q ? 1 : 0)) * 31);
    }

    public String toString() {
        return c.a.a.a.a.f(c.a.a.a.a.j("{WorkSpec: "), this.f588a, "}");
    }
}
