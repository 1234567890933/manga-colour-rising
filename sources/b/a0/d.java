package b.a0;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final d i = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f398e;
    public long f;
    public long g;
    public e h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n f399a = n.NOT_REQUIRED;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f400b = new e();

        public d a() {
            return new d(this);
        }
    }

    public d() {
        this.f394a = n.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new e();
    }

    public d(a aVar) {
        this.f394a = n.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new e();
        this.f395b = false;
        int i2 = Build.VERSION.SDK_INT;
        this.f396c = false;
        this.f394a = aVar.f399a;
        this.f397d = false;
        this.f398e = false;
        if (i2 >= 24) {
            this.h = aVar.f400b;
            this.f = -1L;
            this.g = -1L;
        }
    }

    public d(d dVar) {
        this.f394a = n.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new e();
        this.f395b = dVar.f395b;
        this.f396c = dVar.f396c;
        this.f394a = dVar.f394a;
        this.f397d = dVar.f397d;
        this.f398e = dVar.f398e;
        this.h = dVar.h;
    }

    public boolean a() {
        return this.h.a() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f395b == dVar.f395b && this.f396c == dVar.f396c && this.f397d == dVar.f397d && this.f398e == dVar.f398e && this.f == dVar.f && this.g == dVar.g && this.f394a == dVar.f394a) {
            return this.h.equals(dVar.h);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f394a.hashCode() * 31) + (this.f395b ? 1 : 0)) * 31) + (this.f396c ? 1 : 0)) * 31) + (this.f397d ? 1 : 0)) * 31) + (this.f398e ? 1 : 0)) * 31;
        long j = this.f;
        int i2 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return this.h.hashCode() + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }
}
