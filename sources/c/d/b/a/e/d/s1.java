package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class s1 implements a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a5 f9156a = new s1();

    @Override // c.d.b.a.e.d.a5
    public final boolean b(int i) {
        q1.a aVar;
        if (i == 0) {
            aVar = q1.a.UNKNOWN;
        } else if (i == 1) {
            aVar = q1.a.STRING;
        } else if (i == 2) {
            aVar = q1.a.NUMBER;
        } else if (i != 3) {
            aVar = i != 4 ? null : q1.a.STATEMENT;
        } else {
            aVar = q1.a.BOOLEAN;
        }
        return aVar != null;
    }
}
