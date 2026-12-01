package b.b.h;

import android.view.View;
import android.view.animation.Interpolator;
import b.i.j.w;
import b.i.j.x;
import b.i.j.y;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f834e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f831b = -1;
    public final y f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<w> f830a = new ArrayList<>();

    public class a extends y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f835a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f836b = 0;

        public a() {
        }

        @Override // b.i.j.x
        public void b(View view) {
            int i = this.f836b + 1;
            this.f836b = i;
            if (i == g.this.f830a.size()) {
                x xVar = g.this.f833d;
                if (xVar != null) {
                    xVar.b(null);
                }
                this.f836b = 0;
                this.f835a = false;
                g.this.f834e = false;
            }
        }

        @Override // b.i.j.y, b.i.j.x
        public void c(View view) {
            if (this.f835a) {
                return;
            }
            this.f835a = true;
            x xVar = g.this.f833d;
            if (xVar != null) {
                xVar.c(null);
            }
        }
    }

    public void a() {
        if (this.f834e) {
            Iterator<w> it = this.f830a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f834e = false;
        }
    }

    public void b() {
        View view;
        if (this.f834e) {
            return;
        }
        for (w wVar : this.f830a) {
            long j = this.f831b;
            if (j >= 0) {
                wVar.c(j);
            }
            Interpolator interpolator = this.f832c;
            if (interpolator != null && (view = wVar.f1584a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f833d != null) {
                wVar.d(this.f);
            }
            View view2 = wVar.f1584a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f834e = true;
    }
}
