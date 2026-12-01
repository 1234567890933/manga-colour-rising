package e.a.a;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c.d.b.a.e.a.at2;
import c.d.b.a.e.a.b5;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.d2;
import c.d.b.a.e.a.g1;
import c.d.b.a.e.a.gs2;
import c.d.b.a.e.a.h1;
import c.d.b.a.e.a.s1;
import c.d.b.a.e.a.t1;
import c.d.b.a.e.a.uc;
import c.d.b.a.e.a.yf;
import c.d.b.a.e.a.ys2;
import c.d.b.a.e.a.zr2;
import com.google.android.gms.ads.nativead.NativeAdView;
import java.util.Objects;
import tech.maryandrew.mangacolorizer.R;
import tech.maryandrew.mangacolorizer.Utils;

/* JADX INFO: loaded from: classes.dex */
public class b0 extends b.m.b.m {
    public c.d.b.a.a.y.b U;
    public NativeAdView V;
    public FrameLayout W;
    public TextView X;

    @Override // b.m.b.m
    public void M(Bundle bundle) {
        super.M(bundle);
        Bundle bundle2 = this.g;
        if (bundle2 != null) {
            bundle2.getString("param1");
            this.g.getString("param2");
        }
    }

    @Override // b.m.b.m
    public View P(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        c.d.b.a.a.d dVar;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_fav, viewGroup, false);
        Utils.u(g(), k());
        f fVar = new f(k(), 2);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.BooksRecView);
        this.W = (FrameLayout) viewInflate.findViewById(R.id.fl_adplaceholder);
        this.V = (NativeAdView) viewInflate.findViewById(R.id.nativeAdView);
        TextView textView = (TextView) viewInflate.findViewById(R.id.txtRating);
        this.X = textView;
        textView.setVisibility(8);
        this.V.setVisibility(8);
        fVar.e(Utils.h);
        System.out.println(fVar.a());
        System.out.println("adapter ready");
        recyclerView.setAdapter(fVar);
        recyclerView.setLayoutManager(new GridLayoutManager(k(), 2));
        if (!Utils.f10967e.isEmpty()) {
            Context contextK = k();
            b.v.c.h(contextK, "context cannot be null");
            at2 at2Var = ct2.j.f3977b;
            uc ucVar = new uc();
            Objects.requireNonNull(at2Var);
            c.d.b.a.e.a.p pVarD = new ys2(at2Var, contextK, "ca-app-pub-6227804960857241/6680202968", ucVar).d(contextK, false);
            try {
                pVarD.O2(new yf(new z(this)));
            } catch (RemoteException e2) {
                b.v.c.w1("Failed to add google native ad listener", e2);
            }
            try {
                pVarD.r3(new b5(4, false, -1, false, 0, new d2(new c.d.b.a.a.r(new c.d.b.a.a.r.a())), false, 0));
            } catch (RemoteException e3) {
                b.v.c.w1("Failed to specify native ad options", e3);
            }
            try {
                pVarD.C1(new zr2(new a0(this)));
            } catch (RemoteException e4) {
                b.v.c.w1("Failed to set AdListener.", e4);
            }
            gs2 gs2Var = gs2.f4851a;
            try {
                dVar = new c.d.b.a.a.d(contextK, pVarD.c(), gs2Var);
            } catch (RemoteException e5) {
                b.v.c.p1("Failed to build AdLoader.", e5);
                dVar = new c.d.b.a.a.d(contextK, new s1(new t1()), gs2Var);
            }
            g1 g1Var = new g1();
            g1Var.f4679d.add("B3EEABB8EE11C2BE770B684D95219ECB");
            try {
                dVar.f2963c.T(dVar.f2961a.a(dVar.f2962b, new h1(g1Var)));
            } catch (RemoteException e6) {
                b.v.c.p1("Failed to load ad.", e6);
            }
        }
        return viewInflate;
    }
}
