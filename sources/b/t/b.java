package b.t;

import android.os.Bundle;
import androidx.savedstate.Recreator;
import b.p.d;
import b.p.e;
import b.p.g;
import b.p.h;
import b.t.a;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f2095b = new a();

    public b(c cVar) {
        this.f2094a = cVar;
    }

    public void a(Bundle bundle) {
        d dVarA = this.f2094a.a();
        if (((h) dVarA).f1879b != d.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        dVarA.a(new Recreator(this.f2094a));
        final a aVar = this.f2095b;
        if (aVar.f2091c) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        if (bundle != null) {
            aVar.f2090b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        dVarA.a(new e() { // from class: androidx.savedstate.SavedStateRegistry$1
            @Override // b.p.e
            public void d(g gVar, d.a aVar2) {
                a aVar3;
                boolean z;
                if (aVar2 == d.a.ON_START) {
                    aVar3 = aVar;
                    z = true;
                } else {
                    if (aVar2 != d.a.ON_STOP) {
                        return;
                    }
                    aVar3 = aVar;
                    z = false;
                }
                aVar3.f2093e = z;
            }
        });
        aVar.f2091c = true;
    }

    public void b(Bundle bundle) {
        a aVar = this.f2095b;
        Objects.requireNonNull(aVar);
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = aVar.f2090b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        b.c.a.b.b<String, a.b>.d dVarG = aVar.f2089a.g();
        while (dVarG.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarG.next();
            bundle2.putBundle((String) entry.getKey(), ((a.b) entry.getValue()).a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
