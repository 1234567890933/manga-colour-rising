package b.m.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class p extends ComponentActivity {
    public final x i;
    public final b.p.h j;
    public boolean k;
    public boolean l;
    public boolean m;

    public class a extends z<p> implements b.p.w, b.a.c, b.a.e.e, g0 {
        public a() {
            super(p.this);
        }

        @Override // b.p.g
        public b.p.d a() {
            return p.this.j;
        }

        @Override // b.a.c
        public OnBackPressedDispatcher b() {
            return p.this.g;
        }

        @Override // b.m.b.g0
        public void c(c0 c0Var, m mVar) {
            p.this.r();
        }

        @Override // b.m.b.v
        public View e(int i) {
            return p.this.findViewById(i);
        }

        @Override // b.m.b.v
        public boolean f() {
            Window window = p.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // b.m.b.z
        public p g() {
            return p.this;
        }

        @Override // b.m.b.z
        public LayoutInflater h() {
            return p.this.getLayoutInflater().cloneInContext(p.this);
        }

        @Override // b.a.e.e
        public b.a.e.d i() {
            return p.this.h;
        }

        @Override // b.p.w
        public b.p.v j() {
            return p.this.j();
        }

        @Override // b.m.b.z
        public boolean k(m mVar) {
            return !p.this.isFinishing();
        }

        @Override // b.m.b.z
        public void l() {
            p.this.s();
        }
    }

    public p() {
        a aVar = new a();
        b.i.b.e.f(aVar, "callbacks == null");
        this.i = new x(aVar);
        this.j = new b.p.h(this);
        this.m = true;
        this.f4e.f2095b.b("android:support:fragments", new n(this));
        o oVar = new o(this);
        b.a.d.a aVar2 = this.f2c;
        if (aVar2.f372b != null) {
            oVar.a(aVar2.f372b);
        }
        aVar2.f371a.add(oVar);
    }

    public static boolean q(c0 c0Var, b.p.d.b bVar) {
        b.p.d.b bVar2 = b.p.d.b.STARTED;
        boolean zQ = false;
        for (m mVar : c0Var.f1670c.i()) {
            if (mVar != null) {
                z<?> zVar = mVar.t;
                if ((zVar == null ? null : zVar.g()) != null) {
                    zQ |= q(mVar.i(), bVar);
                }
                w0 w0Var = mVar.P;
                if (w0Var != null) {
                    w0Var.e();
                    if (w0Var.f1827c.f1879b.compareTo(bVar2) >= 0) {
                        b.p.h hVar = mVar.P.f1827c;
                        hVar.c("setCurrentState");
                        hVar.f(bVar);
                        zQ = true;
                    }
                }
                if (mVar.O.f1879b.compareTo(bVar2) >= 0) {
                    b.p.h hVar2 = mVar.O;
                    hVar2.c("setCurrentState");
                    hVar2.f(bVar);
                    zQ = true;
                }
            }
        }
        return zQ;
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.k);
        printWriter.print(" mResumed=");
        printWriter.print(this.l);
        printWriter.print(" mStopped=");
        printWriter.print(this.m);
        if (getApplication() != null) {
            b.q.a.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
        }
        this.i.f1829a.f1859e.y(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.i.a();
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.i.a();
        this.i.f1829a.f1859e.k(configuration);
    }

    @Override // androidx.activity.ComponentActivity, b.i.b.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.j.d(b.p.d.a.ON_CREATE);
        this.i.f1829a.f1859e.m();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return super.onCreatePanelMenu(i, menu);
        }
        boolean zOnCreatePanelMenu = super.onCreatePanelMenu(i, menu);
        x xVar = this.i;
        return zOnCreatePanelMenu | xVar.f1829a.f1859e.n(menu, getMenuInflater());
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.i.f1829a.f1859e.f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.i.f1829a.f1859e.o();
        this.j.d(b.p.d.a.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.i.f1829a.f1859e.p();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.i.f1829a.f1859e.r(menuItem);
        }
        if (i != 6) {
            return false;
        }
        return this.i.f1829a.f1859e.l(menuItem);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        this.i.f1829a.f1859e.q(z);
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.i.a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.i.f1829a.f1859e.s(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.l = false;
        this.i.f1829a.f1859e.w(5);
        this.j.d(b.p.d.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        this.i.f1829a.f1859e.u(z);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.j.d(b.p.d.a.ON_RESUME);
        c0 c0Var = this.i.f1829a.f1859e;
        c0Var.B = false;
        c0Var.C = false;
        c0Var.J.g = false;
        c0Var.w(7);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return i == 0 ? super.onPreparePanel(0, view, menu) | this.i.f1829a.f1859e.v(menu) : super.onPreparePanel(i, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.i.a();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.l = true;
        this.i.a();
        this.i.f1829a.f1859e.C(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.m = false;
        if (!this.k) {
            this.k = true;
            c0 c0Var = this.i.f1829a.f1859e;
            c0Var.B = false;
            c0Var.C = false;
            c0Var.J.g = false;
            c0Var.w(4);
        }
        this.i.a();
        this.i.f1829a.f1859e.C(true);
        this.j.d(b.p.d.a.ON_START);
        c0 c0Var2 = this.i.f1829a.f1859e;
        c0Var2.B = false;
        c0Var2.C = false;
        c0Var2.J.g = false;
        c0Var2.w(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.i.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.m = true;
        while (q(p(), b.p.d.b.CREATED)) {
        }
        c0 c0Var = this.i.f1829a.f1859e;
        c0Var.C = true;
        c0Var.J.g = true;
        c0Var.w(4);
        this.j.d(b.p.d.a.ON_STOP);
    }

    public c0 p() {
        return this.i.f1829a.f1859e;
    }

    @Deprecated
    public void r() {
    }

    @Deprecated
    public void s() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.i.f1829a.f1859e.f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}
