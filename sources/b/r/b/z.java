package b.r.b;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class z extends RecyclerView.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f2005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView.q f2006b = new a();

    public class a extends RecyclerView.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2007a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void a(RecyclerView recyclerView, int i) {
            if (i == 0 && this.f2007a) {
                this.f2007a = false;
                z.this.b();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void b(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.f2007a = true;
        }
    }

    public abstract int[] a(RecyclerView.m mVar, View view);

    /* JADX WARN: Code duplicated, block: B:17:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    public void b() {
        RecyclerView.m layoutManager;
        View viewD;
        s sVarE;
        int[] iArrA;
        RecyclerView recyclerView = this.f2005a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        u uVar = (u) this;
        if (!layoutManager.f()) {
            if (layoutManager.e()) {
                sVarE = uVar.e(layoutManager);
            } else {
                viewD = null;
            }
            if (viewD == null) {
                return;
            }
            iArrA = a(layoutManager, viewD);
            if (iArrA[0] == 0 || iArrA[1] != 0) {
                this.f2005a.k0(iArrA[0], iArrA[1], null, Integer.MIN_VALUE, false);
            }
            return;
        }
        sVarE = uVar.f(layoutManager);
        viewD = uVar.d(layoutManager, sVarE);
        if (viewD == null) {
            return;
        }
        iArrA = a(layoutManager, viewD);
        if (iArrA[0] == 0) {
        }
        this.f2005a.k0(iArrA[0], iArrA[1], null, Integer.MIN_VALUE, false);
    }
}
