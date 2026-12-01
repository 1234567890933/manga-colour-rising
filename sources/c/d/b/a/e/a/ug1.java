package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ug1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wf1 f7686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zf1 f7687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final uu0 f7688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final el1 f7689d;

    public ug1(uu0 uu0Var, el1 el1Var, wf1 wf1Var, zf1 zf1Var) {
        this.f7686a = wf1Var;
        this.f7687b = zf1Var;
        this.f7688c = uu0Var;
        this.f7689d = el1Var;
    }

    public final void a(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            c(it.next(), 2);
        }
    }

    public final void b(List<String> list, int i) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            c(it.next(), i);
        }
    }

    public final void c(String str, int i) {
        if (!this.f7686a.d0) {
            el1 el1Var = this.f7689d;
            el1Var.f4355a.execute(new dl1(el1Var, str));
        } else {
            xu0 xu0Var = new xu0(c.d.b.a.a.v.u.B.j.a(), this.f7687b.f8746b, str, i);
            uu0 uu0Var = this.f7688c;
            uu0Var.a(new su0(uu0Var, xu0Var));
        }
    }
}
