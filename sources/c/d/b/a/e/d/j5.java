package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public class j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile e6 f9021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile t3 f9022b;

    static {
        h4.a();
    }

    public final int a() {
        if (this.f9022b != null) {
            return this.f9022b.g();
        }
        if (this.f9021a != null) {
            return this.f9021a.b();
        }
        return 0;
    }

    public final e6 b(e6 e6Var) {
        if (this.f9021a == null) {
            synchronized (this) {
                if (this.f9021a == null) {
                    try {
                        this.f9021a = e6Var;
                        this.f9022b = t3.f9176c;
                    } catch (e5 unused) {
                        this.f9021a = e6Var;
                        this.f9022b = t3.f9176c;
                    }
                }
            }
        }
        return this.f9021a;
    }

    public final t3 c() {
        if (this.f9022b != null) {
            return this.f9022b;
        }
        synchronized (this) {
            if (this.f9022b != null) {
                return this.f9022b;
            }
            this.f9022b = this.f9021a == null ? t3.f9176c : this.f9021a.a();
            return this.f9022b;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5)) {
            return false;
        }
        j5 j5Var = (j5) obj;
        e6 e6Var = this.f9021a;
        e6 e6Var2 = j5Var.f9021a;
        if (e6Var == null && e6Var2 == null) {
            return c().equals(j5Var.c());
        }
        if (e6Var == null || e6Var2 == null) {
            return e6Var != null ? e6Var.equals(j5Var.b(e6Var.e())) : b(e6Var2.e()).equals(e6Var2);
        }
        return e6Var.equals(e6Var2);
    }

    public int hashCode() {
        return 1;
    }
}
