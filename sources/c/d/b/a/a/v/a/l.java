package c.d.b.a.a.v.a;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import c.d.b.a.e.a.ir;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup.LayoutParams f3025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f3026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f3027d;

    public l(ir irVar) throws j {
        this.f3025b = irVar.getLayoutParams();
        ViewParent parent = irVar.getParent();
        this.f3027d = irVar.g0();
        if (parent == null || !(parent instanceof ViewGroup)) {
            throw new j("Could not get the parent of the WebView for an overlay.");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.f3026c = viewGroup;
        this.f3024a = viewGroup.indexOfChild(irVar.J());
        viewGroup.removeView(irVar.J());
        irVar.C0(true);
    }
}
