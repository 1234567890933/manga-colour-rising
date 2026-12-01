package c.d.b.a.e.d;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q5 extends o5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class<?> f9126c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public q5(n5 n5Var) {
        super(null);
    }

    @Override // c.d.b.a.e.d.o5
    public final <E> void a(Object obj, Object obj2, long j) {
        b5<E> b5VarB;
        List list;
        List arrayList;
        List list2;
        List list3 = (List) l7.r(obj2, j);
        int size = list3.size();
        List list4 = (List) l7.r(obj, j);
        if (list4.isEmpty()) {
            if (list4 instanceof l5) {
                arrayList = new m5(size);
            } else if ((list4 instanceof n6) && (list4 instanceof b5)) {
                b5VarB = ((b5) list4).b(size);
                arrayList = b5VarB;
            } else {
                arrayList = new ArrayList(size);
            }
            l7.f(obj, j, arrayList);
            list2 = arrayList;
        } else {
            if (f9126c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList2 = new ArrayList(list4.size() + size);
                arrayList2.addAll(list4);
                list = arrayList2;
            } else if (list4 instanceof g7) {
                m5 m5Var = new m5(list4.size() + size);
                m5Var.addAll(m5Var.size(), (g7) list4);
                list = m5Var;
            } else if ((list4 instanceof n6) && (list4 instanceof b5)) {
                b5 b5Var = (b5) list4;
                if (!b5Var.zza()) {
                    list2 = list4;
                    list2 = list4;
                    list2 = list4;
                    b5VarB = b5Var.b(list4.size() + size);
                    arrayList = b5VarB;
                    l7.f(obj, j, arrayList);
                    list2 = arrayList;
                }
            }
            arrayList = list;
            l7.f(obj, j, arrayList);
            list2 = arrayList;
        }
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        l7.f(obj, j, list3);
    }

    @Override // c.d.b.a.e.d.o5
    public final void b(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) l7.r(obj, j);
        if (list instanceof l5) {
            objUnmodifiableList = ((l5) list).l();
        } else {
            if (f9126c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof n6) && (list instanceof b5)) {
                b5 b5Var = (b5) list;
                if (b5Var.zza()) {
                    b5Var.q();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        l7.f(obj, j, objUnmodifiableList);
    }
}
