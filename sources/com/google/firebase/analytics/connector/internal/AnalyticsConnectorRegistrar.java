package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import c.d.d.c;
import c.d.d.f.a.a;
import c.d.d.g.d;
import c.d.d.g.g;
import c.d.d.g.o;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AnalyticsConnectorRegistrar implements g {
    @Override // c.d.d.g.g
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<d<?>> getComponents() {
        d[] dVarArr = new d[2];
        d.b bVarA = d.a(a.class);
        bVarA.a(new o(c.class, 1, 0));
        bVarA.a(new o(Context.class, 1, 0));
        bVarA.a(new o(c.d.d.h.d.class, 1, 0));
        bVarA.c(c.d.d.f.a.c.a.f10356a);
        if (!(bVarA.f10369c == 0)) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        bVarA.f10369c = 2;
        dVarArr[0] = bVarA.b();
        dVarArr[1] = c.d.b.b.a.d("fire-analytics", "18.0.0");
        return Arrays.asList(dVarArr);
    }
}
