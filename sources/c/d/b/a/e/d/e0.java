package c.d.b.a.e.d;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends g.a {
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ Activity g;
    public final /* synthetic */ g.b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g.b bVar, Bundle bundle, Activity activity) {
        super(true);
        this.h = bVar;
        this.f = bundle;
        this.g = activity;
    }

    @Override // c.d.b.a.e.d.g.a
    public final void a() {
        Bundle bundle;
        if (this.f != null) {
            bundle = new Bundle();
            if (this.f.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.f.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        g.this.h.onActivityCreated(new c.d.b.a.c.b(this.g), bundle, this.f8966c);
    }
}
