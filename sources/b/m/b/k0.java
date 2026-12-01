package b.m.b;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1736e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public CharSequence j;
    public int k;
    public CharSequence l;
    public ArrayList<String> m;
    public ArrayList<String> n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<a> f1732a = new ArrayList<>();
    public boolean o = false;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public m f1738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1739c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1740d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1741e;
        public int f;
        public b.p.d.b g;
        public b.p.d.b h;

        public a() {
        }

        public a(int i, m mVar) {
            this.f1737a = i;
            this.f1738b = mVar;
            b.p.d.b bVar = b.p.d.b.RESUMED;
            this.g = bVar;
            this.h = bVar;
        }
    }

    public k0(y yVar, ClassLoader classLoader) {
    }

    public void b(a aVar) {
        this.f1732a.add(aVar);
        aVar.f1739c = this.f1733b;
        aVar.f1740d = this.f1734c;
        aVar.f1741e = this.f1735d;
        aVar.f = this.f1736e;
    }

    public abstract int c();

    public abstract void d(int i, m mVar, String str, int i2);

    public k0 e(int i, m mVar) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        d(i, mVar, null, 2);
        return this;
    }
}
