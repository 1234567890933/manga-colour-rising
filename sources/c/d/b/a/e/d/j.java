package c.d.b.a.e.d;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class j extends g.a {
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Context h;
    public final /* synthetic */ Bundle i;
    public final /* synthetic */ g j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(g gVar, String str, String str2, Context context, Bundle bundle) {
        super(true);
        this.j = gVar;
        this.f = str;
        this.g = str2;
        this.h = context;
        this.i = bundle;
    }

    @Override // c.d.b.a.e.d.g.a
    public final void a() {
        String str;
        String str2;
        String str3;
        boolean z;
        int iMax;
        try {
            gc gcVarAsInterface = null;
            if (g.h(this.f, this.g)) {
                str3 = this.g;
                str2 = this.f;
                str = this.j.f8960a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            g.g(this.h);
            boolean z2 = g.j.booleanValue() || str2 != null;
            g gVar = this.j;
            Context context = this.h;
            Objects.requireNonNull(gVar);
            try {
                gcVarAsInterface = fc.asInterface(DynamiteModule.d(context, z2 ? DynamiteModule.f10655e : DynamiteModule.f10653c, ModuleDescriptor.MODULE_ID).c("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
            } catch (DynamiteModule.a e2) {
                gVar.d(e2, true, false);
            }
            gVar.h = gcVarAsInterface;
            if (this.j.h == null) {
                Log.w(this.j.f8960a, "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(this.h, ModuleDescriptor.MODULE_ID);
            int iB = DynamiteModule.b(this.h, ModuleDescriptor.MODULE_ID);
            if (z2) {
                iMax = Math.max(iA, iB);
                z = iB < iA;
            } else {
                if (iA > 0) {
                    iB = iA;
                }
                z = iA > 0;
                iMax = iB;
            }
            this.j.h.initialize(new c.d.b.a.c.b(this.h), new e(33025L, iMax, z, str, str2, str3, this.i), this.f8965b);
        } catch (Exception e3) {
            this.j.d(e3, true, false);
        }
    }
}
