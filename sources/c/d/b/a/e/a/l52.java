package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public class l52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b62 f5775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile x32 f5776b;

    static {
        k42.a();
    }

    public final int a() {
        if (this.f5776b != null) {
            return ((u32) this.f5776b).f7618e.length;
        }
        if (this.f5775a != null) {
            return this.f5775a.e();
        }
        return 0;
    }

    public final x32 b() {
        if (this.f5776b != null) {
            return this.f5776b;
        }
        synchronized (this) {
            if (this.f5776b != null) {
                return this.f5776b;
            }
            this.f5776b = this.f5775a == null ? x32.f8300c : this.f5775a.b();
            return this.f5776b;
        }
    }

    public final void c(b62 b62Var) {
        if (this.f5775a != null) {
            return;
        }
        synchronized (this) {
            if (this.f5775a == null) {
                try {
                    this.f5775a = b62Var;
                    this.f5776b = x32.f8300c;
                } catch (j52 unused) {
                    this.f5775a = b62Var;
                    this.f5776b = x32.f8300c;
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l52)) {
            return false;
        }
        l52 l52Var = (l52) obj;
        b62 b62Var = this.f5775a;
        b62 b62Var2 = l52Var.f5775a;
        if (b62Var == null && b62Var2 == null) {
            return b().equals(l52Var.b());
        }
        if (b62Var != null && b62Var2 != null) {
            return b62Var.equals(b62Var2);
        }
        if (b62Var != null) {
            l52Var.c(b62Var.c());
            return b62Var.equals(l52Var.f5775a);
        }
        c(b62Var2.c());
        return this.f5775a.equals(b62Var2);
    }

    public int hashCode() {
        return 1;
    }
}
