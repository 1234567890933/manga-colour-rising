package com.google.firebase.installations;

import androidx.annotation.Keep;
import c.d.b.b.a;
import c.d.d.g.e;
import c.d.d.g.g;
import c.d.d.g.o;
import c.d.d.k.c;
import c.d.d.k.d;
import c.d.d.m.f;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebaseInstallationsRegistrar implements g {
    public static /* synthetic */ d lambda$getComponents$0(e eVar) {
        return new c((c.d.d.c) eVar.a(c.d.d.c.class), (f) eVar.a(f.class), (c.d.d.i.c) eVar.a(c.d.d.i.c.class));
    }

    @Override // c.d.d.g.g
    public List<c.d.d.g.d<?>> getComponents() {
        c.d.d.g.d.b bVarA = c.d.d.g.d.a(d.class);
        bVarA.a(new o(c.d.d.c.class, 1, 0));
        bVarA.a(new o(c.d.d.i.c.class, 1, 0));
        bVarA.a(new o(f.class, 1, 0));
        bVarA.c(new c.d.d.g.f() { // from class: c.d.d.k.f
            @Override // c.d.d.g.f
            public Object a(c.d.d.g.e eVar) {
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(eVar);
            }
        });
        return Arrays.asList(bVarA.b(), a.d("fire-installations", "16.3.2"));
    }
}
