package c.d.b.b.h;

import android.view.View;
import b.i.j.a0;
import c.d.b.b.t.p;
import c.d.b.b.t.q;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class h implements p {
    public h(BottomNavigationView bottomNavigationView) {
    }

    @Override // c.d.b.b.t.p
    public a0 a(View view, a0 a0Var, q qVar) {
        qVar.f10234d = a0Var.a() + qVar.f10234d;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        boolean z = view.getLayoutDirection() == 1;
        int iB = a0Var.b();
        int iC = a0Var.c();
        int i = qVar.f10231a + (z ? iC : iB);
        qVar.f10231a = i;
        int i2 = qVar.f10233c;
        if (!z) {
            iB = iC;
        }
        int i3 = i2 + iB;
        qVar.f10233c = i3;
        view.setPaddingRelative(i, qVar.f10232b, i3, qVar.f10234d);
        return a0Var;
    }
}
