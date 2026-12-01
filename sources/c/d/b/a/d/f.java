package c.d.b.a.d;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes.dex */
public final class f implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final k a(Context context, String str, j jVar) {
        k kVar = new k();
        int iB = jVar.b(context, str);
        kVar.f3381a = iB;
        int i = 0;
        int iA = iB != 0 ? jVar.a(context, str, false) : jVar.a(context, str, true);
        kVar.f3382b = iA;
        int i2 = kVar.f3381a;
        if (i2 == 0) {
            if (iA == 0) {
                kVar.f3383c = 0;
            }
            return kVar;
        }
        i = i2;
        if (i >= iA) {
            kVar.f3383c = -1;
        } else {
            kVar.f3383c = 1;
        }
        return kVar;
    }
}
