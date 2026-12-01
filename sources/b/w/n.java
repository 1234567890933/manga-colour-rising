package b.w;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class n extends h {
    public int A;
    public ArrayList<h> y = new ArrayList<>();
    public boolean z = true;
    public boolean B = false;
    public int C = 0;

    public class a extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f2176a;

        public a(n nVar, h hVar) {
            this.f2176a = hVar;
        }

        @Override // b.w.h.d
        public void e(h hVar) {
            this.f2176a.y();
            hVar.v(this);
        }
    }

    public static class b extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n f2177a;

        public b(n nVar) {
            this.f2177a = nVar;
        }

        @Override // b.w.k, b.w.h.d
        public void a(h hVar) {
            n nVar = this.f2177a;
            if (nVar.B) {
                return;
            }
            nVar.F();
            this.f2177a.B = true;
        }

        @Override // b.w.h.d
        public void e(h hVar) {
            n nVar = this.f2177a;
            int i = nVar.A - 1;
            nVar.A = i;
            if (i == 0) {
                nVar.B = false;
                nVar.m();
            }
            hVar.v(this);
        }
    }

    @Override // b.w.h
    public void A(h.c cVar) {
        this.t = cVar;
        this.C |= 8;
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).A(cVar);
        }
    }

    @Override // b.w.h
    public /* bridge */ /* synthetic */ h B(TimeInterpolator timeInterpolator) {
        K(timeInterpolator);
        return this;
    }

    @Override // b.w.h
    public void C(e eVar) {
        this.u = eVar == null ? h.w : eVar;
        this.C |= 4;
        if (this.y != null) {
            for (int i = 0; i < this.y.size(); i++) {
                this.y.get(i).C(eVar);
            }
        }
    }

    @Override // b.w.h
    public void D(m mVar) {
        this.C |= 2;
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).D(mVar);
        }
    }

    @Override // b.w.h
    public h E(long j) {
        this.f2158c = j;
        return this;
    }

    @Override // b.w.h
    public String G(String str) {
        String strG = super.G(str);
        for (int i = 0; i < this.y.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strG);
            sb.append("\n");
            sb.append(this.y.get(i).G(str + "  "));
            strG = sb.toString();
        }
        return strG;
    }

    public n H(h hVar) {
        this.y.add(hVar);
        hVar.j = this;
        long j = this.f2159d;
        if (j >= 0) {
            hVar.z(j);
        }
        if ((this.C & 1) != 0) {
            hVar.B(this.f2160e);
        }
        if ((this.C & 2) != 0) {
            hVar.D(null);
        }
        if ((this.C & 4) != 0) {
            hVar.C(this.u);
        }
        if ((this.C & 8) != 0) {
            hVar.A(this.t);
        }
        return this;
    }

    public h I(int i) {
        if (i < 0 || i >= this.y.size()) {
            return null;
        }
        return this.y.get(i);
    }

    public n J(long j) {
        ArrayList<h> arrayList;
        this.f2159d = j;
        if (j >= 0 && (arrayList = this.y) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.y.get(i).z(j);
            }
        }
        return this;
    }

    public n K(TimeInterpolator timeInterpolator) {
        this.C |= 1;
        ArrayList<h> arrayList = this.y;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.y.get(i).B(timeInterpolator);
            }
        }
        this.f2160e = timeInterpolator;
        return this;
    }

    public n L(int i) {
        if (i == 0) {
            this.z = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException(c.a.a.a.a.r("Invalid parameter for TransitionSet ordering: ", i));
            }
            this.z = false;
        }
        return this;
    }

    @Override // b.w.h
    public h a(h.d dVar) {
        super.a(dVar);
        return this;
    }

    @Override // b.w.h
    public h b(View view) {
        for (int i = 0; i < this.y.size(); i++) {
            this.y.get(i).b(view);
        }
        this.g.add(view);
        return this;
    }

    @Override // b.w.h
    public void d(p pVar) {
        if (s(pVar.f2182b)) {
            for (h hVar : this.y) {
                if (hVar.s(pVar.f2182b)) {
                    hVar.d(pVar);
                    pVar.f2183c.add(hVar);
                }
            }
        }
    }

    @Override // b.w.h
    public void f(p pVar) {
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).f(pVar);
        }
    }

    @Override // b.w.h
    public void g(p pVar) {
        if (s(pVar.f2182b)) {
            for (h hVar : this.y) {
                if (hVar.s(pVar.f2182b)) {
                    hVar.g(pVar);
                    pVar.f2183c.add(hVar);
                }
            }
        }
    }

    @Override // b.w.h
    /* JADX INFO: renamed from: j */
    public h clone() {
        n nVar = (n) super.clone();
        nVar.y = new ArrayList<>();
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            h hVarClone = this.y.get(i).clone();
            nVar.y.add(hVarClone);
            hVarClone.j = nVar;
        }
        return nVar;
    }

    @Override // b.w.h
    public void l(ViewGroup viewGroup, q qVar, q qVar2, ArrayList<p> arrayList, ArrayList<p> arrayList2) {
        long j = this.f2158c;
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            h hVar = this.y.get(i);
            if (j > 0 && (this.z || i == 0)) {
                long j2 = hVar.f2158c;
                if (j2 > 0) {
                    hVar.E(j2 + j);
                } else {
                    hVar.E(j);
                }
            }
            hVar.l(viewGroup, qVar, qVar2, arrayList, arrayList2);
        }
    }

    @Override // b.w.h
    public void u(View view) {
        super.u(view);
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).u(view);
        }
    }

    @Override // b.w.h
    public h v(h.d dVar) {
        super.v(dVar);
        return this;
    }

    @Override // b.w.h
    public h w(View view) {
        for (int i = 0; i < this.y.size(); i++) {
            this.y.get(i).w(view);
        }
        this.g.remove(view);
        return this;
    }

    @Override // b.w.h
    public void x(View view) {
        super.x(view);
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).x(view);
        }
    }

    @Override // b.w.h
    public void y() {
        if (this.y.isEmpty()) {
            F();
            m();
            return;
        }
        b bVar = new b(this);
        Iterator<h> it = this.y.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.A = this.y.size();
        if (this.z) {
            Iterator<h> it2 = this.y.iterator();
            while (it2.hasNext()) {
                it2.next().y();
            }
            return;
        }
        for (int i = 1; i < this.y.size(); i++) {
            this.y.get(i - 1).a(new a(this, this.y.get(i)));
        }
        h hVar = this.y.get(0);
        if (hVar != null) {
            hVar.y();
        }
    }

    @Override // b.w.h
    public /* bridge */ /* synthetic */ h z(long j) {
        J(j);
        return this;
    }
}
