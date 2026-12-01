package e.a.a;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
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
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import tech.maryandrew.mangacolorizer.AddFileActivity;
import tech.maryandrew.mangacolorizer.R;
import tech.maryandrew.mangacolorizer.Utils;
import tech.maryandrew.mangacolorizer.ViewPagerActivity;

/* JADX INFO: loaded from: classes.dex */
public class j extends b.m.b.m {
    public static final /* synthetic */ int s0 = 0;
    public HashMap<String, Integer> U;
    public RelativeLayout V;
    public RelativeLayout W;
    public ProgressBar X;
    public NestedScrollView Y;
    public RecyclerView Z;
    public CardView a0;
    public ImageView b0;
    public TextView c0;
    public TextView d0;
    public TextView e0;
    public ImageView f0;
    public e.a.a.c g0;
    public FrameLayout h0;
    public FrameLayout i0;
    public ViewGroup j0;
    public c.d.b.a.a.y.b k0;
    public NativeAdView l0;
    public ImageView m0;
    public TextView n0;
    public TextView o0;
    public TextView p0;
    public TextView q0;
    public boolean r0 = false;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(j.this.k(), (Class<?>) ViewPagerActivity.class);
            intent.putExtra("pageNo", j.this.g0.f10849b - 1);
            j jVar = j.this;
            intent.putExtra("totalPages", jVar.U.get(jVar.g0.f10848a));
            intent.putExtra("parentDir", j.this.g0.f10850c.getAbsolutePath());
            j.this.k().startActivity(intent);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(j.this.k(), (Class<?>) ViewPagerActivity.class);
            intent.putExtra("pageNo", j.this.g0.f10849b - 1);
            j jVar = j.this;
            intent.putExtra("totalPages", jVar.U.get(jVar.g0.f10848a));
            intent.putExtra("parentDir", j.this.g0.f10850c.getAbsolutePath());
            j.this.k().startActivity(intent);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(j.this.k(), (Class<?>) AddFileActivity.class);
            intent.addFlags(1);
            intent.addFlags(335544320);
            j.this.k().startActivity(intent);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList[] f10863b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j.this.X.setVisibility(8);
                e.a.a.f fVar = new e.a.a.f(j.this.k(), 1);
                fVar.e(d.this.f10863b[0]);
                j.this.Z.setAdapter(fVar);
                j.this.Z.setVisibility(0);
                j.this.Z.setLayoutManager(new GridLayoutManager(j.this.k(), 2));
            }
        }

        public d(ArrayList[] arrayListArr) {
            this.f10863b = arrayListArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10863b[0] = Utils.g;
            j.this.g().runOnUiThread(new a());
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList[] f10866b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j.this.X.setVisibility(8);
                e.a.a.f fVar = new e.a.a.f(j.this.k(), 1);
                fVar.e(e.this.f10866b[0]);
                j.this.Z.setAdapter(fVar);
                j.this.Z.setVisibility(0);
                j.this.Z.setLayoutManager(new GridLayoutManager(j.this.k(), 2));
            }
        }

        public e(ArrayList[] arrayListArr) {
            this.f10866b = arrayListArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList[] arrayListArr = this.f10866b;
            Context contextK = j.this.k();
            boolean z = Utils.f10963a;
            Utils.r = new ArrayList<>();
            Utils.o = Utils.k(contextK);
            Utils.n = Utils.h(contextK);
            Object[] array = Utils.o.keySet().toArray();
            if (Utils.f == null) {
                Utils.o(contextK);
            }
            HashSet hashSet = new HashSet();
            Arrays.sort(array, Collections.reverseOrder());
            for (Object obj : array) {
                long jLongValue = ((Long) obj).longValue();
                String str = Utils.o.get(Long.valueOf(jLongValue));
                if (!hashSet.contains(str)) {
                    hashSet.add(str);
                    if (Utils.f.containsKey(str)) {
                        e.a.a.c cVar = new e.a.a.c(str);
                        Utils.f.get(str).intValue();
                        Utils.r.add(cVar);
                    }
                } else if (Utils.o.containsKey(Long.valueOf(jLongValue))) {
                    Utils.o.remove(Long.valueOf(jLongValue));
                }
            }
            arrayListArr[0] = Utils.r;
            j.this.g().runOnUiThread(new a());
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList[] f10869b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j.this.X.setVisibility(8);
                e.a.a.f fVar = new e.a.a.f(j.this.k(), 1);
                fVar.e(f.this.f10869b[0]);
                j.this.Z.setAdapter(fVar);
                j.this.Z.setVisibility(0);
                j.this.Z.setLayoutManager(new GridLayoutManager(j.this.k(), 2));
            }
        }

        public f(ArrayList[] arrayListArr) {
            this.f10869b = arrayListArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList[] arrayListArr = this.f10869b;
            Context contextK = j.this.k();
            boolean z = Utils.f10963a;
            Utils.s = new ArrayList<>();
            Utils.q = Utils.l(contextK);
            Utils.p = Utils.i(contextK);
            Object[] array = Utils.q.keySet().toArray();
            if (Utils.f == null) {
                Utils.o(contextK);
            }
            Arrays.sort(array, Collections.reverseOrder());
            HashSet hashSet = new HashSet();
            for (Object obj : array) {
                long jLongValue = ((Long) obj).longValue();
                String str = Utils.q.get(Long.valueOf(jLongValue));
                if (!hashSet.contains(str)) {
                    hashSet.add(str);
                    if (Utils.f.containsKey(str)) {
                        e.a.a.c cVar = new e.a.a.c(str);
                        Utils.f.get(str).intValue();
                        Utils.s.add(cVar);
                    }
                } else if (Utils.q.containsKey(Long.valueOf(jLongValue))) {
                    Utils.q.remove(Long.valueOf(jLongValue));
                }
            }
            arrayListArr[0] = Utils.s;
            if (j.this.g() == null) {
                return;
            }
            j.this.g().runOnUiThread(new a());
        }
    }

    public final void A0() {
        Utils.t(1, k());
        ArrayList[] arrayListArr = {new ArrayList()};
        this.X.setVisibility(0);
        this.Z.setVisibility(8);
        y0();
        this.r0 = false;
        this.q0.setText(C(R.string.sort_by) + " : " + C(R.string.last_added));
        new Thread(new e(arrayListArr)).start();
    }

    public final void B0() {
        Utils.t(2, k());
        this.r0 = true;
        ArrayList[] arrayListArr = {new ArrayList()};
        this.X.setVisibility(0);
        this.Z.setVisibility(8);
        y0();
        this.q0.setText(C(R.string.sort_by) + " : " + C(R.string.last_opened));
        new Thread(new f(arrayListArr)).start();
    }

    public final void C0() {
        if (Utils.g.isEmpty()) {
            this.e0.setVisibility(0);
            this.f0.setVisibility(0);
            this.Y.setVisibility(8);
        } else {
            this.e0.setVisibility(8);
            this.f0.setVisibility(8);
            this.Y.setVisibility(0);
        }
    }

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
        this.U = Utils.f;
        this.j0 = viewGroup;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
        Utils.u(g(), k());
        new e.a.a.f(k(), 1);
        this.Z = (RecyclerView) viewInflate.findViewById(R.id.BooksRecView);
        FloatingActionButton floatingActionButton = (FloatingActionButton) viewInflate.findViewById(R.id.fabAddFile);
        this.a0 = (CardView) viewInflate.findViewById(R.id.lastReadRelativeLayout);
        this.b0 = (ImageView) viewInflate.findViewById(R.id.lastReadImage);
        this.d0 = (TextView) viewInflate.findViewById(R.id.txtLastReadTitle);
        this.c0 = (TextView) viewInflate.findViewById(R.id.txtProgress);
        this.V = (RelativeLayout) viewInflate.findViewById(R.id.btnSortBy);
        this.W = (RelativeLayout) viewInflate.findViewById(R.id.options);
        this.n0 = (TextView) viewInflate.findViewById(R.id.name);
        this.o0 = (TextView) viewInflate.findViewById(R.id.lastCreated);
        this.p0 = (TextView) viewInflate.findViewById(R.id.lastOP);
        this.m0 = (ImageView) viewInflate.findViewById(R.id.btnSortDropDown);
        this.q0 = (TextView) viewInflate.findViewById(R.id.txtSortBy);
        this.X = (ProgressBar) viewInflate.findViewById(R.id.progress);
        this.Y = (NestedScrollView) viewInflate.findViewById(R.id.scrollView);
        this.e0 = (TextView) viewInflate.findViewById(R.id.txtdirection);
        this.f0 = (ImageView) viewInflate.findViewById(R.id.arrow);
        k();
        TextView textView = (TextView) viewInflate.findViewById(R.id.appTitle);
        Locale.getDefault().getLanguage();
        textView.setText(" M  a  n  g  a    C  o  l  o  r  i  z  e  r ");
        C0();
        y0();
        Context contextK = k();
        boolean z = Utils.f10963a;
        int i = contextK.getSharedPreferences("shared preferences", 0).getInt("lastSorted", 1);
        Utils.m = i;
        if (i == 0) {
            z0();
        } else if (i == 1) {
            A0();
        } else if (i == 2) {
            B0();
        }
        this.V.setOnClickListener(new k(this));
        this.Z.setOnTouchListener(new l(this));
        this.h0 = (FrameLayout) viewInflate.findViewById(R.id.fl_adplaceholder);
        this.i0 = (FrameLayout) viewInflate.findViewById(R.id.emptySpace);
        NativeAdView nativeAdView = (NativeAdView) viewInflate.findViewById(R.id.nativeAdView);
        this.l0 = nativeAdView;
        nativeAdView.setVisibility(8);
        e.a.a.c cVarG = Utils.g(k());
        this.g0 = cVarG;
        if (cVarG != null) {
            cVarG.f10850c = new File(Utils.e(k()) + "/Comic/" + this.g0.f10848a);
            this.d0.setText(this.g0.f10848a);
            TextView textView2 = this.c0;
            StringBuilder sbJ = c.a.a.a.a.j("(");
            sbJ.append(String.valueOf(this.g0.f10849b));
            sbJ.append(" of ");
            sbJ.append(this.U.get(this.g0.f10848a));
            sbJ.append(")");
            textView2.setText(sbJ.toString());
            c.b.a.g<Bitmap> gVarK = c.b.a.b.d(k()).k();
            gVarK.G = this.g0.f10850c.getAbsolutePath() + "/" + new DecimalFormat("000").format(this.g0.f10849b) + ".jpeg";
            gVarK.J = true;
            gVarK.s(this.b0);
            this.a0.setVisibility(0);
            this.a0.setOnClickListener(new b());
        }
        try {
            int length = this.g0.f10850c.list().length;
        } catch (NullPointerException unused) {
            this.a0.setVisibility(8);
        }
        Context contextK2 = k();
        b.v.c.h(contextK2, "context cannot be null");
        at2 at2Var = ct2.j.f3977b;
        uc ucVar = new uc();
        Objects.requireNonNull(at2Var);
        c.d.b.a.e.a.p pVarD = new ys2(at2Var, contextK2, "ca-app-pub-6227804960857241/7560124071", ucVar).d(contextK2, false);
        try {
            pVarD.O2(new yf(new h(this)));
        } catch (RemoteException e2) {
            b.v.c.w1("Failed to add google native ad listener", e2);
        }
        try {
            pVarD.r3(new b5(4, false, -1, false, 0, new d2(new c.d.b.a.a.r(new c.d.b.a.a.r.a())), false, 0));
        } catch (RemoteException e3) {
            b.v.c.w1("Failed to specify native ad options", e3);
        }
        try {
            pVarD.C1(new zr2(new i(this)));
        } catch (RemoteException e4) {
            b.v.c.w1("Failed to set AdListener.", e4);
        }
        gs2 gs2Var = gs2.f4851a;
        try {
            dVar = new c.d.b.a.a.d(contextK2, pVarD.c(), gs2Var);
        } catch (RemoteException e5) {
            b.v.c.p1("Failed to build AdLoader.", e5);
            dVar = new c.d.b.a.a.d(contextK2, new s1(new t1()), gs2Var);
        }
        g1 g1Var = new g1();
        g1Var.f4679d.add("B3EEABB8EE11C2BE770B684D95219ECB");
        try {
            dVar.f2963c.T(dVar.f2961a.a(dVar.f2962b, new h1(g1Var)));
        } catch (RemoteException e6) {
            b.v.c.p1("Failed to load ad.", e6);
        }
        floatingActionButton.setOnClickListener(new c());
        return viewInflate;
    }

    @Override // b.m.b.m
    public void Y() {
        this.Y.getScrollY();
        boolean z = Utils.f10963a;
        this.D = true;
    }

    @Override // b.m.b.m
    public void c0() {
        this.D = true;
        C0();
        this.U = Utils.f;
        e.a.a.c cVarG = Utils.g(k());
        this.g0 = cVarG;
        if (cVarG != null) {
            cVarG.f10850c = new File(Utils.e(k()) + "/Comic/" + this.g0.f10848a);
            try {
                e.a.a.c cVar = this.g0;
                if (cVar.f10849b > this.U.get(cVar.f10848a).intValue()) {
                    e.a.a.c cVar2 = this.g0;
                    cVar2.a(this.U.get(cVar2.f10848a).intValue(), this.U.get(this.g0.f10848a).intValue());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.d0.setText(this.g0.f10848a);
            TextView textView = this.c0;
            StringBuilder sbJ = c.a.a.a.a.j("(");
            sbJ.append(String.valueOf(this.g0.f10849b));
            sbJ.append(" of ");
            sbJ.append(this.U.get(this.g0.f10848a));
            sbJ.append(")");
            textView.setText(sbJ.toString());
            c.b.a.g gVarK = c.b.a.b.d(k()).k().k(new c.b.a.q.d(String.valueOf(System.currentTimeMillis())));
            gVarK.G = this.g0.f10850c.getAbsolutePath() + "/" + new DecimalFormat("000").format(this.g0.f10849b) + ".jpeg";
            gVarK.J = true;
            gVarK.s(this.b0);
            this.a0.setVisibility(0);
            this.a0.setOnClickListener(new a());
        }
        try {
            int length = this.g0.f10850c.list().length;
        } catch (NullPointerException unused) {
            this.a0.setVisibility(8);
        }
        if (this.r0) {
            B0();
        }
    }

    public final void y0() {
        this.W.setVisibility(8);
        this.m0.setImageResource(R.drawable.ic_round_keyboard_arrow_down_24);
    }

    public final void z0() {
        Utils.t(0, k());
        ArrayList[] arrayListArr = {new ArrayList()};
        this.X.setVisibility(0);
        this.Z.setVisibility(8);
        y0();
        this.r0 = false;
        this.q0.setText(C(R.string.sort_by) + " : " + C(R.string.name));
        new Thread(new d(arrayListArr)).start();
    }
}
