package c.d.b.a.e.a;

import java.util.ArrayList;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class vl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final lm2 f7972e;
    public final rm2 f;
    public int n;
    public final Object g = new Object();
    public final ArrayList<String> h = new ArrayList<>();
    public final ArrayList<String> i = new ArrayList<>();
    public final ArrayList<hm2> j = new ArrayList<>();
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public String o = "";
    public String p = "";
    public String q = "";

    public vl2(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        this.f7968a = i;
        this.f7969b = i2;
        this.f7970c = i3;
        this.f7971d = z;
        this.f7972e = new lm2(i4);
        this.f = new rm2(i5, i6, i7);
    }

    public static final String d(ArrayList<String> arrayList, int i) {
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            sb.append(arrayList.get(i2));
            sb.append(' ');
            i2++;
            if (sb.length() > 100) {
                break;
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        String string = sb.toString();
        return string.length() < 100 ? string : string.substring(0, 100);
    }

    public final void a(String str, boolean z, float f, float f2, float f3, float f4) {
        c(str, z, f, f2, f3, f4);
        synchronized (this.g) {
            if (this.m < 0) {
                b.v.c.h1("ActivityContent: negative number of WebViews.");
            }
            b();
        }
    }

    public final void b() {
        synchronized (this.g) {
            int i = this.f7971d ? this.f7969b : (this.k * this.f7968a) + (this.l * this.f7969b);
            if (i > this.n) {
                this.n = i;
                c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                if (!((c.d.b.a.a.v.b.y0) uVar.g.e()).e()) {
                    this.o = this.f7972e.a(this.h);
                    this.p = this.f7972e.a(this.i);
                }
                if (!((c.d.b.a.a.v.b.y0) uVar.g.e()).g()) {
                    this.q = this.f.a(this.i, this.j);
                }
            }
        }
    }

    public final void c(String str, boolean z, float f, float f2, float f3, float f4) {
        if (str == null || str.length() < this.f7970c) {
            return;
        }
        synchronized (this.g) {
            this.h.add(str);
            this.k += str.length();
            if (z) {
                this.i.add(str);
                this.j.add(new hm2(f, f2, f3, f4, this.i.size() - 1));
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vl2)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        String str = ((vl2) obj).o;
        return str != null && str.equals(this.o);
    }

    public final int hashCode() {
        return this.o.hashCode();
    }

    public final String toString() {
        int i = this.l;
        int i2 = this.n;
        int i3 = this.k;
        String strD = d(this.h, 100);
        String strD2 = d(this.i, 100);
        String str = this.o;
        String str2 = this.p;
        String str3 = this.q;
        int length = String.valueOf(strD).length();
        int length2 = String.valueOf(strD2).length();
        int length3 = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 165 + length2 + length3 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append("ActivityContent fetchId: ");
        sb.append(i);
        sb.append(" score:");
        sb.append(i2);
        sb.append(" total_length:");
        sb.append(i3);
        sb.append("\n text: ");
        sb.append(strD);
        c.a.a.a.a.k(sb, "\n viewableText", strD2, "\n signture: ", str);
        return c.a.a.a.a.h(sb, "\n viewableSignture: ", str2, "\n viewableSignatureForVertical: ", str3);
    }
}
