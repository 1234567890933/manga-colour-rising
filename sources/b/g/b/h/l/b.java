package b.g.b.h.l;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<b.g.b.h.d> f1242a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f1243b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.g.b.h.e f1244c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b.g.b.h.d.a f1245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b.g.b.h.d.a f1246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1249e;
        public int f;
        public int g;
        public boolean h;
        public boolean i;
        public int j;
    }

    /* JADX INFO: renamed from: b.g.b.h.l.b$b, reason: collision with other inner class name */
    public interface InterfaceC0020b {
    }

    public b(b.g.b.h.e eVar) {
        this.f1244c = eVar;
    }

    public final boolean a(InterfaceC0020b interfaceC0020b, b.g.b.h.d dVar, int i) {
        b.g.b.h.d.a aVar = b.g.b.h.d.a.FIXED;
        this.f1243b.f1245a = dVar.m();
        this.f1243b.f1246b = dVar.q();
        this.f1243b.f1247c = dVar.r();
        this.f1243b.f1248d = dVar.l();
        a aVar2 = this.f1243b;
        aVar2.i = false;
        aVar2.j = i;
        b.g.b.h.d.a aVar3 = aVar2.f1245a;
        b.g.b.h.d.a aVar4 = b.g.b.h.d.a.MATCH_CONSTRAINT;
        boolean z = aVar3 == aVar4;
        boolean z2 = aVar2.f1246b == aVar4;
        boolean z3 = z && dVar.S > 0.0f;
        boolean z4 = z2 && dVar.S > 0.0f;
        if (z3 && dVar.n[0] == 4) {
            aVar2.f1245a = aVar;
        }
        if (z4 && dVar.n[1] == 4) {
            aVar2.f1246b = aVar;
        }
        ((ConstraintLayout.b) interfaceC0020b).b(dVar, aVar2);
        dVar.M(this.f1243b.f1249e);
        dVar.H(this.f1243b.f);
        a aVar5 = this.f1243b;
        dVar.y = aVar5.h;
        dVar.E(aVar5.g);
        a aVar6 = this.f1243b;
        aVar6.j = 0;
        return aVar6.i;
    }

    public final void b(b.g.b.h.e eVar, int i, int i2) {
        int i3 = eVar.X;
        int i4 = eVar.Y;
        eVar.K(0);
        eVar.J(0);
        eVar.Q = i;
        int i5 = eVar.X;
        if (i < i5) {
            eVar.Q = i5;
        }
        eVar.R = i2;
        int i6 = eVar.Y;
        if (i2 < i6) {
            eVar.R = i6;
        }
        eVar.K(i3);
        eVar.J(i4);
        this.f1244c.P();
    }

    public void c(b.g.b.h.e eVar) {
        this.f1242a.clear();
        int size = eVar.l0.size();
        for (int i = 0; i < size; i++) {
            b.g.b.h.d dVar = eVar.l0.get(i);
            b.g.b.h.d.a aVarM = dVar.m();
            b.g.b.h.d.a aVar = b.g.b.h.d.a.MATCH_CONSTRAINT;
            if (aVarM == aVar || dVar.q() == aVar) {
                this.f1242a.add(dVar);
            }
        }
        eVar.W();
    }
}
