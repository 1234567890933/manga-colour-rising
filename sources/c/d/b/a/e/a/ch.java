package c.d.b.a.e.a;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3889e;
    public final long f;
    public final long g;
    public final List<sn2> h;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List<c.d.b.a.e.a.sn2>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    public ch(String str, of2 of2Var) {
        String str2 = of2Var.f6472b;
        long j = of2Var.f6473c;
        long j2 = of2Var.f6474d;
        long j3 = of2Var.f6475e;
        long j4 = of2Var.f;
        ?? arrayList = of2Var.h;
        if (arrayList == 0) {
            Map<String, String> map = of2Var.g;
            arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new sn2(entry.getKey(), entry.getValue()));
            }
        }
        this(str, str2, j, j2, j3, j4, arrayList);
    }

    public ch(String str, String str2, long j, long j2, long j3, long j4, List<sn2> list) {
        this.f3886b = str;
        this.f3887c = true == "".equals(str2) ? null : str2;
        this.f3888d = j;
        this.f3889e = j2;
        this.f = j3;
        this.g = j4;
        this.h = list;
    }

    public static ch a(zh zhVar) throws IOException {
        if (nj.h(zhVar) != 538247942) {
            throw new IOException();
        }
        String strL = nj.l(zhVar);
        String strL2 = nj.l(zhVar);
        long j = nj.j(zhVar);
        long j2 = nj.j(zhVar);
        long j3 = nj.j(zhVar);
        long j4 = nj.j(zhVar);
        int iH = nj.h(zhVar);
        if (iH < 0) {
            throw new IOException(c.a.a.a.a.o(31, "readHeaderList size=", iH));
        }
        List listEmptyList = iH == 0 ? Collections.emptyList() : new ArrayList();
        for (int i = 0; i < iH; i++) {
            listEmptyList.add(new sn2(nj.l(zhVar).intern(), nj.l(zhVar).intern()));
        }
        return new ch(strL, strL2, j, j2, j3, j4, listEmptyList);
    }
}
