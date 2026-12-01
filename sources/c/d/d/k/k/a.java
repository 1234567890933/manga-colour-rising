package c.d.d.k.k;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f10450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d.a f10451e;

    public a(String str, String str2, String str3, e eVar, d.a aVar, C0098a c0098a) {
        this.f10447a = str;
        this.f10448b = str2;
        this.f10449c = str3;
        this.f10450d = eVar;
        this.f10451e = aVar;
    }

    @Override // c.d.d.k.k.d
    public e a() {
        return this.f10450d;
    }

    @Override // c.d.d.k.k.d
    public String b() {
        return this.f10448b;
    }

    @Override // c.d.d.k.k.d
    public String c() {
        return this.f10449c;
    }

    @Override // c.d.d.k.k.d
    public d.a d() {
        return this.f10451e;
    }

    @Override // c.d.d.k.k.d
    public String e() {
        return this.f10447a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f10447a;
        if (str != null ? str.equals(dVar.e()) : dVar.e() == null) {
            String str2 = this.f10448b;
            if (str2 != null ? str2.equals(dVar.b()) : dVar.b() == null) {
                String str3 = this.f10449c;
                if (str3 != null ? str3.equals(dVar.c()) : dVar.c() == null) {
                    e eVar = this.f10450d;
                    if (eVar != null ? eVar.equals(dVar.a()) : dVar.a() == null) {
                        d.a aVar = this.f10451e;
                        d.a aVarD = dVar.d();
                        if (aVar == null) {
                            if (aVarD == null) {
                                return true;
                            }
                        } else if (aVar.equals(aVarD)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f10447a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f10448b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f10449c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        e eVar = this.f10450d;
        int iHashCode4 = (iHashCode3 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        d.a aVar = this.f10451e;
        return iHashCode4 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("InstallationResponse{uri=");
        sbJ.append(this.f10447a);
        sbJ.append(", fid=");
        sbJ.append(this.f10448b);
        sbJ.append(", refreshToken=");
        sbJ.append(this.f10449c);
        sbJ.append(", authToken=");
        sbJ.append(this.f10450d);
        sbJ.append(", responseCode=");
        sbJ.append(this.f10451e);
        sbJ.append("}");
        return sbJ.toString();
    }
}
