package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x7 implements f8<Object> {
    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map<String, String> map) {
        String strValueOf = String.valueOf(map.get("string"));
        b.v.c.s1(strValueOf.length() != 0 ? "Received log message: ".concat(strValueOf) : new String("Received log message: "));
    }
}
