package c.d.b.a.e.a;

import android.content.Context;
import android.view.View;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class na0 extends q80<gl2> implements gl2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public final Map<View, hl2> f6216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f6217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wf1 f6218e;

    public na0(Context context, Set<la0<gl2>> set, wf1 wf1Var) {
        super(set);
        this.f6216c = new WeakHashMap(1);
        this.f6217d = context;
        this.f6218e = wf1Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0053 A[Catch: all -> 0x0062, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000b, B:6:0x0020, B:8:0x0026, B:10:0x0038, B:11:0x004a, B:18:0x0052, B:19:0x0053, B:20:0x0059, B:27:0x0061, B:12:0x004b, B:13:0x004d, B:21:0x005a, B:22:0x005c), top: B:33:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final synchronized void M0(View view) {
        c.d.b.a.a.v.b.l0 l0Var;
        long j;
        hl2 hl2Var = this.f6216c.get(view);
        if (hl2Var == null) {
            hl2Var = new hl2(this.f6217d, view);
            hl2Var.n.add(this);
            hl2Var.e(3);
            this.f6216c.put(view, hl2Var);
        }
        if (!this.f6218e.R) {
            l0Var = hl2Var.k;
            j = hl2.q;
            synchronized (l0Var.f3089c) {
                l0Var.f3087a = j;
                return;
            }
        }
        o2<Boolean> o2Var = w2.N0;
        ct2 ct2Var = ct2.j;
        if (!((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            l0Var = hl2Var.k;
            j = hl2.q;
            synchronized (l0Var.f3089c) {
                l0Var.f3087a = j;
            }
            return;
        }
        long jLongValue = ((Long) ct2Var.f.a(w2.M0)).longValue();
        c.d.b.a.a.v.b.l0 l0Var2 = hl2Var.k;
        synchronized (l0Var2.f3089c) {
            l0Var2.f3087a = jLongValue;
        }
        return;
        throw th;
    }

    @Override // c.d.b.a.e.a.gl2
    public final synchronized void Y(final fl2 fl2Var) {
        K0(new p80(fl2Var) { // from class: c.d.b.a.e.a.ma0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final fl2 f6009a;

            {
                this.f6009a = fl2Var;
            }

            @Override // c.d.b.a.e.a.p80
            public final void a(Object obj) {
                ((gl2) obj).Y(this.f6009a);
            }
        });
    }
}
