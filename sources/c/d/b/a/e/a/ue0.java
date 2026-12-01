package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ue0 {
    public static final ue0 h = new ue0(new te0());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f6 f7668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d6 f7669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r6 f7670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o6 f7671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ca f7672e;
    public final b.f.h<String, l6> f;
    public final b.f.h<String, i6> g;

    public ue0(te0 te0Var) {
        this.f7668a = te0Var.f7468a;
        this.f7669b = te0Var.f7469b;
        this.f7670c = te0Var.f7470c;
        this.f = new b.f.h<>(te0Var.f);
        this.g = new b.f.h<>(te0Var.g);
        this.f7671d = te0Var.f7471d;
        this.f7672e = te0Var.f7472e;
    }

    public final i6 a(String str) {
        return this.g.getOrDefault(str, null);
    }
}
