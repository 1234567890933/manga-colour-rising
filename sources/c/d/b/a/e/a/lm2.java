package c.d.b.a.e.a;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public final class lm2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final im2 f5895b = new mm2();

    public lm2(int i) {
        this.f5894a = i;
    }

    public final String a(ArrayList<String> arrayList) {
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb.append(arrayList.get(i).toLowerCase(Locale.US));
            sb.append('\n');
        }
        String[] strArrSplit = sb.toString().split("\n");
        if (strArrSplit.length == 0) {
            return "";
        }
        km2 km2Var = new km2();
        PriorityQueue priorityQueue = new PriorityQueue(this.f5894a, new jm2());
        for (String str : strArrSplit) {
            String[] strArrE0 = wh1.E0(str, false);
            if (strArrE0.length != 0) {
                int i2 = this.f5894a;
                int length = strArrE0.length;
                if (length < 6) {
                    hu0.h(i2, hu0.o(strArrE0, 0, length), hu0.k(strArrE0, 0, length), length, priorityQueue);
                } else {
                    long jO = hu0.o(strArrE0, 0, 6);
                    hu0.h(i2, jO, hu0.k(strArrE0, 0, 6), 6, priorityQueue);
                    long j = 16785407;
                    long jL = hu0.l(16785407L, 5);
                    int i3 = 1;
                    long j2 = jO;
                    while (true) {
                        int length2 = strArrE0.length;
                        if (i3 < length2 - 5) {
                            int i4 = i3;
                            long j3 = (((((long) wh1.j(strArrE0[i4 + 5])) + 2147483647L) % 1073807359) + (((((j2 + 1073807359) - ((((((long) wh1.j(strArrE0[i3 - 1])) + 2147483647L) % 1073807359) * jL) % 1073807359)) % 1073807359) * j) % 1073807359)) % 1073807359;
                            hu0.h(i2, j3, hu0.k(strArrE0, i4, 6), length2, priorityQueue);
                            j = j;
                            i3 = i4 + 1;
                            j2 = j3;
                        }
                    }
                }
            }
        }
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                km2Var.f5677b.write(this.f5895b.a(((om2) it.next()).f6510b));
            } catch (IOException e2) {
                b.v.c.p1("Error while writing hash to byteStream", e2);
            }
        }
        return km2Var.toString();
    }
}
