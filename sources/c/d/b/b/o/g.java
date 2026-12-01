package c.d.b.b.o;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.List;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class g<S> extends x<S> {
    public static final /* synthetic */ int f0 = 0;
    public int V;
    public c.d.b.b.o.d<S> W;
    public c.d.b.b.o.a X;
    public s Y;
    public e Z;
    public c.d.b.b.o.c a0;
    public RecyclerView b0;
    public RecyclerView c0;
    public View d0;
    public View e0;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f10120b;

        public a(int i) {
            this.f10120b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = g.this.c0;
            int i = this.f10120b;
            if (recyclerView.y) {
                return;
            }
            RecyclerView.m mVar = recyclerView.n;
            if (mVar == null) {
                Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                mVar.W0(recyclerView, recyclerView.h0, i);
            }
        }
    }

    public class b extends b.i.j.a {
        public b(g gVar) {
        }

        @Override // b.i.j.a
        public void d(View view, b.i.j.b0.b bVar) {
            this.f1500a.onInitializeAccessibilityNodeInfo(view, bVar.f1521a);
            bVar.i(null);
        }
    }

    public class c extends y {
        public final /* synthetic */ int G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.G = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void Z0(RecyclerView.x xVar, int[] iArr) {
            if (this.G == 0) {
                iArr[0] = g.this.c0.getWidth();
                iArr[1] = g.this.c0.getWidth();
            } else {
                iArr[0] = g.this.c0.getHeight();
                iArr[1] = g.this.c0.getHeight();
            }
        }
    }

    public class d implements f {
        public d() {
        }
    }

    public enum e {
        DAY,
        YEAR
    }

    public interface f {
    }

    public final void A0(int i) {
        this.c0.post(new a(i));
    }

    public void B0(s sVar) {
        RecyclerView recyclerView;
        int i;
        v vVar = (v) this.c0.getAdapter();
        int iV = vVar.f10154d.f10092b.v(sVar);
        int iF = iV - vVar.f(this.Y);
        boolean z = Math.abs(iF) > 3;
        boolean z2 = iF > 0;
        this.Y = sVar;
        if (!z || !z2) {
            if (z) {
                recyclerView = this.c0;
                i = iV + 3;
            }
            A0(iV);
        }
        recyclerView = this.c0;
        i = iV - 3;
        recyclerView.i0(i);
        A0(iV);
    }

    public void C0(e eVar) {
        this.Z = eVar;
        if (eVar == e.YEAR) {
            this.b0.getLayoutManager().M0(((c0) this.b0.getAdapter()).e(this.Y.f10145d));
            this.d0.setVisibility(0);
            this.e0.setVisibility(8);
        } else if (eVar == e.DAY) {
            this.d0.setVisibility(8);
            this.e0.setVisibility(0);
            B0(this.Y);
        }
    }

    @Override // b.m.b.m
    public void M(Bundle bundle) {
        super.M(bundle);
        if (bundle == null) {
            bundle = this.g;
        }
        this.V = bundle.getInt("THEME_RES_ID_KEY");
        this.W = (c.d.b.b.o.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.X = (c.d.b.b.o.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.Y = (s) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // b.m.b.m
    public View P(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        b.r.b.u uVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(k(), this.V);
        this.a0 = new c.d.b.b.o.c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        s sVar = this.X.f10092b;
        if (o.E0(contextThemeWrapper)) {
            i = R.layout.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i = R.layout.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(R.id.mtrl_calendar_days_of_week);
        b.i.j.p.p(gridView, new b(this));
        gridView.setAdapter((ListAdapter) new c.d.b.b.o.f());
        gridView.setNumColumns(sVar.f10146e);
        gridView.setEnabled(false);
        this.c0 = (RecyclerView) viewInflate.findViewById(R.id.mtrl_calendar_months);
        this.c0.setLayoutManager(new c(k(), i2, false, i2));
        this.c0.setTag("MONTHS_VIEW_GROUP_TAG");
        v vVar = new v(contextThemeWrapper, this.W, this.X, new d());
        this.c0.setAdapter(vVar);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) viewInflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.b0 = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.b0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.b0.setAdapter(new c0(this));
            this.b0.g(new h(this));
        }
        if (viewInflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            b.i.j.p.p(materialButton, new i(this));
            MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_previous);
            materialButton2.setTag("NAVIGATION_PREV_TAG");
            MaterialButton materialButton3 = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_next);
            materialButton3.setTag("NAVIGATION_NEXT_TAG");
            this.d0 = viewInflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
            this.e0 = viewInflate.findViewById(R.id.mtrl_calendar_day_selector_frame);
            C0(e.DAY);
            materialButton.setText(this.Y.t(viewInflate.getContext()));
            this.c0.h(new j(this, vVar, materialButton));
            materialButton.setOnClickListener(new k(this));
            materialButton3.setOnClickListener(new l(this, vVar));
            materialButton2.setOnClickListener(new m(this, vVar));
        }
        if (!o.E0(contextThemeWrapper) && (recyclerView2 = (uVar = new b.r.b.u()).f2005a) != (recyclerView = this.c0)) {
            if (recyclerView2 != null) {
                RecyclerView.q qVar = uVar.f2006b;
                List<RecyclerView.q> list = recyclerView2.j0;
                if (list != null) {
                    list.remove(qVar);
                }
                uVar.f2005a.setOnFlingListener(null);
            }
            uVar.f2005a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                uVar.f2005a.h(uVar.f2006b);
                uVar.f2005a.setOnFlingListener(uVar);
                new Scroller(uVar.f2005a.getContext(), new DecelerateInterpolator());
                uVar.b();
            }
        }
        this.c0.i0(vVar.f(this.Y));
        return viewInflate;
    }

    @Override // b.m.b.m
    public void d0(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.V);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.W);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.X);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.Y);
    }

    @Override // c.d.b.b.o.x
    public boolean y0(w<S> wVar) {
        return this.U.add(wVar);
    }

    public LinearLayoutManager z0() {
        return (LinearLayoutManager) this.c0.getLayoutManager();
    }
}
