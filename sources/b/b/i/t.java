package b.b.i;

import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public class t implements b.i.j.c0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f1060a;

    public t(View view) {
        this.f1060a = view;
    }

    public boolean a(b.i.j.c0.e eVar, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                eVar.f1546a.d();
                InputContentInfo inputContentInfo = (InputContentInfo) eVar.f1546a.b();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception e2) {
                Log.w("ReceiveContent", "Can't insert content from IME; requestPermission() failed", e2);
                return false;
            }
        }
        b.i.j.c.a aVar = new b.i.j.c.a(new ClipData(eVar.f1546a.a(), new ClipData.Item(eVar.f1546a.c())), 2);
        aVar.f1541d = eVar.f1546a.e();
        aVar.f1542e = bundle;
        return b.i.j.p.l(this.f1060a, new b.i.j.c(aVar)) == null;
    }
}
