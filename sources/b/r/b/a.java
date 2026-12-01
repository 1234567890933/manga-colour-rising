package b.r.b;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a implements p.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0040a f1904d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b.i.i.c<b> f1901a = new b.i.i.d(30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f1902b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<b> f1903c = new ArrayList<>();
    public int f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f1905e = new p(this);

    /* JADX INFO: renamed from: b.r.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0040a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f1908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1909d;

        public b(int i, int i2, int i3, Object obj) {
            this.f1906a = i;
            this.f1907b = i2;
            this.f1909d = i3;
            this.f1908c = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i = this.f1906a;
            if (i != bVar.f1906a) {
                return false;
            }
            if (i == 8 && Math.abs(this.f1909d - this.f1907b) == 1 && this.f1909d == bVar.f1907b && this.f1907b == bVar.f1909d) {
                return true;
            }
            if (this.f1909d != bVar.f1909d || this.f1907b != bVar.f1907b) {
                return false;
            }
            Object obj2 = this.f1908c;
            Object obj3 = bVar.f1908c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f1906a * 31) + this.f1907b) * 31) + this.f1909d;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i = this.f1906a;
            if (i == 1) {
                str = "add";
            } else if (i == 2) {
                str = "rm";
            } else if (i != 4) {
                str = i != 8 ? "??" : "mv";
            } else {
                str = "up";
            }
            sb.append(str);
            sb.append(",s:");
            sb.append(this.f1907b);
            sb.append("c:");
            sb.append(this.f1909d);
            sb.append(",p:");
            sb.append(this.f1908c);
            sb.append("]");
            return sb.toString();
        }
    }

    public a(InterfaceC0040a interfaceC0040a) {
        this.f1904d = interfaceC0040a;
    }

    public final boolean a(int i) {
        int size = this.f1903c.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f1903c.get(i2);
            int i3 = bVar.f1906a;
            if (i3 == 8) {
                if (f(bVar.f1909d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = bVar.f1907b;
                int i5 = bVar.f1909d + i4;
                while (i4 < i5) {
                    if (f(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public void b() {
        int size = this.f1903c.size();
        for (int i = 0; i < size; i++) {
            ((w) this.f1904d).a(this.f1903c.get(i));
        }
        l(this.f1903c);
        this.f = 0;
    }

    public void c() {
        b();
        int size = this.f1902b.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.f1902b.get(i);
            int i2 = bVar.f1906a;
            if (i2 == 1) {
                ((w) this.f1904d).a(bVar);
                ((w) this.f1904d).d(bVar.f1907b, bVar.f1909d);
            } else if (i2 == 2) {
                ((w) this.f1904d).a(bVar);
                InterfaceC0040a interfaceC0040a = this.f1904d;
                int i3 = bVar.f1907b;
                int i4 = bVar.f1909d;
                w wVar = (w) interfaceC0040a;
                wVar.f2000a.R(i3, i4, true);
                RecyclerView recyclerView = wVar.f2000a;
                recyclerView.k0 = true;
                recyclerView.h0.f268c += i4;
            } else if (i2 == 4) {
                ((w) this.f1904d).a(bVar);
                ((w) this.f1904d).c(bVar.f1907b, bVar.f1909d, bVar.f1908c);
            } else if (i2 == 8) {
                ((w) this.f1904d).a(bVar);
                ((w) this.f1904d).e(bVar.f1907b, bVar.f1909d);
            }
        }
        l(this.f1902b);
        this.f = 0;
    }

    public final void d(b bVar) {
        int i;
        int i2 = bVar.f1906a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM = m(bVar.f1907b, i2);
        int i3 = bVar.f1907b;
        int i4 = bVar.f1906a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < bVar.f1909d; i6++) {
            int iM2 = m((i * i6) + bVar.f1907b, bVar.f1906a);
            int i7 = bVar.f1906a;
            if (i7 == 2 ? iM2 == iM : i7 == 4 && iM2 == iM + 1) {
                i5++;
            } else {
                b bVarH = h(i7, iM, i5, bVar.f1908c);
                e(bVarH, i3);
                k(bVarH);
                if (bVar.f1906a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                iM = iM2;
            }
        }
        Object obj = bVar.f1908c;
        k(bVar);
        if (i5 > 0) {
            b bVarH2 = h(bVar.f1906a, iM, i5, obj);
            e(bVarH2, i3);
            k(bVarH2);
        }
    }

    public void e(b bVar, int i) {
        ((w) this.f1904d).a(bVar);
        int i2 = bVar.f1906a;
        if (i2 != 2) {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            ((w) this.f1904d).c(i, bVar.f1909d, bVar.f1908c);
            return;
        }
        InterfaceC0040a interfaceC0040a = this.f1904d;
        int i3 = bVar.f1909d;
        w wVar = (w) interfaceC0040a;
        wVar.f2000a.R(i, i3, true);
        RecyclerView recyclerView = wVar.f2000a;
        recyclerView.k0 = true;
        recyclerView.h0.f268c += i3;
    }

    public int f(int i, int i2) {
        int size = this.f1903c.size();
        while (i2 < size) {
            b bVar = this.f1903c.get(i2);
            int i3 = bVar.f1906a;
            if (i3 == 8) {
                int i4 = bVar.f1907b;
                if (i4 == i) {
                    i = bVar.f1909d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (bVar.f1909d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = bVar.f1907b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = bVar.f1909d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += bVar.f1909d;
                }
            }
            i2++;
        }
        return i;
    }

    public boolean g() {
        return this.f1902b.size() > 0;
    }

    public b h(int i, int i2, int i3, Object obj) {
        b bVarB = this.f1901a.b();
        if (bVarB == null) {
            return new b(i, i2, i3, obj);
        }
        bVarB.f1906a = i;
        bVarB.f1907b = i2;
        bVarB.f1909d = i3;
        bVarB.f1908c = obj;
        return bVarB;
    }

    public final void i(b bVar) {
        this.f1903c.add(bVar);
        int i = bVar.f1906a;
        if (i == 1) {
            ((w) this.f1904d).d(bVar.f1907b, bVar.f1909d);
            return;
        }
        if (i == 2) {
            w wVar = (w) this.f1904d;
            wVar.f2000a.R(bVar.f1907b, bVar.f1909d, false);
            wVar.f2000a.k0 = true;
            return;
        }
        if (i == 4) {
            ((w) this.f1904d).c(bVar.f1907b, bVar.f1909d, bVar.f1908c);
        } else if (i == 8) {
            ((w) this.f1904d).e(bVar.f1907b, bVar.f1909d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:178:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:38:0x009e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0177 A[PHI: r4
      0x0177: PHI (r4v15 int) = (r4v9 int), (r4v19 int) binds: [B:95:0x0175, B:82:0x014b] A[DONT_GENERATE, DONT_INLINE]] */
    public void j() {
        boolean z;
        byte b2;
        b bVarH;
        int i;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        p pVar = this.f1905e;
        ArrayList<b> arrayList = this.f1902b;
        Objects.requireNonNull(pVar);
        while (true) {
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (arrayList.get(size).f1906a == 8) {
                    if (z4) {
                        break;
                    }
                } else {
                    z4 = true;
                }
                size--;
            }
            b bVarH2 = null;
            if (size == -1) {
                break;
            }
            int i5 = size + 1;
            b bVar = arrayList.get(size);
            b bVar2 = arrayList.get(i5);
            int i6 = bVar2.f1906a;
            if (i6 == 1) {
                int i7 = bVar.f1909d;
                int i8 = bVar2.f1907b;
                int i9 = i7 < i8 ? -1 : 0;
                int i10 = bVar.f1907b;
                if (i10 < i8) {
                    i9++;
                }
                if (i8 <= i10) {
                    bVar.f1907b = i10 + bVar2.f1909d;
                }
                int i11 = bVar2.f1907b;
                if (i11 <= i7) {
                    bVar.f1909d = i7 + bVar2.f1909d;
                }
                bVar2.f1907b = i11 + i9;
                arrayList.set(size, bVar2);
                arrayList.set(i5, bVar);
            } else if (i6 == 2) {
                int i12 = bVar.f1907b;
                int i13 = bVar.f1909d;
                int i14 = bVar2.f1907b;
                if (i12 < i13) {
                    if (i14 == i12 && bVar2.f1909d == i13 - i12) {
                        z3 = true;
                        z2 = false;
                    } else {
                        z3 = false;
                        z2 = z3;
                    }
                } else if (i14 == i13 + 1 && bVar2.f1909d == i12 - i13) {
                    z3 = true;
                    z2 = z3;
                } else {
                    z2 = true;
                    z3 = false;
                }
                if (i13 < i14) {
                    bVar2.f1907b = i14 - 1;
                } else {
                    int i15 = bVar2.f1909d;
                    if (i13 < i14 + i15) {
                        bVar2.f1909d = i15 - 1;
                        bVar.f1906a = 2;
                        bVar.f1909d = 1;
                        if (bVar2.f1909d == 0) {
                            arrayList.remove(i5);
                            ((a) pVar.f1993a).k(bVar2);
                        }
                    }
                }
                int i16 = bVar.f1907b;
                int i17 = bVar2.f1907b;
                if (i16 <= i17) {
                    bVar2.f1907b = i17 + 1;
                } else {
                    int i18 = i17 + bVar2.f1909d;
                    if (i16 < i18) {
                        bVarH2 = ((a) pVar.f1993a).h(2, i16 + 1, i18 - i16, null);
                        bVar2.f1909d = bVar.f1907b - bVar2.f1907b;
                    }
                }
                if (z3) {
                    arrayList.set(size, bVar2);
                    arrayList.remove(i5);
                    ((a) pVar.f1993a).k(bVar);
                } else {
                    if (z2) {
                        if (bVarH2 != null) {
                            int i19 = bVar.f1907b;
                            if (i19 > bVarH2.f1907b) {
                                bVar.f1907b = i19 - bVarH2.f1909d;
                            }
                            int i20 = bVar.f1909d;
                            if (i20 > bVarH2.f1907b) {
                                bVar.f1909d = i20 - bVarH2.f1909d;
                            }
                        }
                        int i21 = bVar.f1907b;
                        if (i21 > bVar2.f1907b) {
                            bVar.f1907b = i21 - bVar2.f1909d;
                        }
                        i4 = bVar.f1909d;
                        if (i4 > bVar2.f1907b) {
                            bVar.f1909d = i4 - bVar2.f1909d;
                        }
                    } else {
                        if (bVarH2 != null) {
                            int i22 = bVar.f1907b;
                            if (i22 >= bVarH2.f1907b) {
                                bVar.f1907b = i22 - bVarH2.f1909d;
                            }
                            int i23 = bVar.f1909d;
                            if (i23 >= bVarH2.f1907b) {
                                bVar.f1909d = i23 - bVarH2.f1909d;
                            }
                        }
                        int i24 = bVar.f1907b;
                        if (i24 >= bVar2.f1907b) {
                            bVar.f1907b = i24 - bVar2.f1909d;
                        }
                        i4 = bVar.f1909d;
                        if (i4 >= bVar2.f1907b) {
                            bVar.f1909d = i4 - bVar2.f1909d;
                        }
                    }
                    arrayList.set(size, bVar2);
                    if (bVar.f1907b != bVar.f1909d) {
                        arrayList.set(i5, bVar);
                    } else {
                        arrayList.remove(i5);
                    }
                    if (bVarH2 != null) {
                        arrayList.add(size, bVarH2);
                    }
                }
            } else if (i6 == 4) {
                int i25 = bVar.f1909d;
                int i26 = bVar2.f1907b;
                if (i25 < i26) {
                    bVar2.f1907b = i26 - 1;
                } else {
                    int i27 = bVar2.f1909d;
                    if (i25 < i26 + i27) {
                        bVar2.f1909d = i27 - 1;
                        bVarH = ((a) pVar.f1993a).h(4, bVar.f1907b, 1, bVar2.f1908c);
                    }
                    i = bVar.f1907b;
                    i2 = bVar2.f1907b;
                    if (i <= i2) {
                        bVar2.f1907b = i2 + 1;
                    } else {
                        i3 = i2 + bVar2.f1909d;
                        if (i < i3) {
                            int i28 = i3 - i;
                            bVarH2 = ((a) pVar.f1993a).h(4, i + 1, i28, bVar2.f1908c);
                            bVar2.f1909d -= i28;
                        }
                    }
                    arrayList.set(i5, bVar);
                    if (bVar2.f1909d > 0) {
                        arrayList.set(size, bVar2);
                    } else {
                        arrayList.remove(size);
                        ((a) pVar.f1993a).k(bVar2);
                    }
                    if (bVarH != null) {
                        arrayList.add(size, bVarH);
                    }
                    if (bVarH2 != null) {
                        arrayList.add(size, bVarH2);
                    }
                }
                bVarH = null;
                i = bVar.f1907b;
                i2 = bVar2.f1907b;
                if (i <= i2) {
                    bVar2.f1907b = i2 + 1;
                } else {
                    i3 = i2 + bVar2.f1909d;
                    if (i < i3) {
                        int i29 = i3 - i;
                        bVarH2 = ((a) pVar.f1993a).h(4, i + 1, i29, bVar2.f1908c);
                        bVar2.f1909d -= i29;
                    }
                }
                arrayList.set(i5, bVar);
                if (bVar2.f1909d > 0) {
                    arrayList.set(size, bVar2);
                } else {
                    arrayList.remove(size);
                    ((a) pVar.f1993a).k(bVar2);
                }
                if (bVarH != null) {
                    arrayList.add(size, bVarH);
                }
                if (bVarH2 != null) {
                    arrayList.add(size, bVarH2);
                }
            }
        }
        int size2 = this.f1902b.size();
        for (int i30 = 0; i30 < size2; i30++) {
            b bVarH3 = this.f1902b.get(i30);
            int i31 = bVarH3.f1906a;
            if (i31 == 1) {
                i(bVarH3);
            } else if (i31 == 2) {
                int i32 = bVarH3.f1907b;
                int i33 = bVarH3.f1909d + i32;
                int i34 = i32;
                byte b3 = -1;
                int i35 = 0;
                while (i34 < i33) {
                    if (((w) this.f1904d).b(i34) != null || a(i34)) {
                        if (b3 == 0) {
                            d(h(2, i32, i35, null));
                            z = true;
                        } else {
                            z = false;
                        }
                        b2 = 1;
                    } else {
                        if (b3 == 1) {
                            i(h(2, i32, i35, null));
                            z = true;
                        } else {
                            z = false;
                        }
                        b2 = 0;
                    }
                    if (z) {
                        i34 -= i35;
                        i33 -= i35;
                        i35 = 1;
                    } else {
                        i35++;
                    }
                    i34++;
                    b3 = b2;
                }
                if (i35 != bVarH3.f1909d) {
                    k(bVarH3);
                    bVarH3 = h(2, i32, i35, null);
                }
                if (b3 == 0) {
                    d(bVarH3);
                } else {
                    i(bVarH3);
                }
            } else if (i31 == 4) {
                int i36 = bVarH3.f1907b;
                int i37 = bVarH3.f1909d + i36;
                byte b4 = -1;
                int i38 = i36;
                int i39 = 0;
                while (i36 < i37) {
                    if (((w) this.f1904d).b(i36) != null || a(i36)) {
                        if (b4 == 0) {
                            d(h(4, i38, i39, bVarH3.f1908c));
                            i38 = i36;
                            i39 = 0;
                        }
                        b4 = 1;
                    } else {
                        if (b4 == 1) {
                            i(h(4, i38, i39, bVarH3.f1908c));
                            i38 = i36;
                            i39 = 0;
                        }
                        b4 = 0;
                    }
                    i39++;
                    i36++;
                }
                if (i39 != bVarH3.f1909d) {
                    Object obj = bVarH3.f1908c;
                    k(bVarH3);
                    bVarH3 = h(4, i38, i39, obj);
                }
                if (b4 == 0) {
                    d(bVarH3);
                } else {
                    i(bVarH3);
                }
            } else if (i31 == 8) {
                i(bVarH3);
            }
        }
        this.f1902b.clear();
    }

    public void k(b bVar) {
        bVar.f1908c = null;
        this.f1901a.a(bVar);
    }

    public void l(List<b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            k(list.get(i));
        }
        list.clear();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    public final int m(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        for (int size = this.f1903c.size() - 1; size >= 0; size--) {
            b bVar = this.f1903c.get(size);
            int i9 = bVar.f1906a;
            if (i9 == 8) {
                int i10 = bVar.f1907b;
                int i11 = bVar.f1909d;
                if (i10 < i11) {
                    i5 = i10;
                    i4 = i11;
                } else {
                    i4 = i10;
                    i5 = i11;
                }
                if (i < i5 || i > i4) {
                    if (i < i10) {
                        if (i2 == 1) {
                            bVar.f1907b = i10 + 1;
                            i6 = i11 + 1;
                        } else if (i2 == 2) {
                            bVar.f1907b = i10 - 1;
                            i6 = i11 - 1;
                        }
                        bVar.f1909d = i6;
                    }
                } else if (i5 == i10) {
                    if (i2 == 1) {
                        i8 = i11 + 1;
                    } else {
                        if (i2 == 2) {
                            i8 = i11 - 1;
                        }
                        i++;
                    }
                    bVar.f1909d = i8;
                    i++;
                } else {
                    if (i2 == 1) {
                        i7 = i10 + 1;
                    } else {
                        if (i2 == 2) {
                            i7 = i10 - 1;
                        }
                        i--;
                    }
                    bVar.f1907b = i7;
                    i--;
                }
            } else {
                int i12 = bVar.f1907b;
                if (i12 > i) {
                    if (i2 == 1) {
                        i3 = i12 + 1;
                    } else if (i2 == 2) {
                        i3 = i12 - 1;
                    }
                    bVar.f1907b = i3;
                } else if (i9 == 1) {
                    i -= bVar.f1909d;
                } else if (i9 == 2) {
                    i += bVar.f1909d;
                }
            }
        }
        for (int size2 = this.f1903c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f1903c.get(size2);
            if (bVar2.f1906a == 8) {
                int i13 = bVar2.f1909d;
                if (i13 == bVar2.f1907b || i13 < 0) {
                    this.f1903c.remove(size2);
                    k(bVar2);
                }
            } else if (bVar2.f1909d <= 0) {
                this.f1903c.remove(size2);
                k(bVar2);
            }
        }
        return i;
    }
}
