package b.m.b;

/* JADX INFO: loaded from: classes.dex */
public class w0 implements b.t.c, b.p.w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.p.v f1826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.p.h f1827c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b.t.b f1828d = null;

    public w0(m mVar, b.p.v vVar) {
        this.f1826b = vVar;
    }

    @Override // b.p.g
    public b.p.d a() {
        e();
        return this.f1827c;
    }

    public void c(b.p.d.a aVar) {
        b.p.h hVar = this.f1827c;
        hVar.c("handleLifecycleEvent");
        hVar.f(aVar.d());
    }

    @Override // b.t.c
    public b.t.a d() {
        e();
        return this.f1828d.f2095b;
    }

    public void e() {
        if (this.f1827c == null) {
            this.f1827c = new b.p.h(this);
            this.f1828d = new b.t.b(this);
        }
    }

    @Override // b.p.w
    public b.p.v j() {
        e();
        return this.f1826b;
    }
}
