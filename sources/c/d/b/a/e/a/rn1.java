package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class rn1 extends qn1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7136c;

    public /* synthetic */ rn1(String str, boolean z, boolean z2) {
        this.f7134a = str;
        this.f7135b = z;
        this.f7136c = z2;
    }

    @Override // c.d.b.a.e.a.qn1
    public final String a() {
        return this.f7134a;
    }

    @Override // c.d.b.a.e.a.qn1
    public final boolean b() {
        return this.f7135b;
    }

    @Override // c.d.b.a.e.a.qn1
    public final boolean c() {
        return this.f7136c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qn1) {
            qn1 qn1Var = (qn1) obj;
            if (this.f7134a.equals(qn1Var.a()) && this.f7135b == qn1Var.b() && this.f7136c == qn1Var.c()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f7134a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f7135b ? 1237 : 1231)) * 1000003) ^ (true == this.f7136c ? 1231 : 1237);
    }

    public final String toString() {
        String str = this.f7134a;
        boolean z = this.f7135b;
        boolean z2 = this.f7136c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 99);
        sb.append("AdShield2Options{clientVersion=");
        sb.append(str);
        sb.append(", shouldGetAdvertisingId=");
        sb.append(z);
        sb.append(", isGooglePlayServicesAvailable=");
        sb.append(z2);
        sb.append("}");
        return sb.toString();
    }
}
