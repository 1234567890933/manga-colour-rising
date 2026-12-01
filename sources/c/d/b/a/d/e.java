package c.d.b.a.d;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes.dex */
public final class e implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final k a(Context context, String str, j jVar) {
        k kVar = new k();
        int iB = jVar.b(context, str);
        kVar.f3381a = iB;
        if (iB != 0) {
            kVar.f3383c = -1;
        } else {
            int iA = jVar.a(context, str, true);
            kVar.f3382b = iA;
            if (iA != 0) {
                kVar.f3383c = 1;
            }
        }
        return kVar;
    }
}
