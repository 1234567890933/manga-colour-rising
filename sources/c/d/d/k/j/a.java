package c.d.d.k.j;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.a f10429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10431e;
    public final long f;
    public final long g;
    public final String h;

    public static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f10432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c.a f10433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f10434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f10435d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f10436e;
        public Long f;
        public String g;

        public b() {
        }

        public b(d dVar, C0097a c0097a) {
            a aVar = (a) dVar;
            this.f10432a = aVar.f10428b;
            this.f10433b = aVar.f10429c;
            this.f10434c = aVar.f10430d;
            this.f10435d = aVar.f10431e;
            this.f10436e = Long.valueOf(aVar.f);
            this.f = Long.valueOf(aVar.g);
            this.g = aVar.h;
        }

        @Override // c.d.d.k.j.d.a
        public d a() {
            String strD = this.f10433b == null ? " registrationStatus" : "";
            if (this.f10436e == null) {
                strD = c.a.a.a.a.d(strD, " expiresInSecs");
            }
            if (this.f == null) {
                strD = c.a.a.a.a.d(strD, " tokenCreationEpochInSecs");
            }
            if (strD.isEmpty()) {
                return new a(this.f10432a, this.f10433b, this.f10434c, this.f10435d, this.f10436e.longValue(), this.f.longValue(), this.g, null);
            }
            throw new IllegalStateException(c.a.a.a.a.d("Missing required properties:", strD));
        }

        @Override // c.d.d.k.j.d.a
        public d.a b(c.a aVar) {
            Objects.requireNonNull(aVar, "Null registrationStatus");
            this.f10433b = aVar;
            return this;
        }

        public d.a c(long j) {
            this.f10436e = Long.valueOf(j);
            return this;
        }

        public d.a d(long j) {
            this.f = Long.valueOf(j);
            return this;
        }
    }

    public a(String str, c.a aVar, String str2, String str3, long j, long j2, String str4, C0097a c0097a) {
        this.f10428b = str;
        this.f10429c = aVar;
        this.f10430d = str2;
        this.f10431e = str3;
        this.f = j;
        this.g = j2;
        this.h = str4;
    }

    @Override // c.d.d.k.j.d
    public String a() {
        return this.f10430d;
    }

    @Override // c.d.d.k.j.d
    public long b() {
        return this.f;
    }

    @Override // c.d.d.k.j.d
    public String c() {
        return this.f10428b;
    }

    @Override // c.d.d.k.j.d
    public String d() {
        return this.h;
    }

    @Override // c.d.d.k.j.d
    public String e() {
        return this.f10431e;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str3 = this.f10428b;
        if (str3 != null ? str3.equals(dVar.c()) : dVar.c() == null) {
            if (this.f10429c.equals(dVar.f()) && ((str = this.f10430d) != null ? str.equals(dVar.a()) : dVar.a() == null) && ((str2 = this.f10431e) != null ? str2.equals(dVar.e()) : dVar.e() == null) && this.f == dVar.b() && this.g == dVar.g()) {
                String str4 = this.h;
                String strD = dVar.d();
                if (str4 == null) {
                    if (strD == null) {
                        return true;
                    }
                } else if (str4.equals(strD)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // c.d.d.k.j.d
    public c.a f() {
        return this.f10429c;
    }

    @Override // c.d.d.k.j.d
    public long g() {
        return this.g;
    }

    public int hashCode() {
        String str = this.f10428b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f10429c.hashCode()) * 1000003;
        String str2 = this.f10430d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f10431e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f;
        int i = (iHashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.g;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.h;
        return i2 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // c.d.d.k.j.d
    public d.a i() {
        return new b(this, null);
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("PersistedInstallationEntry{firebaseInstallationId=");
        sbJ.append(this.f10428b);
        sbJ.append(", registrationStatus=");
        sbJ.append(this.f10429c);
        sbJ.append(", authToken=");
        sbJ.append(this.f10430d);
        sbJ.append(", refreshToken=");
        sbJ.append(this.f10431e);
        sbJ.append(", expiresInSecs=");
        sbJ.append(this.f);
        sbJ.append(", tokenCreationEpochInSecs=");
        sbJ.append(this.g);
        sbJ.append(", fisError=");
        return c.a.a.a.a.f(sbJ, this.h, "}");
    }
}
