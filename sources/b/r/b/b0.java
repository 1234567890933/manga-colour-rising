package b.r.b;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.f.h<RecyclerView.a0, a> f1922a = new b.f.h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.f.e<RecyclerView.a0> f1923b = new b.f.e<>();

    public static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static b.i.i.c<a> f1924d = new b.i.i.d(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.j.c f1926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public RecyclerView.j.c f1927c;

        public static a a() {
            a aVarB = f1924d.b();
            return aVarB == null ? new a() : aVarB;
        }

        public static void b(a aVar) {
            aVar.f1925a = 0;
            aVar.f1926b = null;
            aVar.f1927c = null;
            f1924d.a(aVar);
        }
    }

    public interface b {
    }

    public void a(RecyclerView.a0 a0Var) {
        a orDefault = this.f1922a.getOrDefault(a0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f1922a.put(a0Var, orDefault);
        }
        orDefault.f1925a |= 1;
    }

    public void b(RecyclerView.a0 a0Var, RecyclerView.j.c cVar) {
        a orDefault = this.f1922a.getOrDefault(a0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f1922a.put(a0Var, orDefault);
        }
        orDefault.f1927c = cVar;
        orDefault.f1925a |= 8;
    }

    public void c(RecyclerView.a0 a0Var, RecyclerView.j.c cVar) {
        a orDefault = this.f1922a.getOrDefault(a0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f1922a.put(a0Var, orDefault);
        }
        orDefault.f1926b = cVar;
        orDefault.f1925a |= 4;
    }

    public boolean d(RecyclerView.a0 a0Var) {
        a orDefault = this.f1922a.getOrDefault(a0Var, null);
        return (orDefault == null || (orDefault.f1925a & 1) == 0) ? false : true;
    }

    public final RecyclerView.j.c e(RecyclerView.a0 a0Var, int i) {
        a aVarL;
        RecyclerView.j.c cVar;
        int iE = this.f1922a.e(a0Var);
        if (iE >= 0 && (aVarL = this.f1922a.l(iE)) != null) {
            int i2 = aVarL.f1925a;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                aVarL.f1925a = i3;
                if (i == 4) {
                    cVar = aVarL.f1926b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarL.f1927c;
                }
                if ((i3 & 12) == 0) {
                    this.f1922a.j(iE);
                    a.b(aVarL);
                }
                return cVar;
            }
        }
        return null;
    }

    public void f(RecyclerView.a0 a0Var) {
        a orDefault = this.f1922a.getOrDefault(a0Var, null);
        if (orDefault == null) {
            return;
        }
        orDefault.f1925a &= -2;
    }

    public void g(RecyclerView.a0 a0Var) {
        for (int iH = this.f1923b.h() - 1; iH >= 0; iH--) {
            if (a0Var == this.f1923b.i(iH)) {
                b.f.e<RecyclerView.a0> eVar = this.f1923b;
                Object[] objArr = eVar.f1156d;
                Object obj = objArr[iH];
                Object obj2 = b.f.e.f;
                if (obj == obj2) {
                    break;
                }
                objArr[iH] = obj2;
                eVar.f1154b = true;
                break;
            }
        }
        a aVarRemove = this.f1922a.remove(a0Var);
        if (aVarRemove != null) {
            a.b(aVarRemove);
        }
    }
}
