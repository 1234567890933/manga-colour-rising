package c.d.e;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class e extends x<Number> {
    public e(i iVar) {
    }

    @Override // c.d.e.x
    public Number a(c.d.e.c0.a aVar) {
        if (aVar.x() != c.d.e.c0.b.NULL) {
            return Double.valueOf(aVar.o());
        }
        aVar.t();
        return null;
    }

    @Override // c.d.e.x
    public void b(c.d.e.c0.c cVar, Number number) throws IOException {
        Number number2 = number;
        if (number2 == null) {
            cVar.k();
        } else {
            i.a(number2.doubleValue());
            cVar.r(number2);
        }
    }
}
