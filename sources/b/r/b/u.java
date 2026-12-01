package b.r.b;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class u extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s f1997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f1998d;

    @Override // b.r.b.z
    public int[] a(RecyclerView.m mVar, View view) {
        int[] iArr = new int[2];
        if (mVar.e()) {
            iArr[0] = c(view, e(mVar));
        } else {
            iArr[0] = 0;
        }
        if (mVar.f()) {
            iArr[1] = c(view, f(mVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final int c(View view, s sVar) {
        return ((sVar.c(view) / 2) + sVar.e(view)) - ((sVar.l() / 2) + sVar.k());
    }

    public final View d(RecyclerView.m mVar, s sVar) {
        int iY = mVar.y();
        View view = null;
        if (iY == 0) {
            return null;
        }
        int iL = (sVar.l() / 2) + sVar.k();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iY; i2++) {
            View viewX = mVar.x(i2);
            int iAbs = Math.abs(((sVar.c(viewX) / 2) + sVar.e(viewX)) - iL);
            if (iAbs < i) {
                view = viewX;
                i = iAbs;
            }
        }
        return view;
    }

    public final s e(RecyclerView.m mVar) {
        s sVar = this.f1998d;
        if (sVar == null || sVar.f1994a != mVar) {
            this.f1998d = new q(mVar);
        }
        return this.f1998d;
    }

    public final s f(RecyclerView.m mVar) {
        s sVar = this.f1997c;
        if (sVar == null || sVar.f1994a != mVar) {
            this.f1997c = new r(mVar);
        }
        return this.f1997c;
    }
}
