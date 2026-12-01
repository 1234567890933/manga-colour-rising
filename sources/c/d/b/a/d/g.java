package c.d.b.a.d;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes.dex */
public final class g implements DynamiteModule.b {
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final k a(Context context, String str, j jVar) {
        k kVar = new k();
        kVar.f3381a = jVar.b(context, str);
        int iA = jVar.a(context, str, true);
        kVar.f3382b = iA;
        int i = kVar.f3381a;
        if (i != 0) {
            if (iA >= i) {
                kVar.f3383c = 1;
            } else {
                kVar.f3383c = -1;
            }
        } else if (iA == 0) {
            kVar.f3383c = 0;
        } else {
            i = 0;
            if (iA >= i) {
                kVar.f3383c = 1;
            } else {
                kVar.f3383c = -1;
            }
        }
        return kVar;
    }
}
