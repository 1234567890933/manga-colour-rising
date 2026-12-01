package c.d.b.b.d;

import android.view.View;
import b.i.j.p;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f10008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10012e;

    public h(View view) {
        this.f10008a = view;
    }

    public void a() {
        View view = this.f10008a;
        int top = this.f10011d - (view.getTop() - this.f10009b);
        AtomicInteger atomicInteger = p.f1567a;
        view.offsetTopAndBottom(top);
        View view2 = this.f10008a;
        view2.offsetLeftAndRight(this.f10012e - (view2.getLeft() - this.f10010c));
    }
}
