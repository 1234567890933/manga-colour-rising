package c.d.b.a.e.a;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class if0 implements z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ eg0 f5168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f5169b;

    public if0(eg0 eg0Var, ViewGroup viewGroup) {
        this.f5168a = eg0Var;
        this.f5169b = viewGroup;
    }

    @Override // c.d.b.a.e.a.z4
    public final void a(MotionEvent motionEvent) {
        this.f5168a.onTouch(null, motionEvent);
    }

    @Override // c.d.b.a.e.a.z4
    public final JSONObject b() {
        return this.f5168a.n();
    }

    @Override // c.d.b.a.e.a.z4
    public final void zza() {
        eg0 eg0Var = this.f5168a;
        kq1<String> kq1Var = ff0.p;
        Map<String, WeakReference<View>> mapJ = eg0Var.j();
        if (mapJ == null) {
            return;
        }
        int size = kq1Var.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (mapJ.get(kq1Var.get(i)) != null) {
                this.f5168a.onClick(this.f5169b);
                return;
            }
            i = i2;
        }
    }
}
