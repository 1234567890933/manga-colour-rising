package c.d.b.b.d;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public class g<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f10006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10007b;

    public g() {
        this.f10007b = 0;
    }

    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10007b = 0;
    }

    public int B() {
        h hVar = this.f10006a;
        if (hVar != null) {
            return hVar.f10011d;
        }
        return 0;
    }

    public void C(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.s(v, i);
    }

    public boolean D(int i) {
        h hVar = this.f10006a;
        if (hVar == null) {
            this.f10007b = i;
            return false;
        }
        if (hVar.f10011d == i) {
            return false;
        }
        hVar.f10011d = i;
        hVar.a();
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v, int i) {
        C(coordinatorLayout, v, i);
        if (this.f10006a == null) {
            this.f10006a = new h(v);
        }
        h hVar = this.f10006a;
        hVar.f10009b = hVar.f10008a.getTop();
        hVar.f10010c = hVar.f10008a.getLeft();
        this.f10006a.a();
        int i2 = this.f10007b;
        if (i2 == 0) {
            return true;
        }
        h hVar2 = this.f10006a;
        if (hVar2.f10011d != i2) {
            hVar2.f10011d = i2;
            hVar2.a();
        }
        this.f10007b = 0;
        return true;
    }
}
