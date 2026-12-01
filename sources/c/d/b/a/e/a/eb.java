package c.d.b.a.e.a;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes.dex */
public final class eb implements hn<ob> {
    @Override // c.d.b.a.e.a.hn
    public final void a(ob obVar) {
        b.v.c.w0("Ending javascript session.");
        pb pbVar = (pb) obVar;
        for (AbstractMap.SimpleEntry<String, f8<? super ob>> simpleEntry : pbVar.f6641c) {
            String strValueOf = String.valueOf(simpleEntry.getValue().toString());
            b.v.c.w0(strValueOf.length() != 0 ? "Unregistering eventhandler: ".concat(strValueOf) : new String("Unregistering eventhandler: "));
            pbVar.f6640b.x0(simpleEntry.getKey(), simpleEntry.getValue());
        }
        pbVar.f6641c.clear();
    }
}
