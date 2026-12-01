package c.d.b.a.e.a;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class mf0 implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ej0 f6034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.d.b.a.b.k.b f6035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w6 f6036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f8<Object> f6037e;
    public String f;
    public Long g;
    public WeakReference<View> h;

    public mf0(ej0 ej0Var, c.d.b.a.b.k.b bVar) {
        this.f6034b = ej0Var;
        this.f6035c = bVar;
    }

    public final void a() {
        View view;
        this.f = null;
        this.g = null;
        WeakReference<View> weakReference = this.h;
        if (weakReference == null || (view = weakReference.get()) == null) {
            return;
        }
        view.setClickable(false);
        view.setOnClickListener(null);
        this.h = null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WeakReference<View> weakReference = this.h;
        if (weakReference == null || weakReference.get() != view) {
            return;
        }
        if (this.f != null && this.g != null) {
            HashMap map = new HashMap();
            map.put("id", this.f);
            map.put("time_interval", String.valueOf(this.f6035c.a() - this.g.longValue()));
            map.put("messageType", "onePointFiveClick");
            this.f6034b.d("sendMessageToNativeJs", map);
        }
        a();
    }
}
