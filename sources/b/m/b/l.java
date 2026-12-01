package b.m.b;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.LiveData;
import b.m.b.c0.m;
import java.util.Objects;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class l extends m implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler U;
    public boolean d0;
    public Dialog f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public Runnable V = new a();
    public DialogInterface.OnCancelListener W = new b();
    public DialogInterface.OnDismissListener X = new c();
    public int Y = 0;
    public int Z = 0;
    public boolean a0 = true;
    public boolean b0 = true;
    public int c0 = -1;
    public b.p.n<b.p.g> e0 = new d();
    public boolean j0 = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            l lVar = l.this;
            lVar.X.onDismiss(lVar.f0);
        }
    }

    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            l lVar = l.this;
            Dialog dialog = lVar.f0;
            if (dialog != null) {
                lVar.onCancel(dialog);
            }
        }
    }

    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            l lVar = l.this;
            Dialog dialog = lVar.f0;
            if (dialog != null) {
                lVar.onDismiss(dialog);
            }
        }
    }

    public class d implements b.p.n<b.p.g> {
        public d() {
        }
    }

    public class e extends v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v f1746a;

        public e(v vVar) {
            this.f1746a = vVar;
        }

        @Override // b.m.b.v
        public View e(int i) {
            if (this.f1746a.f()) {
                return this.f1746a.e(i);
            }
            Dialog dialog = l.this.f0;
            if (dialog != null) {
                return dialog.findViewById(i);
            }
            return null;
        }

        @Override // b.m.b.v
        public boolean f() {
            return this.f1746a.f() || l.this.j0;
        }
    }

    public final Dialog A0() {
        Dialog dialog = this.f0;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void B0(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void C0(c0 c0Var, String str) {
        this.h0 = false;
        this.i0 = true;
        b.m.b.a aVar = new b.m.b.a(c0Var);
        aVar.d(0, this, str, 1);
        aVar.c();
    }

    @Override // b.m.b.m
    public void J(Context context) {
        super.J(context);
        b.p.m<b.p.g> mVar = this.Q;
        b.p.n<b.p.g> nVar = this.e0;
        Objects.requireNonNull(mVar);
        LiveData.a("observeForever");
        LiveData.b bVar = new LiveData.b(mVar, nVar);
        LiveData<b.p.g>.c cVarK = mVar.f170b.k(nVar, bVar);
        if (cVarK instanceof LiveData.LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVarK == null) {
            bVar.h(true);
        }
        if (this.i0) {
            return;
        }
        this.h0 = false;
    }

    @Override // b.m.b.m
    public void M(Bundle bundle) {
        super.M(bundle);
        this.U = new Handler();
        this.b0 = this.x == 0;
        if (bundle != null) {
            this.Y = bundle.getInt("android:style", 0);
            this.Z = bundle.getInt("android:theme", 0);
            this.a0 = bundle.getBoolean("android:cancelable", true);
            this.b0 = bundle.getBoolean("android:showsDialog", this.b0);
            this.c0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // b.m.b.m
    public void R() {
        this.D = true;
        Dialog dialog = this.f0;
        if (dialog != null) {
            this.g0 = true;
            dialog.setOnDismissListener(null);
            this.f0.dismiss();
            if (!this.h0) {
                onDismiss(this.f0);
            }
            this.f0 = null;
            this.j0 = false;
        }
    }

    @Override // b.m.b.m
    public void S() {
        this.D = true;
        if (!this.i0 && !this.h0) {
            this.h0 = true;
        }
        this.Q.f(this.e0);
    }

    @Override // b.m.b.m
    public LayoutInflater T(Bundle bundle) {
        StringBuilder sb;
        String str;
        LayoutInflater layoutInflaterR = r();
        boolean z = this.b0;
        if (!z || this.d0) {
            if (c0.N(2)) {
                String str2 = "getting layout inflater for DialogFragment " + this;
                if (this.b0) {
                    sb = new StringBuilder();
                    str = "mCreatingDialog = true: ";
                } else {
                    sb = new StringBuilder();
                    str = "mShowsDialog = false: ";
                }
                sb.append(str);
                sb.append(str2);
                Log.d("FragmentManager", sb.toString());
            }
            return layoutInflaterR;
        }
        if (z && !this.j0) {
            try {
                this.d0 = true;
                Dialog dialogZ0 = z0(bundle);
                this.f0 = dialogZ0;
                if (this.b0) {
                    B0(dialogZ0, this.Y);
                    Context contextK = k();
                    if (contextK instanceof Activity) {
                        this.f0.setOwnerActivity((Activity) contextK);
                    }
                    this.f0.setCancelable(this.a0);
                    this.f0.setOnCancelListener(this.W);
                    this.f0.setOnDismissListener(this.X);
                    this.j0 = true;
                } else {
                    this.f0 = null;
                }
                this.d0 = false;
            } catch (Throwable th) {
                this.d0 = false;
                throw th;
            }
        }
        if (c0.N(2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.f0;
        return dialog != null ? layoutInflaterR.cloneInContext(dialog.getContext()) : layoutInflaterR;
    }

    @Override // b.m.b.m
    public v c() {
        return new e(new m.a());
    }

    @Override // b.m.b.m
    public void d0(Bundle bundle) {
        Dialog dialog = this.f0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.Y;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.Z;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.a0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.b0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.c0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // b.m.b.m
    public void e0() {
        this.D = true;
        Dialog dialog = this.f0;
        if (dialog != null) {
            this.g0 = false;
            dialog.show();
            View decorView = this.f0.getWindow().getDecorView();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // b.m.b.m
    public void f0() {
        this.D = true;
        Dialog dialog = this.f0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // b.m.b.m
    public void h0(Bundle bundle) {
        Bundle bundle2;
        this.D = true;
        if (this.f0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f0.onRestoreInstanceState(bundle2);
    }

    @Override // b.m.b.m
    public void i0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.i0(layoutInflater, viewGroup, bundle);
        if (this.F != null || this.f0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f0.onRestoreInstanceState(bundle2);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.g0) {
            return;
        }
        if (c0.N(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        y0(true, true);
    }

    public final void y0(boolean z, boolean z2) {
        if (this.h0) {
            return;
        }
        this.h0 = true;
        this.i0 = false;
        Dialog dialog = this.f0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.U.getLooper()) {
                    onDismiss(this.f0);
                } else {
                    this.U.post(this.V);
                }
            }
        }
        this.g0 = true;
        if (this.c0 >= 0) {
            c0 c0VarT = t();
            int i = this.c0;
            if (i < 0) {
                throw new IllegalArgumentException(c.a.a.a.a.r("Bad id: ", i));
            }
            c0VarT.A(c0VarT.new m(null, i, 1), false);
            this.c0 = -1;
            return;
        }
        b.m.b.a aVar = new b.m.b.a(t());
        c0 c0Var = this.s;
        if (c0Var != null && c0Var != aVar.p) {
            StringBuilder sbJ = c.a.a.a.a.j("Cannot remove Fragment attached to a different FragmentManager. Fragment ");
            sbJ.append(toString());
            sbJ.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(sbJ.toString());
        }
        aVar.b(new k0.a(3, this));
        if (z) {
            aVar.g(true);
        } else {
            aVar.c();
        }
    }

    public Dialog z0(Bundle bundle) {
        if (c0.N(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(m0(), this.Z);
    }
}
