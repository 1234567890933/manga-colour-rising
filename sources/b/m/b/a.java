package b.m.b;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k0 implements c0.l {
    public final c0 p;
    public boolean q;
    public int r;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(c0 c0Var) {
        y yVarK = c0Var.K();
        z<?> zVar = c0Var.q;
        super(yVarK, zVar != null ? zVar.f1857c.getClassLoader() : null);
        this.r = -1;
        this.p = c0Var;
    }

    @Override // b.m.b.c0.l
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (c0.N(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        c0 c0Var = this.p;
        if (c0Var.f1671d == null) {
            c0Var.f1671d = new ArrayList<>();
        }
        c0Var.f1671d.add(this);
        return true;
    }

    @Override // b.m.b.k0
    public int c() {
        return g(false);
    }

    @Override // b.m.b.k0
    public void d(int i, m mVar, String str, int i2) {
        Class<?> cls = mVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            StringBuilder sbJ = c.a.a.a.a.j("Fragment ");
            sbJ.append(cls.getCanonicalName());
            sbJ.append(" must be a public static class to be  properly recreated from instance state.");
            throw new IllegalStateException(sbJ.toString());
        }
        if (str != null) {
            String str2 = mVar.y;
            if (str2 != null && !str.equals(str2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Can't change tag of fragment ");
                sb.append(mVar);
                sb.append(": was ");
                throw new IllegalStateException(c.a.a.a.a.g(sb, mVar.y, " now ", str));
            }
            mVar.y = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + mVar + " with tag " + str + " to container view with no id");
            }
            int i3 = mVar.w;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + mVar + ": was " + mVar.w + " now " + i);
            }
            mVar.w = i;
            mVar.x = i;
        }
        b(new k0.a(i2, mVar));
        mVar.s = this.p;
    }

    public void f(int i) {
        if (this.g) {
            if (c0.N(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.f1732a.size();
            for (int i2 = 0; i2 < size; i2++) {
                k0.a aVar = this.f1732a.get(i2);
                m mVar = aVar.f1738b;
                if (mVar != null) {
                    mVar.r += i;
                    if (c0.N(2)) {
                        StringBuilder sbJ = c.a.a.a.a.j("Bump nesting of ");
                        sbJ.append(aVar.f1738b);
                        sbJ.append(" to ");
                        sbJ.append(aVar.f1738b.r);
                        Log.v("FragmentManager", sbJ.toString());
                    }
                }
            }
        }
    }

    public int g(boolean z) {
        if (this.q) {
            throw new IllegalStateException("commit already called");
        }
        if (c0.N(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new x0("FragmentManager"));
            h("  ", printWriter, true);
            printWriter.close();
        }
        this.q = true;
        this.r = this.g ? this.p.i.getAndIncrement() : -1;
        this.p.A(this, z);
        return this.r;
    }

    public void h(String str, PrintWriter printWriter, boolean z) {
        String string;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.q);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.f1733b != 0 || this.f1734c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1733b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1734c));
            }
            if (this.f1735d != 0 || this.f1736e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1735d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1736e));
            }
            if (this.i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        if (this.f1732a.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f1732a.size();
        for (int i = 0; i < size; i++) {
            k0.a aVar = this.f1732a.get(i);
            switch (aVar.f1737a) {
                case 0:
                    string = "NULL";
                    break;
                case 1:
                    string = "ADD";
                    break;
                case 2:
                    string = "REPLACE";
                    break;
                case 3:
                    string = "REMOVE";
                    break;
                case 4:
                    string = "HIDE";
                    break;
                case 5:
                    string = "SHOW";
                    break;
                case 6:
                    string = "DETACH";
                    break;
                case 7:
                    string = "ATTACH";
                    break;
                case 8:
                    string = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    string = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    string = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    StringBuilder sbJ = c.a.a.a.a.j("cmd=");
                    sbJ.append(aVar.f1737a);
                    string = sbJ.toString();
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(string);
            printWriter.print(" ");
            printWriter.println(aVar.f1738b);
            if (z) {
                if (aVar.f1739c != 0 || aVar.f1740d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f1739c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f1740d));
                }
                if (aVar.f1741e != 0 || aVar.f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f1741e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f));
                }
            }
        }
    }

    public void i() {
        c0 c0Var;
        int size = this.f1732a.size();
        for (int i = 0; i < size; i++) {
            k0.a aVar = this.f1732a.get(i);
            m mVar = aVar.f1738b;
            if (mVar != null) {
                mVar.v0(false);
                int i2 = this.f;
                if (mVar.I != null || i2 != 0) {
                    mVar.f();
                    mVar.I.h = i2;
                }
                ArrayList<String> arrayList = this.m;
                ArrayList<String> arrayList2 = this.n;
                mVar.f();
                m.b bVar = mVar.I;
                bVar.i = arrayList;
                bVar.j = arrayList2;
            }
            switch (aVar.f1737a) {
                case 1:
                    mVar.p0(aVar.f1739c, aVar.f1740d, aVar.f1741e, aVar.f);
                    this.p.c0(mVar, false);
                    this.p.a(mVar);
                    continue;
                    break;
                case 2:
                default:
                    StringBuilder sbJ = c.a.a.a.a.j("Unknown cmd: ");
                    sbJ.append(aVar.f1737a);
                    throw new IllegalArgumentException(sbJ.toString());
                case 3:
                    mVar.p0(aVar.f1739c, aVar.f1740d, aVar.f1741e, aVar.f);
                    this.p.X(mVar);
                    continue;
                    break;
                case 4:
                    mVar.p0(aVar.f1739c, aVar.f1740d, aVar.f1741e, aVar.f);
                    this.p.M(mVar);
                    continue;
                    break;
                case 5:
                    mVar.p0(aVar.f1739c, aVar.f1740d, aVar.f1741e, aVar.f);
                    this.p.c0(mVar, false);
                    this.p.g0(mVar);
                    continue;
                    break;
                case 6:
                    mVar.p0(aVar.f1739c, aVar.f1740d, aVar.f1741e, aVar.f);
                    this.p.j(mVar);
                    continue;
                    break;
                case 7:
                    mVar.p0(aVar.f1739c, aVar.f1740d, aVar.f1741e, aVar.f);
                    this.p.c0(mVar, false);
                    this.p.c(mVar);
                    continue;
                    break;
                case 8:
                    c0Var = this.p;
                    break;
                case 9:
                    c0Var = this.p;
                    mVar = null;
                    break;
                case 10:
                    this.p.d0(mVar, aVar.h);
                    continue;
                    break;
            }
            c0Var.e0(mVar);
        }
    }

    public void j(boolean z) {
        c0 c0Var;
        for (int size = this.f1732a.size() - 1; size >= 0; size--) {
            k0.a aVar = this.f1732a.get(size);
            m mVar = aVar.f1738b;
            if (mVar != null) {
                mVar.v0(true);
                int i = this.f;
                int i2 = 8194;
                if (i != 4097) {
                    i2 = i != 4099 ? i != 8194 ? 0 : 4097 : 4099;
                }
                if (mVar.I != null || i2 != 0) {
                    mVar.f();
                    mVar.I.h = i2;
                }
                ArrayList<String> arrayList = this.n;
                ArrayList<String> arrayList2 = this.m;
                mVar.f();
                m.b bVar = mVar.I;
                bVar.i = arrayList;
                bVar.j = arrayList2;
            }
            switch (aVar.f1737a) {
                case 1:
                    mVar.p0(aVar.f1739c, aVar.f1740d, aVar.f1741e, aVar.f);
                    this.p.c0(mVar, true);
                    this.p.X(mVar);
                    continue;
                    break;
                case 2:
                default:
                    StringBuilder sbJ = c.a.a.a.a.j("Unknown cmd: ");
                    sbJ.append(aVar.f1737a);
                    throw new IllegalArgumentException(sbJ.toString());
                case 3:
                    mVar.p0(aVar.f1739c, aVar.f1740d, aVar.f1741e, aVar.f);
                    this.p.a(mVar);
                    continue;
                    break;
                case 4:
                    mVar.p0(aVar.f1739c, aVar.f1740d, aVar.f1741e, aVar.f);
                    this.p.g0(mVar);
                    continue;
                    break;
                case 5:
                    mVar.p0(aVar.f1739c, aVar.f1740d, aVar.f1741e, aVar.f);
                    this.p.c0(mVar, true);
                    this.p.M(mVar);
                    continue;
                    break;
                case 6:
                    mVar.p0(aVar.f1739c, aVar.f1740d, aVar.f1741e, aVar.f);
                    this.p.c(mVar);
                    continue;
                    break;
                case 7:
                    mVar.p0(aVar.f1739c, aVar.f1740d, aVar.f1741e, aVar.f);
                    this.p.c0(mVar, true);
                    this.p.j(mVar);
                    continue;
                    break;
                case 8:
                    c0Var = this.p;
                    mVar = null;
                    break;
                case 9:
                    c0Var = this.p;
                    break;
                case 10:
                    this.p.d0(mVar, aVar.g);
                    continue;
                    break;
            }
            c0Var.e0(mVar);
        }
    }

    public boolean k(int i) {
        int size = this.f1732a.size();
        for (int i2 = 0; i2 < size; i2++) {
            m mVar = this.f1732a.get(i2).f1738b;
            int i3 = mVar != null ? mVar.x : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    public boolean l(ArrayList<a> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f1732a.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            m mVar = this.f1732a.get(i4).f1738b;
            int i5 = mVar != null ? mVar.x : 0;
            if (i5 != 0 && i5 != i3) {
                for (int i6 = i; i6 < i2; i6++) {
                    a aVar = arrayList.get(i6);
                    int size2 = aVar.f1732a.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        m mVar2 = aVar.f1732a.get(i7).f1738b;
                        if ((mVar2 != null ? mVar2.x : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.r >= 0) {
            sb.append(" #");
            sb.append(this.r);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
