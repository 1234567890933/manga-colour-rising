package c.d.d.k.k;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e.b f10454c;

    /* JADX INFO: renamed from: c.d.d.k.k.b$b, reason: collision with other inner class name */
    public static final class C0099b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f10455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Long f10456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e.b f10457c;

        @Override // c.d.d.k.k.e.a
        public e a() {
            String str = this.f10456b == null ? " tokenExpirationTimestamp" : "";
            if (str.isEmpty()) {
                return new b(this.f10455a, this.f10456b.longValue(), this.f10457c, null);
            }
            throw new IllegalStateException(c.a.a.a.a.d("Missing required properties:", str));
        }

        @Override // c.d.d.k.k.e.a
        public e.a b(long j) {
            this.f10456b = Long.valueOf(j);
            return this;
        }
    }

    public b(String str, long j, e.b bVar, a aVar) {
        this.f10452a = str;
        this.f10453b = j;
        this.f10454c = bVar;
    }

    @Override // c.d.d.k.k.e
    public e.b b() {
        return this.f10454c;
    }

    @Override // c.d.d.k.k.e
    public String c() {
        return this.f10452a;
    }

    @Override // c.d.d.k.k.e
    public long d() {
        return this.f10453b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        String str = this.f10452a;
        if (str != null ? str.equals(eVar.c()) : eVar.c() == null) {
            if (this.f10453b == eVar.d()) {
                e.b bVar = this.f10454c;
                e.b bVarB = eVar.b();
                if (bVar == null) {
                    if (bVarB == null) {
                        return true;
                    }
                } else if (bVar.equals(bVarB)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f10452a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f10453b;
        int i = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        e.b bVar = this.f10454c;
        return i ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("TokenResult{token=");
        sbJ.append(this.f10452a);
        sbJ.append(", tokenExpirationTimestamp=");
        sbJ.append(this.f10453b);
        sbJ.append(", responseCode=");
        sbJ.append(this.f10454c);
        sbJ.append("}");
        return sbJ.toString();
    }
}
