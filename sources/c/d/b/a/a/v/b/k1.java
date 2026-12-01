package c.d.b.a.a.v.b;

import android.annotation.TargetApi;
import android.os.Environment;
import android.os.StatFs;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.w2;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(18)
public class k1 extends j1 {
    @Override // c.d.b.a.a.v.b.d
    public final int h() {
        return 14;
    }

    @Override // c.d.b.a.a.v.b.d
    public final long i() {
        if (((Boolean) ct2.j.f.a(w2.H1)).booleanValue()) {
            return new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
        }
        return -1L;
    }
}
