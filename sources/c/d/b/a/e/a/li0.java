package c.d.b.a.e.a;

import android.view.MotionEvent;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class li0 implements z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mi0 f5860a;

    public li0(mi0 mi0Var) {
        this.f5860a = mi0Var;
    }

    @Override // c.d.b.a.e.a.z4
    public final void a(MotionEvent motionEvent) {
    }

    @Override // c.d.b.a.e.a.z4
    public final JSONObject b() {
        return null;
    }

    @Override // c.d.b.a.e.a.z4
    public final void zza() {
        fe0 fe0Var = this.f5860a.f6064e;
        if (fe0Var != null) {
            synchronized (fe0Var) {
                fe0Var.k.i0("_videoMediaView");
            }
        }
    }
}
