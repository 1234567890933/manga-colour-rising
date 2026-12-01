package b.g.b.h.l;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class n {
    public static int f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1270c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<b.g.b.h.d> f1268a = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<a> f1271d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1272e = -1;

    public class a {
        public a(n nVar, b.g.b.h.d dVar, b.g.b.d dVar2, int i) {
            new WeakReference(dVar);
            dVar2.o(dVar.D);
            dVar2.o(dVar.E);
            dVar2.o(dVar.F);
            dVar2.o(dVar.G);
            dVar2.o(dVar.H);
        }
    }

    public n(int i) {
        this.f1269b = -1;
        this.f1270c = 0;
        int i2 = f;
        f = i2 + 1;
        this.f1269b = i2;
        this.f1270c = i;
    }

    public boolean a(b.g.b.h.d dVar) {
        if (this.f1268a.contains(dVar)) {
            return false;
        }
        this.f1268a.add(dVar);
        return true;
    }

    public void b(ArrayList<n> arrayList) {
        int size = this.f1268a.size();
        if (this.f1272e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                n nVar = arrayList.get(i);
                if (this.f1272e == nVar.f1269b) {
                    d(this.f1270c, nVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c(b.g.b.d dVar, int i) {
        int iO;
        b.g.b.h.c cVar;
        if (this.f1268a.size() == 0) {
            return 0;
        }
        ArrayList<b.g.b.h.d> arrayList = this.f1268a;
        b.g.b.h.e eVar = (b.g.b.h.e) arrayList.get(0).P;
        dVar.u();
        eVar.d(dVar, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList.get(i2).d(dVar, false);
        }
        if (i == 0 && eVar.t0 > 0) {
            b.e.a.a(eVar, dVar, arrayList, 0);
        }
        if (i == 1 && eVar.u0 > 0) {
            b.e.a.a(eVar, dVar, arrayList, 1);
        }
        try {
            dVar.q();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f1271d = new ArrayList<>();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.f1271d.add(new a(this, arrayList.get(i3), dVar, i));
        }
        if (i == 0) {
            iO = dVar.o(eVar.D);
            cVar = eVar.F;
        } else {
            iO = dVar.o(eVar.E);
            cVar = eVar.G;
        }
        int iO2 = dVar.o(cVar);
        dVar.u();
        return iO2 - iO;
    }

    public void d(int i, n nVar) {
        for (b.g.b.h.d dVar : this.f1268a) {
            nVar.a(dVar);
            if (i == 0) {
                dVar.j0 = nVar.f1269b;
            } else {
                dVar.k0 = nVar.f1269b;
            }
        }
        this.f1272e = nVar.f1269b;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i = this.f1270c;
        if (i == 0) {
            str = "Horizontal";
        } else if (i == 1) {
            str = "Vertical";
        } else {
            str = i == 2 ? "Both" : "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        sb.append(this.f1269b);
        sb.append("] <");
        String string = sb.toString();
        Iterator<b.g.b.h.d> it = this.f1268a.iterator();
        while (it.hasNext()) {
            string = string + " " + it.next().d0;
        }
        return c.a.a.a.a.d(string, " >");
    }
}
