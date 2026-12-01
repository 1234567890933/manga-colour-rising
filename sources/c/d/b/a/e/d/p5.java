package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class p5 extends o5 {
    public p5(n5 n5Var) {
        super(null);
    }

    public static <E> b5<E> c(Object obj, long j) {
        return (b5) l7.r(obj, j);
    }

    @Override // c.d.b.a.e.d.o5
    public final <E> void a(Object obj, Object obj2, long j) {
        b5 b5VarC = c(obj, j);
        b5 b5VarC2 = c(obj2, j);
        int size = b5VarC.size();
        int size2 = b5VarC2.size();
        if (size > 0 && size2 > 0) {
            if (!b5VarC.zza()) {
                b5VarC = b5VarC.b(size2 + size);
            }
            b5VarC.addAll(b5VarC2);
        }
        if (size > 0) {
            b5VarC2 = b5VarC;
        }
        l7.f(obj, j, b5VarC2);
    }

    @Override // c.d.b.a.e.d.o5
    public final void b(Object obj, long j) {
        c(obj, j).q();
    }
}
