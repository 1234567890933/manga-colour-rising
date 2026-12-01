package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9548e;
    public final long f;
    public final long g;
    public final Long h;
    public final Long i;
    public final Long j;
    public final Boolean k;

    public l(String str, String str2, long j) {
        this(str, str2, 0L, 0L, 0L, j, 0L, null, null, null, null);
    }

    public l(String str, String str2, long j, long j2, long j3, long j4, long j5, Long l, Long l2, Long l3, Boolean bool) {
        b.v.c.f(str);
        b.v.c.f(str2);
        b.v.c.b(j >= 0);
        b.v.c.b(j2 >= 0);
        b.v.c.b(j3 >= 0);
        b.v.c.b(j5 >= 0);
        this.f9544a = str;
        this.f9545b = str2;
        this.f9546c = j;
        this.f9547d = j2;
        this.f9548e = j3;
        this.f = j4;
        this.g = j5;
        this.h = l;
        this.i = l2;
        this.j = l3;
        this.k = bool;
    }

    public final l a(long j) {
        return new l(this.f9544a, this.f9545b, this.f9546c, this.f9547d, this.f9548e, j, this.g, this.h, this.i, this.j, this.k);
    }

    public final l b(long j, long j2) {
        return new l(this.f9544a, this.f9545b, this.f9546c, this.f9547d, this.f9548e, this.f, j, Long.valueOf(j2), this.i, this.j, this.k);
    }

    public final l c(Long l, Long l2, Boolean bool) {
        return new l(this.f9544a, this.f9545b, this.f9546c, this.f9547d, this.f9548e, this.f, this.g, this.h, l, l2, (bool == null || bool.booleanValue()) ? bool : null);
    }
}
