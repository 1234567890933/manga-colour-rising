package c.d.b.a.e.a;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ee extends ld {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.a.d.h f4308b;

    public ee(c.d.a.d.h hVar) {
        this.f4308b = hVar;
    }

    @Override // c.d.b.a.e.a.md
    public final float C() {
        Objects.requireNonNull(this.f4308b);
        return 0.0f;
    }

    @Override // c.d.b.a.e.a.md
    public final float Q() {
        Objects.requireNonNull(this.f4308b);
        return 0.0f;
    }

    @Override // c.d.b.a.e.a.md
    public final void R(c.d.b.a.c.a aVar) {
        c.d.a.d.h hVar = this.f4308b;
        Objects.requireNonNull(hVar);
    }

    @Override // c.d.b.a.e.a.md
    public final String c() {
        return this.f4308b.f2937a;
    }

    @Override // c.d.b.a.e.a.md
    public final List d() {
        List<c.d.b.a.a.t.c> list = this.f4308b.f2938b;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (c.d.b.a.a.t.c cVar : list) {
                arrayList.add(new y4(cVar.a(), cVar.c(), cVar.b(), cVar.d(), cVar.e()));
            }
        }
        return arrayList;
    }

    @Override // c.d.b.a.e.a.md
    public final l5 f() {
        c.d.b.a.a.t.c cVar = this.f4308b.f2940d;
        if (cVar != null) {
            return new y4(cVar.a(), cVar.c(), cVar.b(), cVar.d(), cVar.e());
        }
        return null;
    }

    @Override // c.d.b.a.e.a.md
    public final String g() {
        return this.f4308b.f2939c;
    }

    @Override // c.d.b.a.e.a.md
    public final String h() {
        return this.f4308b.f;
    }

    @Override // c.d.b.a.e.a.md
    public final String i() {
        return this.f4308b.f2941e;
    }

    @Override // c.d.b.a.e.a.md
    public final double j() {
        Double d2 = this.f4308b.g;
        if (d2 != null) {
            return d2.doubleValue();
        }
        return -1.0d;
    }

    @Override // c.d.b.a.e.a.md
    public final String k() {
        return this.f4308b.h;
    }

    @Override // c.d.b.a.e.a.md
    public final c.d.b.a.c.a l() {
        Objects.requireNonNull(this.f4308b);
        return null;
    }

    @Override // c.d.b.a.e.a.md
    public final void l1(c.d.b.a.c.a aVar, c.d.b.a.c.a aVar2, c.d.b.a.c.a aVar3) {
        c.d.a.d.h hVar = this.f4308b;
        View view = (View) c.d.b.a.c.b.J1(aVar);
        Objects.requireNonNull(hVar);
        if (view instanceof c.d.b.a.a.t.l) {
            throw null;
        }
        if (c.d.b.a.a.t.j.f3001a.get(view) != null) {
            throw null;
        }
    }

    @Override // c.d.b.a.e.a.md
    public final String m() {
        return this.f4308b.i;
    }

    @Override // c.d.b.a.e.a.md
    public final c.d.b.a.c.a n() {
        Objects.requireNonNull(this.f4308b);
        return null;
    }

    @Override // c.d.b.a.e.a.md
    public final boolean o() {
        return this.f4308b.m;
    }

    @Override // c.d.b.a.e.a.md
    public final void o2(c.d.b.a.c.a aVar) {
        c.d.a.d.h hVar = this.f4308b;
        Objects.requireNonNull(hVar);
    }

    @Override // c.d.b.a.e.a.md
    public final a1 p() {
        a1 a1Var;
        c.d.b.a.a.q qVar = this.f4308b.j;
        if (qVar == null) {
            return null;
        }
        synchronized (qVar.f2979a) {
            a1Var = qVar.f2980b;
        }
        return a1Var;
    }

    @Override // c.d.b.a.e.a.md
    public final boolean q() {
        return this.f4308b.n;
    }

    @Override // c.d.b.a.e.a.md
    public final Bundle r() {
        return this.f4308b.l;
    }

    @Override // c.d.b.a.e.a.md
    public final f5 u() {
        return null;
    }

    @Override // c.d.b.a.e.a.md
    public final float v() {
        Objects.requireNonNull(this.f4308b);
        return 0.0f;
    }

    @Override // c.d.b.a.e.a.md
    public final void y() {
        Objects.requireNonNull(this.f4308b);
    }

    @Override // c.d.b.a.e.a.md
    public final c.d.b.a.c.a z() {
        Object obj = this.f4308b.k;
        if (obj == null) {
            return null;
        }
        return new c.d.b.a.c.b(obj);
    }
}
