package b.m.b;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class m implements ComponentCallbacks, View.OnCreateContextMenuListener, b.p.g, b.p.w, b.t.c {
    public static final Object T = new Object();
    public boolean A;
    public boolean B;
    public boolean D;
    public ViewGroup E;
    public View F;
    public boolean G;
    public b I;
    public boolean J;
    public float K;
    public LayoutInflater L;
    public boolean M;
    public b.p.h O;
    public w0 P;
    public b.t.b R;
    public final ArrayList<d> S;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f1752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SparseArray<Parcelable> f1753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bundle f1754e;
    public Bundle g;
    public m h;
    public int j;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public c0 s;
    public z<?> t;
    public m v;
    public int w;
    public int x;
    public String y;
    public boolean z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1751b = -1;
    public String f = UUID.randomUUID().toString();
    public String i = null;
    public Boolean k = null;
    public c0 u = new d0();
    public boolean C = true;
    public boolean H = true;
    public b.p.d.b N = b.p.d.b.RESUMED;
    public b.p.m<b.p.g> Q = new b.p.m<>();

    public class a extends v {
        public a() {
        }

        @Override // b.m.b.v
        public View e(int i) {
            View view = m.this.F;
            if (view != null) {
                return view.findViewById(i);
            }
            StringBuilder sbJ = c.a.a.a.a.j("Fragment ");
            sbJ.append(m.this);
            sbJ.append(" does not have a view");
            throw new IllegalStateException(sbJ.toString());
        }

        @Override // b.m.b.v
        public boolean f() {
            return m.this.F != null;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f1756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Animator f1757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1759d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1760e;
        public int f;
        public int g;
        public int h;
        public ArrayList<String> i;
        public ArrayList<String> j;
        public Object k;
        public Object l;
        public Object m;
        public float n;
        public View o;
        public e p;
        public boolean q;

        public b() {
            Object obj = m.T;
            this.k = obj;
            this.l = obj;
            this.m = obj;
            this.n = 1.0f;
            this.o = null;
        }
    }

    public static class c extends RuntimeException {
        public c(String str, Exception exc) {
            super(str, exc);
        }
    }

    public static abstract class d {
        public abstract void a();
    }

    public interface e {
    }

    public m() {
        new AtomicInteger();
        this.S = new ArrayList<>();
        this.O = new b.p.h(this);
        this.R = new b.t.b(this);
    }

    public Object A() {
        b bVar = this.I;
        if (bVar == null) {
            return null;
        }
        Objects.requireNonNull(bVar);
        return null;
    }

    public Object B() {
        b bVar = this.I;
        if (bVar == null) {
            return null;
        }
        Object obj = bVar.m;
        if (obj != T) {
            return obj;
        }
        A();
        return null;
    }

    public final String C(int i) {
        return y().getString(i);
    }

    public final boolean D() {
        return this.r > 0;
    }

    public boolean E() {
        b bVar = this.I;
        return false;
    }

    public final boolean F() {
        m mVar = this.v;
        return mVar != null && (mVar.m || mVar.F());
    }

    @Deprecated
    public void G() {
        this.D = true;
    }

    @Deprecated
    public void H(int i, int i2, Intent intent) {
        if (c0.N(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    @Deprecated
    public void I() {
        this.D = true;
    }

    public void J(Context context) {
        this.D = true;
        z<?> zVar = this.t;
        if ((zVar == null ? null : zVar.f1856b) != null) {
            this.D = false;
            I();
        }
    }

    @Deprecated
    public void K() {
    }

    public boolean L() {
        return false;
    }

    public void M(Bundle bundle) {
        Parcelable parcelable;
        this.D = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.u.Z(parcelable);
            this.u.m();
        }
        c0 c0Var = this.u;
        if (c0Var.p >= 1) {
            return;
        }
        c0Var.m();
    }

    public Animation N() {
        return null;
    }

    public Animator O() {
        return null;
    }

    public View P(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void Q() {
        this.D = true;
    }

    public void R() {
        this.D = true;
    }

    public void S() {
        this.D = true;
    }

    public LayoutInflater T(Bundle bundle) {
        return r();
    }

    public void U() {
    }

    @Deprecated
    public void V() {
        this.D = true;
    }

    public void W(AttributeSet attributeSet, Bundle bundle) {
        this.D = true;
        z<?> zVar = this.t;
        if ((zVar == null ? null : zVar.f1856b) != null) {
            this.D = false;
            V();
        }
    }

    public void X() {
    }

    public void Y() {
        this.D = true;
    }

    public void Z() {
    }

    @Override // b.p.g
    public b.p.d a() {
        return this.O;
    }

    public void a0() {
    }

    @Deprecated
    public void b0() {
    }

    public v c() {
        return new a();
    }

    public void c0() {
        this.D = true;
    }

    @Override // b.t.c
    public final b.t.a d() {
        return this.R.f2095b;
    }

    public void d0(Bundle bundle) {
    }

    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.w));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.x));
        printWriter.print(" mTag=");
        printWriter.println(this.y);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f1751b);
        printWriter.print(" mWho=");
        printWriter.print(this.f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.r);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.m);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.n);
        printWriter.print(" mInLayout=");
        printWriter.println(this.o);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.z);
        printWriter.print(" mDetached=");
        printWriter.print(this.A);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.C);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.B);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.H);
        if (this.s != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.s);
        }
        if (this.t != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.t);
        }
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.v);
        }
        if (this.g != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.g);
        }
        if (this.f1752c != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f1752c);
        }
        if (this.f1753d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f1753d);
        }
        if (this.f1754e != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f1754e);
        }
        m mVarD = this.h;
        if (mVarD == null) {
            c0 c0Var = this.s;
            mVarD = (c0Var == null || (str2 = this.i) == null) ? null : c0Var.f1670c.d(str2);
        }
        if (mVarD != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(mVarD);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.j);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(u());
        if (l() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(l());
        }
        if (o() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(o());
        }
        if (v() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(v());
        }
        if (w() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(w());
        }
        if (this.E != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.E);
        }
        if (this.F != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.F);
        }
        if (h() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(h());
        }
        if (k() != null) {
            b.q.a.a.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.u + ":");
        this.u.y(c.a.a.a.a.d(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public void e0() {
        this.D = true;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final b f() {
        if (this.I == null) {
            this.I = new b();
        }
        return this.I;
    }

    public void f0() {
        this.D = true;
    }

    public final p g() {
        z<?> zVar = this.t;
        if (zVar == null) {
            return null;
        }
        return (p) zVar.f1856b;
    }

    public void g0() {
    }

    public View h() {
        b bVar = this.I;
        if (bVar == null) {
            return null;
        }
        return bVar.f1756a;
    }

    public void h0(Bundle bundle) {
        this.D = true;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final c0 i() {
        if (this.t != null) {
            return this.u;
        }
        throw new IllegalStateException(c.a.a.a.a.c("Fragment ", this, " has not been attached yet."));
    }

    public void i0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.u.U();
        this.q = true;
        this.P = new w0(this, j());
        View viewP = P(layoutInflater, viewGroup, bundle);
        this.F = viewP;
        if (viewP == null) {
            if (this.P.f1827c != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.P = null;
        } else {
            this.P.e();
            this.F.setTag(R.id.view_tree_lifecycle_owner, this.P);
            this.F.setTag(R.id.view_tree_view_model_store_owner, this.P);
            this.F.setTag(R.id.view_tree_saved_state_registry_owner, this.P);
            this.Q.g(this.P);
        }
    }

    @Override // b.p.w
    public b.p.v j() {
        if (this.s == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (s() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        f0 f0Var = this.s.J;
        b.p.v vVar = f0Var.f1705d.get(this.f);
        if (vVar != null) {
            return vVar;
        }
        b.p.v vVar2 = new b.p.v();
        f0Var.f1705d.put(this.f, vVar2);
        return vVar2;
    }

    public void j0() {
        this.u.w(1);
        if (this.F != null) {
            w0 w0Var = this.P;
            w0Var.e();
            if (w0Var.f1827c.f1879b.compareTo(b.p.d.b.CREATED) >= 0) {
                this.P.c(b.p.d.a.ON_DESTROY);
            }
        }
        this.f1751b = 1;
        this.D = false;
        R();
        if (!this.D) {
            throw new a1(c.a.a.a.a.c("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        b.q.a.b.C0039b c0039b = ((b.q.a.b) b.q.a.a.b(this)).f1897b;
        int iG = c0039b.f1899b.g();
        for (int i = 0; i < iG; i++) {
            Objects.requireNonNull(c0039b.f1899b.h(i));
        }
        this.q = false;
    }

    public Context k() {
        z<?> zVar = this.t;
        if (zVar == null) {
            return null;
        }
        return zVar.f1857c;
    }

    public void k0() {
        onLowMemory();
        this.u.p();
    }

    public int l() {
        b bVar = this.I;
        if (bVar == null) {
            return 0;
        }
        return bVar.f1759d;
    }

    public boolean l0(Menu menu) {
        if (this.z) {
            return false;
        }
        return false | this.u.v(menu);
    }

    public Object m() {
        b bVar = this.I;
        if (bVar == null) {
            return null;
        }
        Objects.requireNonNull(bVar);
        return null;
    }

    public final Context m0() {
        Context contextK = k();
        if (contextK != null) {
            return contextK;
        }
        throw new IllegalStateException(c.a.a.a.a.c("Fragment ", this, " not attached to a context."));
    }

    public void n() {
        b bVar = this.I;
        if (bVar == null) {
            return;
        }
        Objects.requireNonNull(bVar);
    }

    public final View n0() {
        View view = this.F;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(c.a.a.a.a.c("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public int o() {
        b bVar = this.I;
        if (bVar == null) {
            return 0;
        }
        return bVar.f1760e;
    }

    public void o0(View view) {
        f().f1756a = view;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.D = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        p pVarG = g();
        if (pVarG == null) {
            throw new IllegalStateException(c.a.a.a.a.c("Fragment ", this, " not attached to an activity."));
        }
        pVarG.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.D = true;
    }

    public Object p() {
        b bVar = this.I;
        if (bVar == null) {
            return null;
        }
        Objects.requireNonNull(bVar);
        return null;
    }

    public void p0(int i, int i2, int i3, int i4) {
        if (this.I == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        f().f1759d = i;
        f().f1760e = i2;
        f().f = i3;
        f().g = i4;
    }

    public void q() {
        b bVar = this.I;
        if (bVar == null) {
            return;
        }
        Objects.requireNonNull(bVar);
    }

    public void q0(Animator animator) {
        f().f1757b = animator;
    }

    @Deprecated
    public LayoutInflater r() {
        z<?> zVar = this.t;
        if (zVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterH = zVar.h();
        layoutInflaterH.setFactory2(this.u.f);
        return layoutInflaterH;
    }

    public void r0(Bundle bundle) {
        c0 c0Var = this.s;
        if (c0Var != null) {
            if (c0Var == null ? false : c0Var.R()) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
        }
        this.g = bundle;
    }

    public final int s() {
        b.p.d.b bVar = this.N;
        return (bVar == b.p.d.b.INITIALIZED || this.v == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.v.s());
    }

    public void s0(View view) {
        f().o = null;
    }

    public final c0 t() {
        c0 c0Var = this.s;
        if (c0Var != null) {
            return c0Var;
        }
        throw new IllegalStateException(c.a.a.a.a.c("Fragment ", this, " not associated with a fragment manager."));
    }

    public void t0(boolean z) {
        f().q = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f);
        if (this.w != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.w));
        }
        if (this.y != null) {
            sb.append(" tag=");
            sb.append(this.y);
        }
        sb.append(")");
        return sb.toString();
    }

    public boolean u() {
        b bVar = this.I;
        if (bVar == null) {
            return false;
        }
        return bVar.f1758c;
    }

    public void u0(e eVar) {
        f();
        e eVar2 = this.I.p;
        if (eVar == eVar2) {
            return;
        }
        if (eVar != null && eVar2 != null) {
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
        if (eVar != null) {
            ((c0.n) eVar).f1688c++;
        }
    }

    public int v() {
        b bVar = this.I;
        if (bVar == null) {
            return 0;
        }
        return bVar.f;
    }

    public void v0(boolean z) {
        if (this.I == null) {
            return;
        }
        f().f1758c = z;
    }

    public int w() {
        b bVar = this.I;
        if (bVar == null) {
            return 0;
        }
        return bVar.g;
    }

    public void w0(@SuppressLint({"UnknownNullness"}) Intent intent) {
        z<?> zVar = this.t;
        if (zVar == null) {
            throw new IllegalStateException(c.a.a.a.a.c("Fragment ", this, " not attached to Activity"));
        }
        Context context = zVar.f1857c;
        Object obj = b.i.c.a.f1379a;
        b.i.c.a.C0024a.b(context, intent, null);
    }

    public Object x() {
        b bVar = this.I;
        if (bVar == null) {
            return null;
        }
        Object obj = bVar.l;
        if (obj != T) {
            return obj;
        }
        p();
        return null;
    }

    public void x0() {
        if (this.I != null) {
            Objects.requireNonNull(f());
        }
    }

    public final Resources y() {
        return m0().getResources();
    }

    public Object z() {
        b bVar = this.I;
        if (bVar == null) {
            return null;
        }
        Object obj = bVar.k;
        if (obj != T) {
            return obj;
        }
        m();
        return null;
    }
}
