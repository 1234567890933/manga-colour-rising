package c.d.b.a.a.v.a;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes.dex */
public final class k extends RelativeLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.v.b.l f3022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3023c;

    public k(Context context, String str, String str2, String str3) {
        super(context);
        c.d.b.a.a.v.b.l lVar = new c.d.b.a.a.v.b.l(context);
        lVar.f3083b = str;
        this.f3022b = lVar;
        lVar.f3085d = str2;
        lVar.f3084c = str3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f3023c) {
            return false;
        }
        this.f3022b.a(motionEvent);
        return false;
    }
}
