package b.g.b.h;

import b.g.b.h.l.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f1226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f1227e;
    public c f;
    public b.g.b.g i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet<c> f1223a = null;
    public int g = 0;
    public int h = -1;

    public enum a {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public c(d dVar, a aVar) {
        this.f1226d = dVar;
        this.f1227e = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    public boolean a(c cVar, int i, int i2, boolean z) {
        boolean z2;
        if (cVar == null) {
            h();
            return true;
        }
        if (!z) {
            a aVar = a.CENTER_Y;
            a aVar2 = a.CENTER_X;
            a aVar3 = a.BASELINE;
            a aVar4 = cVar.f1227e;
            a aVar5 = this.f1227e;
            if (aVar4 != aVar5) {
                switch (aVar5) {
                    case NONE:
                    case BASELINE:
                    case CENTER_X:
                    case CENTER_Y:
                        z2 = false;
                        break;
                    case LEFT:
                    case RIGHT:
                        z2 = aVar4 == a.LEFT || aVar4 == a.RIGHT;
                        if (cVar.f1226d instanceof f) {
                            if (z2 || aVar4 == aVar2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        break;
                    case TOP:
                    case BOTTOM:
                        boolean z3 = aVar4 == a.TOP || aVar4 == a.BOTTOM;
                        if (!(cVar.f1226d instanceof f)) {
                            z2 = z3;
                        } else if (z3 || aVar4 == aVar) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        break;
                    case CENTER:
                        if (aVar4 == aVar3 || aVar4 == aVar2 || aVar4 == aVar) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        break;
                    default:
                        throw new AssertionError(this.f1227e.name());
                }
            } else if (aVar5 != aVar3 || (cVar.f1226d.y && this.f1226d.y)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return false;
            }
        }
        this.f = cVar;
        if (cVar.f1223a == null) {
            cVar.f1223a = new HashSet<>();
        }
        HashSet<c> hashSet = this.f.f1223a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        if (i > 0) {
            this.g = i;
        } else {
            this.g = 0;
        }
        this.h = i2;
        return true;
    }

    public void b(int i, ArrayList<n> arrayList, n nVar) {
        HashSet<c> hashSet = this.f1223a;
        if (hashSet != null) {
            Iterator<c> it = hashSet.iterator();
            while (it.hasNext()) {
                b.e.a.b(it.next().f1226d, i, arrayList, nVar);
            }
        }
    }

    public int c() {
        if (this.f1225c) {
            return this.f1224b;
        }
        return 0;
    }

    public int d() {
        c cVar;
        if (this.f1226d.c0 == 8) {
            return 0;
        }
        int i = this.h;
        return (i <= -1 || (cVar = this.f) == null || cVar.f1226d.c0 != 8) ? this.g : i;
    }

    public boolean e() {
        c cVar;
        HashSet<c> hashSet = this.f1223a;
        if (hashSet == null) {
            return false;
        }
        for (c cVar2 : hashSet) {
            switch (cVar2.f1227e) {
                case NONE:
                case BASELINE:
                case CENTER:
                case CENTER_X:
                case CENTER_Y:
                    cVar = null;
                    break;
                case LEFT:
                    cVar = cVar2.f1226d.F;
                    break;
                case TOP:
                    cVar = cVar2.f1226d.G;
                    break;
                case RIGHT:
                    cVar = cVar2.f1226d.D;
                    break;
                case BOTTOM:
                    cVar = cVar2.f1226d.E;
                    break;
                default:
                    throw new AssertionError(cVar2.f1227e.name());
            }
            if (cVar.g()) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        HashSet<c> hashSet = this.f1223a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean g() {
        return this.f != null;
    }

    public void h() {
        HashSet<c> hashSet;
        c cVar = this.f;
        if (cVar != null && (hashSet = cVar.f1223a) != null) {
            hashSet.remove(this);
            if (this.f.f1223a.size() == 0) {
                this.f.f1223a = null;
            }
        }
        this.f1223a = null;
        this.f = null;
        this.g = 0;
        this.h = -1;
        this.f1225c = false;
        this.f1224b = 0;
    }

    public void i() {
        b.g.b.g gVar = this.i;
        if (gVar == null) {
            this.i = new b.g.b.g(b.g.b.g.a.UNRESTRICTED);
        } else {
            gVar.c();
        }
    }

    public void j(int i) {
        this.f1224b = i;
        this.f1225c = true;
    }

    public String toString() {
        return this.f1226d.d0 + ":" + this.f1227e.toString();
    }
}
