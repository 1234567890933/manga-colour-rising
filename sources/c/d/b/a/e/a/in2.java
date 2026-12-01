package c.d.b.a.e.a;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class in2 extends c.d.b.a.a.v.e<ln2> {
    public in2(Context context, Looper looper, c.d.b.a.b.i.b.a aVar, c.d.b.a.b.i.b.InterfaceC0081b interfaceC0081b) {
        super(li.a(context), looper, 123, aVar, interfaceC0081b);
    }

    @Override // c.d.b.a.b.i.b
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.cache.ICacheService");
        return iInterfaceQueryLocalInterface instanceof ln2 ? (ln2) iInterfaceQueryLocalInterface : new ln2(iBinder);
    }

    @Override // c.d.b.a.b.i.b
    public final c.d.b.a.b.c[] d() {
        return c.d.b.a.a.c0.f2960b;
    }

    @Override // c.d.b.a.b.i.b
    public final String g() {
        return "com.google.android.gms.ads.internal.cache.ICacheService";
    }

    @Override // c.d.b.a.b.i.b
    public final String h() {
        return "com.google.android.gms.ads.service.CACHE";
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0038 A[RETURN] */
    public final boolean p() {
        boolean z;
        c.d.b.a.b.i.z zVar = this.t;
        c.d.b.a.b.c[] cVarArr = zVar == null ? null : zVar.f3344c;
        if (((Boolean) ct2.j.f.a(w2.d1)).booleanValue()) {
            c.d.b.a.b.c cVar = c.d.b.a.a.c0.f2959a;
            int length = cVarArr != null ? cVarArr.length : 0;
            for (int i = 0; i < length; i++) {
                if (b.v.c.w(cVarArr[i], cVar)) {
                    z = i >= 0;
                    if (z) {
                        return true;
                    }
                }
            }
            if (z) {
                return true;
            }
        }
        return false;
    }
}
