package c.d.d.f.a.c;

import android.content.Context;
import android.os.Bundle;
import c.d.b.a.e.d.g;
import c.d.d.c;
import c.d.d.f.a.b;
import c.d.d.g.e;
import c.d.d.g.f;
import c.d.d.g.v;
import c.d.d.h.d;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f10356a = new a();

    @Override // c.d.d.g.f
    public final Object a(e eVar) {
        v vVar = (v) eVar;
        c cVar = (c) vVar.a(c.class);
        Context context = (Context) vVar.a(Context.class);
        d dVar = (d) vVar.a(d.class);
        Objects.requireNonNull(cVar, "null reference");
        Objects.requireNonNull(context, "null reference");
        Objects.requireNonNull(dVar, "null reference");
        Objects.requireNonNull(context.getApplicationContext(), "null reference");
        if (b.f10354b == null) {
            synchronized (b.class) {
                if (b.f10354b == null) {
                    Bundle bundle = new Bundle(1);
                    if (cVar.f()) {
                        dVar.a(c.d.d.a.class, c.d.d.f.a.e.f10358b, c.d.d.f.a.d.f10357a);
                        cVar.a();
                        bundle.putBoolean("dataCollectionDefaultEnabled", cVar.g.get().f10473d.get());
                    }
                    b.f10354b = new b(g.b(context, null, null, null, bundle).f8963d);
                }
            }
        }
        return b.f10354b;
    }
}
