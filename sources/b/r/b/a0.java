package b.r.b;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f1911b = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1912a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1915d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1916e;

        public boolean a() {
            int i = this.f1912a;
            if ((i & 7) != 0 && (i & (b(this.f1915d, this.f1913b) << 0)) == 0) {
                return false;
            }
            int i2 = this.f1912a;
            if ((i2 & 112) != 0 && (i2 & (b(this.f1915d, this.f1914c) << 4)) == 0) {
                return false;
            }
            int i3 = this.f1912a;
            if ((i3 & 1792) != 0 && (i3 & (b(this.f1916e, this.f1913b) << 8)) == 0) {
                return false;
            }
            int i4 = this.f1912a;
            return (i4 & 28672) == 0 || (i4 & (b(this.f1916e, this.f1914c) << 12)) != 0;
        }

        public int b(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }
    }

    public interface b {
        int a();

        int b(View view);

        View c(int i);

        int d();

        int e(View view);
    }

    public a0(b bVar) {
        this.f1910a = bVar;
    }

    public View a(int i, int i2, int i3, int i4) {
        int iD = this.f1910a.d();
        int iA = this.f1910a.a();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewC = this.f1910a.c(i);
            int iB = this.f1910a.b(viewC);
            int iE = this.f1910a.e(viewC);
            a aVar = this.f1911b;
            aVar.f1913b = iD;
            aVar.f1914c = iA;
            aVar.f1915d = iB;
            aVar.f1916e = iE;
            if (i3 != 0) {
                aVar.f1912a = 0;
                aVar.f1912a = i3 | 0;
                if (aVar.a()) {
                    return viewC;
                }
            }
            if (i4 != 0) {
                a aVar2 = this.f1911b;
                aVar2.f1912a = 0;
                aVar2.f1912a = i4 | 0;
                if (aVar2.a()) {
                    view = viewC;
                }
            }
            i += i5;
        }
        return view;
    }

    public boolean b(View view, int i) {
        a aVar = this.f1911b;
        int iD = this.f1910a.d();
        int iA = this.f1910a.a();
        int iB = this.f1910a.b(view);
        int iE = this.f1910a.e(view);
        aVar.f1913b = iD;
        aVar.f1914c = iA;
        aVar.f1915d = iB;
        aVar.f1916e = iE;
        if (i == 0) {
            return false;
        }
        a aVar2 = this.f1911b;
        aVar2.f1912a = 0;
        aVar2.f1912a = 0 | i;
        return aVar2.a();
    }
}
