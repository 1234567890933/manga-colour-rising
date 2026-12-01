package b.w;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f2146a;

    public b0(View view) {
        this.f2146a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof b0) && ((b0) obj).f2146a.equals(this.f2146a);
    }

    public int hashCode() {
        return this.f2146a.hashCode();
    }
}
