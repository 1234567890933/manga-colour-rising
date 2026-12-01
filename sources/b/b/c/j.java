package b.b.c;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import b.b.c.t.d;
import b.b.h.i.e.a;
import b.b.i.a1;
import b.b.i.d0;
import b.b.i.e0;
import b.b.i.f0;
import b.b.i.f1;
import b.b.i.g1;
import b.b.i.p0;
import b.b.i.u;
import b.b.i.x;
import b.i.j.a0;
import b.i.j.w;
import b.i.j.y;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class j extends b.b.c.i implements b.b.h.i.g.a, LayoutInflater.Factory2 {
    public static final b.f.h<String, Integer> a0 = new b.f.h<>();
    public static final int[] b0 = {R.attr.windowBackground};
    public static final boolean c0 = !"robolectric".equals(Build.FINGERPRINT);
    public static final boolean d0 = true;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public i[] G;
    public i H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public int N;
    public int O;
    public boolean P;
    public boolean Q;
    public f R;
    public f S;
    public boolean T;
    public int U;
    public boolean W;
    public Rect X;
    public Rect Y;
    public q Z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f719e;
    public final Context f;
    public Window g;
    public d h;
    public final b.b.c.h i;
    public b.b.c.a j;
    public MenuInflater k;
    public CharSequence l;
    public e0 m;
    public b n;
    public C0010j o;
    public b.b.h.a p;
    public ActionBarContextView q;
    public PopupWindow r;
    public Runnable s;
    public boolean u;
    public ViewGroup v;
    public TextView w;
    public View x;
    public boolean y;
    public boolean z;
    public w t = null;
    public final Runnable V = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j jVar = j.this;
            if ((jVar.U & 1) != 0) {
                jVar.I(0);
            }
            j jVar2 = j.this;
            if ((jVar2.U & 4096) != 0) {
                jVar2.I(108);
            }
            j jVar3 = j.this;
            jVar3.T = false;
            jVar3.U = 0;
        }
    }

    public final class b implements b.b.h.i.m.a {
        public b() {
        }

        @Override // b.b.h.i.m.a
        public void b(b.b.h.i.g gVar, boolean z) {
            j.this.E(gVar);
        }

        @Override // b.b.h.i.m.a
        public boolean c(b.b.h.i.g gVar) {
            Window.Callback callbackP = j.this.P();
            if (callbackP == null) {
                return true;
            }
            callbackP.onMenuOpened(108, gVar);
            return true;
        }
    }

    public class c implements b.b.h.a.InterfaceC0013a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b.b.h.a.InterfaceC0013a f722a;

        public class a extends y {
            public a() {
            }

            @Override // b.i.j.x
            public void b(View view) {
                j.this.q.setVisibility(8);
                j jVar = j.this;
                PopupWindow popupWindow = jVar.r;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (jVar.q.getParent() instanceof View) {
                    View view2 = (View) j.this.q.getParent();
                    AtomicInteger atomicInteger = b.i.j.p.f1567a;
                    view2.requestApplyInsets();
                }
                j.this.q.h();
                j.this.t.d(null);
                j jVar2 = j.this;
                jVar2.t = null;
                ViewGroup viewGroup = jVar2.v;
                AtomicInteger atomicInteger2 = b.i.j.p.f1567a;
                viewGroup.requestApplyInsets();
            }
        }

        public c(b.b.h.a.InterfaceC0013a interfaceC0013a) {
            this.f722a = interfaceC0013a;
        }

        @Override // b.b.h.a.InterfaceC0013a
        public boolean a(b.b.h.a aVar, Menu menu) {
            ViewGroup viewGroup = j.this.v;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            viewGroup.requestApplyInsets();
            return this.f722a.a(aVar, menu);
        }

        @Override // b.b.h.a.InterfaceC0013a
        public void b(b.b.h.a aVar) {
            this.f722a.b(aVar);
            j jVar = j.this;
            if (jVar.r != null) {
                jVar.g.getDecorView().removeCallbacks(j.this.s);
            }
            j jVar2 = j.this;
            if (jVar2.q != null) {
                jVar2.J();
                j jVar3 = j.this;
                w wVarB = b.i.j.p.b(jVar3.q);
                wVarB.a(0.0f);
                jVar3.t = wVarB;
                w wVar = j.this.t;
                a aVar2 = new a();
                View view = wVar.f1584a.get();
                if (view != null) {
                    wVar.e(view, aVar2);
                }
            }
            j jVar4 = j.this;
            b.b.c.h hVar = jVar4.i;
            if (hVar != null) {
                hVar.h(jVar4.p);
            }
            j jVar5 = j.this;
            jVar5.p = null;
            ViewGroup viewGroup = jVar5.v;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            viewGroup.requestApplyInsets();
        }

        @Override // b.b.h.a.InterfaceC0013a
        public boolean c(b.b.h.a aVar, MenuItem menuItem) {
            return this.f722a.c(aVar, menuItem);
        }

        @Override // b.b.h.a.InterfaceC0013a
        public boolean d(b.b.h.a aVar, Menu menu) {
            return this.f722a.d(aVar, menu);
        }
    }

    public class d extends b.b.h.h {
        public d(Window.Callback callback) {
            super(callback);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final ActionMode a(ActionMode.Callback callback) {
            b.b.h.a aVarK;
            Context cVar;
            b.b.c.h hVar;
            b.b.c.h hVar2;
            b.b.h.e.a aVar = new b.b.h.e.a(j.this.f, callback);
            j jVar = j.this;
            Objects.requireNonNull(jVar);
            b.b.h.a aVar2 = jVar.p;
            if (aVar2 != null) {
                aVar2.c();
            }
            c cVar2 = jVar.new c(aVar);
            jVar.Q();
            b.b.c.a aVar3 = jVar.j;
            if (aVar3 != null) {
                t tVar = (t) aVar3;
                t.d dVar = tVar.i;
                if (dVar != null) {
                    dVar.c();
                }
                tVar.f768c.setHideOnContentScrollEnabled(false);
                tVar.f.h();
                t.d dVar2 = tVar.new d(tVar.f.getContext(), cVar2);
                dVar2.f775e.A();
                try {
                    boolean zD = dVar2.f.d(dVar2, dVar2.f775e);
                    dVar2.f775e.z();
                    if (zD) {
                        tVar.i = dVar2;
                        dVar2.i();
                        tVar.f.f(dVar2);
                        tVar.d(true);
                        tVar.f.sendAccessibilityEvent(32);
                    } else {
                        dVar2 = null;
                    }
                    jVar.p = dVar2;
                    if (dVar2 != null && (hVar2 = jVar.i) != null) {
                        hVar2.f(dVar2);
                    }
                } catch (Throwable th) {
                    dVar2.f775e.z();
                    throw th;
                }
            }
            if (jVar.p == null) {
                jVar.J();
                b.b.h.a aVar4 = jVar.p;
                if (aVar4 != null) {
                    aVar4.c();
                }
                b.b.c.h hVar3 = jVar.i;
                if (hVar3 == null || jVar.M) {
                    aVarK = null;
                } else {
                    try {
                        aVarK = hVar3.k(cVar2);
                    } catch (AbstractMethodError unused) {
                        aVarK = null;
                    }
                }
                if (aVarK != null) {
                    jVar.p = aVarK;
                } else {
                    if (jVar.q == null) {
                        if (jVar.D) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = jVar.f.getTheme();
                            theme.resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                Resources.Theme themeNewTheme = jVar.f.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                cVar = new b.b.h.c(jVar.f, 0);
                                cVar.getTheme().setTo(themeNewTheme);
                            } else {
                                cVar = jVar.f;
                            }
                            jVar.q = new ActionBarContextView(cVar, null);
                            PopupWindow popupWindow = new PopupWindow(cVar, (AttributeSet) null, tech.maryandrew.mangacolorizer.R.attr.actionModePopupWindowStyle);
                            jVar.r = popupWindow;
                            popupWindow.setWindowLayoutType(2);
                            jVar.r.setContentView(jVar.q);
                            jVar.r.setWidth(-1);
                            cVar.getTheme().resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.actionBarSize, typedValue, true);
                            jVar.q.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, cVar.getResources().getDisplayMetrics()));
                            jVar.r.setHeight(-2);
                            jVar.s = new m(jVar);
                        } else {
                            ViewStubCompat viewStubCompat = (ViewStubCompat) jVar.v.findViewById(tech.maryandrew.mangacolorizer.R.id.action_mode_bar_stub);
                            if (viewStubCompat != null) {
                                jVar.Q();
                                b.b.c.a aVar5 = jVar.j;
                                Context contextB = aVar5 != null ? aVar5.b() : null;
                                if (contextB == null) {
                                    contextB = jVar.f;
                                }
                                viewStubCompat.setLayoutInflater(LayoutInflater.from(contextB));
                                jVar.q = (ActionBarContextView) viewStubCompat.a();
                            }
                        }
                    }
                    if (jVar.q != null) {
                        jVar.J();
                        jVar.q.h();
                        b.b.h.d dVar3 = new b.b.h.d(jVar.q.getContext(), jVar.q, cVar2, jVar.r == null);
                        if (cVar2.d(dVar3, dVar3.i)) {
                            dVar3.i();
                            jVar.q.f(dVar3);
                            jVar.p = dVar3;
                            if (jVar.W()) {
                                jVar.q.setAlpha(0.0f);
                                w wVarB = b.i.j.p.b(jVar.q);
                                wVarB.a(1.0f);
                                jVar.t = wVarB;
                                n nVar = new n(jVar);
                                View view = wVarB.f1584a.get();
                                if (view != null) {
                                    wVarB.e(view, nVar);
                                }
                            } else {
                                jVar.q.setAlpha(1.0f);
                                jVar.q.setVisibility(0);
                                jVar.q.sendAccessibilityEvent(32);
                                if (jVar.q.getParent() instanceof View) {
                                    View view2 = (View) jVar.q.getParent();
                                    AtomicInteger atomicInteger = b.i.j.p.f1567a;
                                    view2.requestApplyInsets();
                                }
                            }
                            if (jVar.r != null) {
                                jVar.g.getDecorView().post(jVar.s);
                            }
                        } else {
                            jVar.p = null;
                        }
                    }
                }
                b.b.h.a aVar6 = jVar.p;
                if (aVar6 != null && (hVar = jVar.i) != null) {
                    hVar.f(aVar6);
                }
                jVar.p = jVar.p;
            }
            b.b.h.a aVar7 = jVar.p;
            if (aVar7 != null) {
                return aVar.e(aVar7);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return j.this.H(keyEvent) || this.f838b.dispatchKeyEvent(keyEvent);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003f  */
        /* JADX WARN: Code duplicated, block: B:26:0x0054  */
        /* JADX WARN: Code duplicated, block: B:28:0x0058  */
        /* JADX WARN: Code duplicated, block: B:30:0x006b  */
        @Override // android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            i iVar;
            boolean z;
            boolean zU;
            boolean zPerformShortcut;
            b.b.h.i.g gVar;
            if (!this.f838b.dispatchKeyShortcutEvent(keyEvent)) {
                j jVar = j.this;
                int keyCode = keyEvent.getKeyCode();
                jVar.Q();
                b.b.c.a aVar = jVar.j;
                if (aVar == null) {
                    iVar = jVar.H;
                    if (iVar == null && jVar.U(iVar, keyEvent.getKeyCode(), keyEvent, 1)) {
                        i iVar2 = jVar.H;
                        if (iVar2 != null) {
                            iVar2.l = true;
                        }
                    } else {
                        if (jVar.H == null) {
                            i iVarO = jVar.O(0);
                            jVar.V(iVarO, keyEvent);
                            zU = jVar.U(iVarO, keyEvent.getKeyCode(), keyEvent, 1);
                            iVarO.k = false;
                            if (zU) {
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    t.d dVar = ((t) aVar).i;
                    if (dVar == null || (gVar = dVar.f775e) == null) {
                        zPerformShortcut = false;
                    } else {
                        gVar.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                        zPerformShortcut = gVar.performShortcut(keyCode, keyEvent, 0);
                    }
                    if (zPerformShortcut) {
                        z = true;
                    } else {
                        iVar = jVar.H;
                        if (iVar == null) {
                            if (jVar.H == null) {
                                i iVarO2 = jVar.O(0);
                                jVar.V(iVarO2, keyEvent);
                                zU = jVar.U(iVarO2, keyEvent.getKeyCode(), keyEvent, 1);
                                iVarO2.k = false;
                                if (zU) {
                                    z = true;
                                }
                            }
                            z = false;
                        } else {
                            if (jVar.H == null) {
                                i iVarO3 = jVar.O(0);
                                jVar.V(iVarO3, keyEvent);
                                zU = jVar.U(iVarO3, keyEvent.getKeyCode(), keyEvent, 1);
                                iVarO3.k = false;
                                if (zU) {
                                    z = true;
                                }
                            }
                            z = false;
                        }
                    }
                }
                if (!z) {
                    return false;
                }
            }
            return true;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof b.b.h.i.g)) {
                return this.f838b.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            this.f838b.onMenuOpened(i, menu);
            j jVar = j.this;
            Objects.requireNonNull(jVar);
            if (i == 108) {
                jVar.Q();
                b.b.c.a aVar = jVar.j;
                if (aVar != null) {
                    aVar.a(true);
                }
            }
            return true;
        }

        @Override // android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            this.f838b.onPanelClosed(i, menu);
            j jVar = j.this;
            Objects.requireNonNull(jVar);
            if (i == 108) {
                jVar.Q();
                b.b.c.a aVar = jVar.j;
                if (aVar != null) {
                    aVar.a(false);
                    return;
                }
                return;
            }
            if (i == 0) {
                i iVarO = jVar.O(i);
                if (iVarO.m) {
                    jVar.F(iVarO, false);
                }
            }
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            b.b.h.i.g gVar = menu instanceof b.b.h.i.g ? (b.b.h.i.g) menu : null;
            if (i == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.x = true;
            }
            boolean zOnPreparePanel = this.f838b.onPreparePanel(i, view, menu);
            if (gVar != null) {
                gVar.x = false;
            }
            return zOnPreparePanel;
        }

        @Override // android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            b.b.h.i.g gVar = j.this.O(0).h;
            if (gVar != null) {
                this.f838b.onProvideKeyboardShortcuts(list, gVar, i);
            } else {
                this.f838b.onProvideKeyboardShortcuts(list, menu, i);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            Objects.requireNonNull(j.this);
            return i != 0 ? this.f838b.onWindowStartingActionMode(callback, i) : a(callback);
        }
    }

    public class e extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PowerManager f726c;

        public e(Context context) {
            super();
            this.f726c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // b.b.c.j.f
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // b.b.c.j.f
        public int c() {
            return this.f726c.isPowerSaveMode() ? 2 : 1;
        }

        @Override // b.b.c.j.f
        public void d() {
            j.this.d();
        }
    }

    public abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BroadcastReceiver f728a;

        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                f.this.d();
            }
        }

        public f() {
        }

        public void a() {
            BroadcastReceiver broadcastReceiver = this.f728a;
            if (broadcastReceiver != null) {
                try {
                    j.this.f.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f728a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f728a == null) {
                this.f728a = new a();
            }
            j.this.f.registerReceiver(this.f728a, intentFilterB);
        }
    }

    public class g extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s f731c;

        public g(s sVar) {
            super();
            this.f731c = sVar;
        }

        @Override // b.b.c.j.f
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // b.b.c.j.f
        public int c() {
            boolean z;
            long j;
            long j2;
            s sVar = this.f731c;
            s.a aVar = sVar.f763c;
            if (aVar.f765b > System.currentTimeMillis()) {
                z = aVar.f764a;
            } else {
                Location locationA = b.i.b.e.g(sVar.f761a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? sVar.a("network") : null;
                Location locationA2 = b.i.b.e.g(sVar.f761a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? sVar.a("gps") : null;
                if (locationA2 == null || locationA == null ? locationA2 != null : locationA2.getTime() > locationA.getTime()) {
                    locationA = locationA2;
                }
                if (locationA != null) {
                    s.a aVar2 = sVar.f763c;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (r.f756d == null) {
                        r.f756d = new r();
                    }
                    r rVar = r.f756d;
                    rVar.a(jCurrentTimeMillis - 86400000, locationA.getLatitude(), locationA.getLongitude());
                    rVar.a(jCurrentTimeMillis, locationA.getLatitude(), locationA.getLongitude());
                    boolean z2 = rVar.f759c == 1;
                    long j3 = rVar.f758b;
                    long j4 = rVar.f757a;
                    rVar.a(jCurrentTimeMillis + 86400000, locationA.getLatitude(), locationA.getLongitude());
                    long j5 = rVar.f758b;
                    if (j3 == -1 || j4 == -1) {
                        j = jCurrentTimeMillis + 43200000;
                    } else {
                        if (jCurrentTimeMillis > j4) {
                            j2 = j5 + 0;
                        } else {
                            j2 = jCurrentTimeMillis > j3 ? j4 + 0 : j3 + 0;
                        }
                        j = j2 + 60000;
                    }
                    aVar2.f764a = z2;
                    aVar2.f765b = j;
                    z = aVar.f764a;
                } else {
                    Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                    int i = Calendar.getInstance().get(11);
                    z = i < 6 || i >= 22;
                }
            }
            return z ? 2 : 1;
        }

        @Override // b.b.c.j.f
        public void d() {
            j.this.d();
        }
    }

    public class h extends ContentFrameLayout {
        public h(Context context) {
            super(context, null);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return j.this.H(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                    j jVar = j.this;
                    jVar.F(jVar.O(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(b.b.d.a.a.a(getContext(), i));
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f734b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f736d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f737e;
        public View f;
        public View g;
        public b.b.h.i.g h;
        public b.b.h.i.e i;
        public Context j;
        public boolean k;
        public boolean l;
        public boolean m;
        public boolean n;
        public boolean o = false;
        public boolean p;
        public Bundle q;

        public i(int i) {
            this.f733a = i;
        }

        public void a(b.b.h.i.g gVar) {
            b.b.h.i.e eVar;
            b.b.h.i.g gVar2 = this.h;
            if (gVar == gVar2) {
                return;
            }
            if (gVar2 != null) {
                gVar2.u(this.i);
            }
            this.h = gVar;
            if (gVar == null || (eVar = this.i) == null) {
                return;
            }
            gVar.b(eVar, gVar.f874a);
        }
    }

    /* JADX INFO: renamed from: b.b.c.j$j, reason: collision with other inner class name */
    public final class C0010j implements b.b.h.i.m.a {
        public C0010j() {
        }

        @Override // b.b.h.i.m.a
        public void b(b.b.h.i.g gVar, boolean z) {
            b.b.h.i.g gVarK = gVar.k();
            boolean z2 = gVarK != gVar;
            j jVar = j.this;
            if (z2) {
                gVar = gVarK;
            }
            i iVarM = jVar.M(gVar);
            if (iVarM != null) {
                if (!z2) {
                    j.this.F(iVarM, z);
                } else {
                    j.this.D(iVarM.f733a, iVarM, gVarK);
                    j.this.F(iVarM, true);
                }
            }
        }

        @Override // b.b.h.i.m.a
        public boolean c(b.b.h.i.g gVar) {
            Window.Callback callbackP;
            if (gVar != gVar.k()) {
                return true;
            }
            j jVar = j.this;
            if (!jVar.A || (callbackP = jVar.P()) == null || j.this.M) {
                return true;
            }
            callbackP.onMenuOpened(108, gVar);
            return true;
        }
    }

    public j(Context context, Window window, b.b.c.h hVar, Object obj) {
        b.f.h<String, Integer> hVar2;
        Integer orDefault;
        b.b.c.g gVar;
        this.N = -100;
        this.f = context;
        this.i = hVar;
        this.f719e = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof b.b.c.g) {
                        gVar = (b.b.c.g) context;
                        break;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                gVar = null;
                break;
            }
            if (gVar != null) {
                this.N = gVar.t().g();
            }
        }
        if (this.N == -100 && (orDefault = (hVar2 = a0).getOrDefault(this.f719e.getClass().getName(), null)) != null) {
            this.N = orDefault.intValue();
            hVar2.remove(this.f719e.getClass().getName());
        }
        if (window != null) {
            C(window);
        }
        b.b.i.j.e();
    }

    @Override // b.b.c.i
    public final void A(CharSequence charSequence) {
        this.l = charSequence;
        e0 e0Var = this.m;
        if (e0Var != null) {
            e0Var.setWindowTitle(charSequence);
            return;
        }
        b.b.c.a aVar = this.j;
        if (aVar != null) {
            ((t) aVar).f770e.setWindowTitle(charSequence);
            return;
        }
        TextView textView = this.w;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean B(boolean z) {
        boolean z2;
        boolean z3;
        Object obj;
        int i2;
        if (this.M) {
            return false;
        }
        int i3 = this.N;
        if (i3 == -100) {
            i3 = b.b.c.i.f716b;
        }
        int iS = S(this.f, i3);
        int i4 = Build.VERSION.SDK_INT;
        Object obj2 = null;
        Configuration configurationG = G(this.f, iS, null);
        boolean z4 = true;
        if (this.Q || !(this.f719e instanceof Activity)) {
            this.Q = true;
            z2 = this.P;
        } else {
            PackageManager packageManager = this.f.getPackageManager();
            if (packageManager == null) {
                z2 = false;
            } else {
                if (i4 >= 29) {
                    i2 = 269221888;
                } else {
                    i2 = i4 >= 24 ? 786432 : 0;
                }
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f, this.f719e.getClass()), i2);
                    this.P = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                    this.P = false;
                }
                this.Q = true;
                z2 = this.P;
            }
        }
        int i5 = this.f.getResources().getConfiguration().uiMode & 48;
        int i6 = configurationG.uiMode & 48;
        if (i5 != i6 && z && !z2 && this.J && (c0 || this.K)) {
            Object obj3 = this.f719e;
            if (!(obj3 instanceof Activity) || ((Activity) obj3).isChild()) {
                z3 = false;
            } else {
                Activity activity = (Activity) this.f719e;
                int i7 = b.i.b.b.f1359b;
                if (i4 >= 28) {
                    activity.recreate();
                } else if (i4 <= 23) {
                    new Handler(activity.getMainLooper()).post(new b.i.b.a(activity));
                } else if (!b.i.b.c.b(activity)) {
                    activity.recreate();
                }
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i5 == i6) {
            z4 = z3;
        } else {
            Resources resources = this.f.getResources();
            Configuration configuration = new Configuration(resources.getConfiguration());
            configuration.uiMode = i6 | (resources.getConfiguration().uiMode & (-49));
            resources.updateConfiguration(configuration, null);
            if (i4 < 26 && i4 < 28) {
                if (i4 >= 24) {
                    if (!b.b.a.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            b.b.a.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e3) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e3);
                        }
                        b.b.a.h = true;
                    }
                    Field field = b.b.a.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e4) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e4);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!b.b.a.f697b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    b.b.a.f696a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e5) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e5);
                                }
                                b.b.a.f697b = true;
                            }
                            Field field2 = b.b.a.f696a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e6) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e6);
                                }
                            }
                            if (obj2 != null) {
                                b.b.a.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!b.b.a.f697b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            b.b.a.f696a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e7) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e7);
                        }
                        b.b.a.f697b = true;
                    }
                    Field field3 = b.b.a.f696a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e8) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e8);
                        }
                    }
                    if (obj2 != null) {
                        b.b.a.a(obj2);
                    }
                }
            }
            int i8 = this.O;
            if (i8 != 0) {
                this.f.setTheme(i8);
                this.f.getTheme().applyStyle(this.O, true);
            }
            if (z2) {
                Object obj4 = this.f719e;
                if (obj4 instanceof Activity) {
                    Activity activity2 = (Activity) obj4;
                    if (activity2 instanceof b.p.g) {
                        if (((b.p.h) ((b.p.g) activity2).a()).f1879b.compareTo(b.p.d.b.STARTED) >= 0) {
                            activity2.onConfigurationChanged(configuration);
                        }
                    } else if (this.L) {
                        activity2.onConfigurationChanged(configuration);
                    }
                }
            }
        }
        if (z4) {
            Object obj5 = this.f719e;
            if (obj5 instanceof b.b.c.g) {
                ((b.b.c.g) obj5).w();
            }
        }
        if (i3 == 0) {
            N(this.f).e();
        } else {
            f fVar = this.R;
            if (fVar != null) {
                fVar.a();
            }
        }
        if (i3 == 3) {
            Context context = this.f;
            if (this.S == null) {
                this.S = new e(context);
            }
            this.S.e();
        } else {
            f fVar2 = this.S;
            if (fVar2 != null) {
                fVar2.a();
            }
        }
        return z4;
    }

    public final void C(Window window) {
        if (this.g != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof d) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        d dVar = new d(callback);
        this.h = dVar;
        window.setCallback(dVar);
        a1 a1VarQ = a1.q(this.f, null, b0);
        Drawable drawableH = a1VarQ.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        a1VarQ.f923b.recycle();
        this.g = window;
    }

    public void D(int i2, i iVar, Menu menu) {
        if (menu == null && iVar != null) {
            menu = iVar.h;
        }
        if ((iVar == null || iVar.m) && !this.M) {
            this.h.f838b.onPanelClosed(i2, menu);
        }
    }

    public void E(b.b.h.i.g gVar) {
        if (this.F) {
            return;
        }
        this.F = true;
        this.m.l();
        Window.Callback callbackP = P();
        if (callbackP != null && !this.M) {
            callbackP.onPanelClosed(108, gVar);
        }
        this.F = false;
    }

    public void F(i iVar, boolean z) {
        ViewGroup viewGroup;
        e0 e0Var;
        if (z && iVar.f733a == 0 && (e0Var = this.m) != null && e0Var.b()) {
            E(iVar.h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f.getSystemService("window");
        if (windowManager != null && iVar.m && (viewGroup = iVar.f737e) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                D(iVar.f733a, iVar, null);
            }
        }
        iVar.k = false;
        iVar.l = false;
        iVar.m = false;
        iVar.f = null;
        iVar.o = true;
        if (this.H == iVar) {
            this.H = null;
        }
    }

    public final Configuration G(Context context, int i2, Configuration configuration) {
        int i3;
        if (i2 != 1) {
            i3 = i2 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i3 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    public boolean H(KeyEvent keyEvent) {
        View decorView;
        boolean z;
        boolean z2;
        boolean zE;
        boolean zV;
        Object obj = this.f719e;
        if (((obj instanceof b.i.j.e.a) || (obj instanceof o)) && (decorView = this.g.getDecorView()) != null && b.i.j.e.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.h.f838b.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.I = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                i iVarO = O(0);
                if (iVarO.m) {
                    return true;
                }
                V(iVarO, keyEvent);
                return true;
            }
        } else if (keyCode == 4) {
            boolean z3 = this.I;
            this.I = false;
            i iVarO2 = O(0);
            if (iVarO2.m) {
                if (z3) {
                    return true;
                }
                F(iVarO2, true);
                return true;
            }
            b.b.h.a aVar = this.p;
            if (aVar != null) {
                aVar.c();
            } else {
                Q();
                b.b.c.a aVar2 = this.j;
                if (aVar2 != null) {
                    t tVar = (t) aVar2;
                    f0 f0Var = tVar.f770e;
                    if (f0Var == null || !f0Var.m()) {
                        z2 = false;
                    } else {
                        tVar.f770e.collapseActionView();
                        z2 = true;
                    }
                    if (z2) {
                    }
                    if (z) {
                        return true;
                    }
                }
                z = false;
                if (z) {
                    return true;
                }
            }
            z = true;
            if (z) {
                return true;
            }
        } else if (keyCode == 82) {
            if (this.p != null) {
                return true;
            }
            i iVarO3 = O(0);
            e0 e0Var = this.m;
            if (e0Var == null || !e0Var.g() || ViewConfiguration.get(this.f).hasPermanentMenuKey()) {
                boolean z4 = iVarO3.m;
                if (z4 || iVarO3.l) {
                    F(iVarO3, true);
                    zE = z4;
                } else if (iVarO3.k) {
                    if (iVarO3.p) {
                        iVarO3.k = false;
                        zV = V(iVarO3, keyEvent);
                    } else {
                        zV = true;
                    }
                    if (zV) {
                        T(iVarO3, keyEvent);
                        zE = true;
                    } else {
                        zE = false;
                    }
                } else {
                    zE = false;
                }
            } else if (this.m.b()) {
                zE = this.m.e();
            } else if (this.M || !V(iVarO3, keyEvent)) {
                zE = false;
            } else {
                zE = this.m.f();
            }
            if (!zE) {
                return true;
            }
            AudioManager audioManager = (AudioManager) this.f.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return true;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
            return true;
        }
        return false;
    }

    public void I(int i2) {
        i iVarO = O(i2);
        if (iVarO.h != null) {
            Bundle bundle = new Bundle();
            iVarO.h.w(bundle);
            if (bundle.size() > 0) {
                iVarO.q = bundle;
            }
            iVarO.h.A();
            iVarO.h.clear();
        }
        iVarO.p = true;
        iVarO.o = true;
        if ((i2 == 108 || i2 == 0) && this.m != null) {
            i iVarO2 = O(0);
            iVarO2.k = false;
            V(iVarO2, null);
        }
    }

    public void J() {
        w wVar = this.t;
        if (wVar != null) {
            wVar.b();
        }
    }

    public final void K() {
        ViewGroup viewGroup;
        int[] iArr = b.b.b.j;
        if (this.u) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = this.f.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            u(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            u(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            u(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            u(10);
        }
        this.D = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        L();
        this.g.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f);
        if (this.E) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(this.C ? tech.maryandrew.mangacolorizer.R.layout.abc_screen_simple_overlay_action_mode : tech.maryandrew.mangacolorizer.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.D) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(tech.maryandrew.mangacolorizer.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.B = false;
            this.A = false;
        } else if (this.A) {
            TypedValue typedValue = new TypedValue();
            this.f.getTheme().resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new b.b.h.c(this.f, typedValue.resourceId) : this.f).inflate(tech.maryandrew.mangacolorizer.R.layout.abc_screen_toolbar, (ViewGroup) null);
            e0 e0Var = (e0) viewGroup.findViewById(tech.maryandrew.mangacolorizer.R.id.decor_content_parent);
            this.m = e0Var;
            e0Var.setWindowCallback(P());
            if (this.B) {
                this.m.k(109);
            }
            if (this.y) {
                this.m.k(2);
            }
            if (this.z) {
                this.m.k(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sbJ = c.a.a.a.a.j("AppCompat does not support the current theme features: { windowActionBar: ");
            sbJ.append(this.A);
            sbJ.append(", windowActionBarOverlay: ");
            sbJ.append(this.B);
            sbJ.append(", android:windowIsFloating: ");
            sbJ.append(this.D);
            sbJ.append(", windowActionModeOverlay: ");
            sbJ.append(this.C);
            sbJ.append(", windowNoTitle: ");
            sbJ.append(this.E);
            sbJ.append(" }");
            throw new IllegalArgumentException(sbJ.toString());
        }
        b.i.j.p.q(viewGroup, new k(this));
        if (this.m == null) {
            this.w = (TextView) viewGroup.findViewById(tech.maryandrew.mangacolorizer.R.id.title);
        }
        Method method = g1.f982a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException e2) {
            e = e2;
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e3) {
            e = e3;
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(tech.maryandrew.mangacolorizer.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.g.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.g.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new l(this));
        this.v = viewGroup;
        Object obj = this.f719e;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.l;
        if (!TextUtils.isEmpty(title)) {
            e0 e0Var2 = this.m;
            if (e0Var2 != null) {
                e0Var2.setWindowTitle(title);
            } else {
                b.b.c.a aVar = this.j;
                if (aVar != null) {
                    ((t) aVar).f770e.setWindowTitle(title);
                } else {
                    TextView textView = this.w;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.v.findViewById(R.id.content);
        View decorView = this.g.getDecorView();
        contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = this.f.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.u = true;
        i iVarO = O(0);
        if (this.M || iVarO.h != null) {
            return;
        }
        R(108);
    }

    public final void L() {
        if (this.g == null) {
            Object obj = this.f719e;
            if (obj instanceof Activity) {
                C(((Activity) obj).getWindow());
            }
        }
        if (this.g == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public i M(Menu menu) {
        i[] iVarArr = this.G;
        int length = iVarArr != null ? iVarArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            i iVar = iVarArr[i2];
            if (iVar != null && iVar.h == menu) {
                return iVar;
            }
        }
        return null;
    }

    public final f N(Context context) {
        if (this.R == null) {
            if (s.f760d == null) {
                Context applicationContext = context.getApplicationContext();
                s.f760d = new s(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.R = new g(s.f760d);
        }
        return this.R;
    }

    public i O(int i2) {
        i[] iVarArr = this.G;
        if (iVarArr == null || iVarArr.length <= i2) {
            i[] iVarArr2 = new i[i2 + 1];
            if (iVarArr != null) {
                System.arraycopy(iVarArr, 0, iVarArr2, 0, iVarArr.length);
            }
            this.G = iVarArr2;
            iVarArr = iVarArr2;
        }
        i iVar = iVarArr[i2];
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(i2);
        iVarArr[i2] = iVar2;
        return iVar2;
    }

    public final Window.Callback P() {
        return this.g.getCallback();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final void Q() {
        t tVar;
        b.b.c.a aVar;
        K();
        if (this.A && this.j == null) {
            Object obj = this.f719e;
            if (!(obj instanceof Activity)) {
                if (obj instanceof Dialog) {
                    tVar = new t((Dialog) this.f719e);
                }
                aVar = this.j;
                if (aVar != null) {
                    aVar.c(this.W);
                }
            }
            tVar = new t((Activity) this.f719e, this.B);
            this.j = tVar;
            aVar = this.j;
            if (aVar != null) {
                aVar.c(this.W);
            }
        }
    }

    public final void R(int i2) {
        this.U = (1 << i2) | this.U;
        if (this.T) {
            return;
        }
        View decorView = this.g.getDecorView();
        Runnable runnable = this.V;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        decorView.postOnAnimation(runnable);
        this.T = true;
    }

    public int S(Context context, int i2) {
        f fVarN;
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 1 && i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    if (this.S == null) {
                        this.S = new e(context);
                    }
                    fVarN = this.S;
                }
            } else {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                fVarN = N(context);
            }
            return fVarN.c();
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:82:0x015b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0160  */
    /* JADX WARN: Code duplicated, block: B:91:0x0175  */
    /* JADX WARN: Code duplicated, block: B:94:0x0179  */
    /* JADX WARN: Code duplicated, block: B:96:0x0181  */
    /* JADX WARN: Code duplicated, block: B:99:0x0197  */
    public final void T(i iVar, KeyEvent keyEvent) {
        boolean z;
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        ViewParent parent;
        int i2;
        ViewGroup.LayoutParams layoutParams2;
        if (iVar.m || this.M) {
            return;
        }
        if (iVar.f733a == 0) {
            if ((this.f.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackP = P();
        if (callbackP != null && !callbackP.onMenuOpened(iVar.f733a, iVar.h)) {
            F(iVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f.getSystemService("window");
        if (windowManager != null && V(iVar, keyEvent)) {
            ViewGroup viewGroup = iVar.f737e;
            if (viewGroup != null && !iVar.o) {
                View view = iVar.g;
                if (view != null && (layoutParams2 = view.getLayoutParams()) != null && layoutParams2.width == -1) {
                    i2 = -1;
                }
                iVar.l = false;
                WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
                layoutParams3.gravity = iVar.f735c;
                layoutParams3.windowAnimations = iVar.f736d;
                windowManager.addView(iVar.f737e, layoutParams3);
                iVar.m = true;
            }
            if (viewGroup == null) {
                Q();
                b.b.c.a aVar = this.j;
                Context contextB = aVar != null ? aVar.b() : null;
                if (contextB == null) {
                    contextB = this.f;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = contextB.getResources().newTheme();
                themeNewTheme.setTo(contextB.getTheme());
                themeNewTheme.resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.actionBarPopupTheme, typedValue, true);
                int i3 = typedValue.resourceId;
                if (i3 != 0) {
                    themeNewTheme.applyStyle(i3, true);
                }
                themeNewTheme.resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.panelMenuListTheme, typedValue, true);
                int i4 = typedValue.resourceId;
                if (i4 == 0) {
                    i4 = tech.maryandrew.mangacolorizer.R.style.Theme_AppCompat_CompactMenu;
                }
                themeNewTheme.applyStyle(i4, true);
                b.b.h.c cVar = new b.b.h.c(contextB, 0);
                cVar.getTheme().setTo(themeNewTheme);
                iVar.j = cVar;
                TypedArray typedArrayObtainStyledAttributes = cVar.obtainStyledAttributes(b.b.b.j);
                iVar.f734b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
                iVar.f736d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                typedArrayObtainStyledAttributes.recycle();
                iVar.f737e = new h(iVar.j);
                iVar.f735c = 81;
            } else if (iVar.o && viewGroup.getChildCount() > 0) {
                iVar.f737e.removeAllViews();
            }
            View view2 = iVar.g;
            if (view2 == null) {
                if (iVar.h != null) {
                    if (this.o == null) {
                        this.o = new C0010j();
                    }
                    C0010j c0010j = this.o;
                    if (iVar.i == null) {
                        b.b.h.i.e eVar = new b.b.h.i.e(iVar.j, tech.maryandrew.mangacolorizer.R.layout.abc_list_menu_item_layout);
                        iVar.i = eVar;
                        eVar.f = c0010j;
                        b.b.h.i.g gVar = iVar.h;
                        gVar.b(eVar, gVar.f874a);
                    }
                    b.b.h.i.e eVar2 = iVar.i;
                    ViewGroup viewGroup2 = iVar.f737e;
                    if (eVar2.f867e == null) {
                        eVar2.f867e = (ExpandedMenuView) eVar2.f865c.inflate(tech.maryandrew.mangacolorizer.R.layout.abc_expanded_menu_layout, viewGroup2, false);
                        if (eVar2.g == null) {
                            eVar2.g = eVar2.new a();
                        }
                        eVar2.f867e.setAdapter((ListAdapter) eVar2.g);
                        eVar2.f867e.setOnItemClickListener(eVar2);
                    }
                    ExpandedMenuView expandedMenuView = eVar2.f867e;
                    iVar.f = expandedMenuView;
                    if (expandedMenuView != null) {
                    }
                    if (z) {
                        if (iVar.f == null && (iVar.g != null || ((b.b.h.i.e.a) iVar.i.a()).getCount() > 0)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            layoutParams = iVar.f.getLayoutParams();
                            if (layoutParams == null) {
                                layoutParams = new ViewGroup.LayoutParams(-2, -2);
                            }
                            iVar.f737e.setBackgroundResource(iVar.f734b);
                            parent = iVar.f.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).removeView(iVar.f);
                            }
                            iVar.f737e.addView(iVar.f, layoutParams);
                            if (!iVar.f.hasFocus()) {
                                iVar.f.requestFocus();
                            }
                        }
                    }
                    iVar.o = true;
                    return;
                }
                z = false;
                if (z) {
                    if (iVar.f == null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        layoutParams = iVar.f.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-2, -2);
                        }
                        iVar.f737e.setBackgroundResource(iVar.f734b);
                        parent = iVar.f.getParent();
                        if (parent instanceof ViewGroup) {
                            ((ViewGroup) parent).removeView(iVar.f);
                        }
                        iVar.f737e.addView(iVar.f, layoutParams);
                        if (!iVar.f.hasFocus()) {
                            iVar.f.requestFocus();
                        }
                    }
                }
                iVar.o = true;
                return;
            }
            iVar.f = view2;
            z = true;
            if (z) {
                if (iVar.f == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    layoutParams = iVar.f.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-2, -2);
                    }
                    iVar.f737e.setBackgroundResource(iVar.f734b);
                    parent = iVar.f.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(iVar.f);
                    }
                    iVar.f737e.addView(iVar.f, layoutParams);
                    if (!iVar.f.hasFocus()) {
                        iVar.f.requestFocus();
                    }
                }
            }
            iVar.o = true;
            return;
            i2 = -2;
            iVar.l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = iVar.f735c;
            layoutParams4.windowAnimations = iVar.f736d;
            windowManager.addView(iVar.f737e, layoutParams4);
            iVar.m = true;
        }
    }

    public final boolean U(i iVar, int i2, KeyEvent keyEvent, int i3) {
        b.b.h.i.g gVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((iVar.k || V(iVar, keyEvent)) && (gVar = iVar.h) != null) {
            zPerformShortcut = gVar.performShortcut(i2, keyEvent, i3);
        }
        if (zPerformShortcut && (i3 & 1) == 0 && this.m == null) {
            F(iVar, true);
        }
        return zPerformShortcut;
    }

    public final boolean V(i iVar, KeyEvent keyEvent) {
        e0 e0Var;
        e0 e0Var2;
        Resources.Theme themeNewTheme;
        e0 e0Var3;
        e0 e0Var4;
        if (this.M) {
            return false;
        }
        if (iVar.k) {
            return true;
        }
        i iVar2 = this.H;
        if (iVar2 != null && iVar2 != iVar) {
            F(iVar2, false);
        }
        Window.Callback callbackP = P();
        if (callbackP != null) {
            iVar.g = callbackP.onCreatePanelView(iVar.f733a);
        }
        int i2 = iVar.f733a;
        boolean z = i2 == 0 || i2 == 108;
        if (z && (e0Var4 = this.m) != null) {
            e0Var4.c();
        }
        if (iVar.g == null) {
            b.b.h.i.g gVar = iVar.h;
            if (gVar == null || iVar.p) {
                if (gVar == null) {
                    Context context = this.f;
                    int i3 = iVar.f733a;
                    if ((i3 == 0 || i3 == 108) && this.m != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            b.b.h.c cVar = new b.b.h.c(context, 0);
                            cVar.getTheme().setTo(themeNewTheme);
                            context = cVar;
                        }
                    }
                    b.b.h.i.g gVar2 = new b.b.h.i.g(context);
                    gVar2.f878e = this;
                    iVar.a(gVar2);
                    if (iVar.h == null) {
                        return false;
                    }
                }
                if (z && (e0Var2 = this.m) != null) {
                    if (this.n == null) {
                        this.n = new b();
                    }
                    e0Var2.a(iVar.h, this.n);
                }
                iVar.h.A();
                if (!callbackP.onCreatePanelMenu(iVar.f733a, iVar.h)) {
                    iVar.a(null);
                    if (z && (e0Var = this.m) != null) {
                        e0Var.a(null, this.n);
                    }
                    return false;
                }
                iVar.p = false;
            }
            iVar.h.A();
            Bundle bundle = iVar.q;
            if (bundle != null) {
                iVar.h.v(bundle);
                iVar.q = null;
            }
            if (!callbackP.onPreparePanel(0, iVar.g, iVar.h)) {
                if (z && (e0Var3 = this.m) != null) {
                    e0Var3.a(null, this.n);
                }
                iVar.h.z();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            iVar.n = z2;
            iVar.h.setQwertyMode(z2);
            iVar.h.z();
        }
        iVar.k = true;
        iVar.l = false;
        this.H = iVar;
        return true;
    }

    public final boolean W() {
        ViewGroup viewGroup;
        if (this.u && (viewGroup = this.v) != null) {
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            if (viewGroup.isLaidOut()) {
                return true;
            }
        }
        return false;
    }

    public final void X() {
        if (this.u) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final int Y(a0 a0Var, Rect rect) {
        boolean z;
        boolean z2;
        Context context;
        int i2;
        int iD = a0Var.d();
        ActionBarContextView actionBarContextView = this.q;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.q.getLayoutParams();
            boolean z3 = true;
            if (this.q.isShown()) {
                if (this.X == null) {
                    this.X = new Rect();
                    this.Y = new Rect();
                }
                Rect rect2 = this.X;
                Rect rect3 = this.Y;
                rect2.set(a0Var.b(), a0Var.d(), a0Var.c(), a0Var.a());
                g1.a(this.v, rect2, rect3);
                int i3 = rect2.top;
                int i4 = rect2.left;
                int i5 = rect2.right;
                a0 a0VarI = b.i.j.p.i(this.v);
                int iB = a0VarI == null ? 0 : a0VarI.b();
                int iC = a0VarI == null ? 0 : a0VarI.c();
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i5;
                    z2 = true;
                }
                if (i3 <= 0 || this.x != null) {
                    View view = this.x;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i6 = marginLayoutParams2.height;
                        int i7 = marginLayoutParams.topMargin;
                        if (i6 != i7 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i7;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            this.x.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f);
                    this.x = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    this.v.addView(this.x, -1, layoutParams);
                }
                View view3 = this.x;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    View view4 = this.x;
                    AtomicInteger atomicInteger = b.i.j.p.f1567a;
                    if ((view4.getWindowSystemUiVisibility() & 8192) != 0) {
                        context = this.f;
                        i2 = tech.maryandrew.mangacolorizer.R.color.abc_decor_view_status_guard_light;
                    } else {
                        context = this.f;
                        i2 = tech.maryandrew.mangacolorizer.R.color.abc_decor_view_status_guard;
                    }
                    Object obj = b.i.c.a.f1379a;
                    view4.setBackgroundColor(b.i.c.a.d.a(context, i2));
                }
                if (!this.C && z) {
                    iD = 0;
                }
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z3 = false;
                z = false;
            }
            if (z3) {
                this.q.setLayoutParams(marginLayoutParams);
            }
        }
        View view5 = this.x;
        if (view5 != null) {
            view5.setVisibility(z ? 0 : 8);
        }
        return iD;
    }

    @Override // b.b.h.i.g.a
    public boolean a(b.b.h.i.g gVar, MenuItem menuItem) {
        i iVarM;
        Window.Callback callbackP = P();
        if (callbackP == null || this.M || (iVarM = M(gVar.k())) == null) {
            return false;
        }
        return callbackP.onMenuItemSelected(iVarM.f733a, menuItem);
    }

    @Override // b.b.h.i.g.a
    public void b(b.b.h.i.g gVar) {
        e0 e0Var = this.m;
        if (e0Var == null || !e0Var.g() || (ViewConfiguration.get(this.f).hasPermanentMenuKey() && !this.m.d())) {
            i iVarO = O(0);
            iVarO.o = true;
            F(iVarO, false);
            T(iVarO, null);
            return;
        }
        Window.Callback callbackP = P();
        if (this.m.b()) {
            this.m.e();
            if (this.M) {
                return;
            }
            callbackP.onPanelClosed(108, O(0).h);
            return;
        }
        if (callbackP == null || this.M) {
            return;
        }
        if (this.T && (1 & this.U) != 0) {
            this.g.getDecorView().removeCallbacks(this.V);
            this.V.run();
        }
        i iVarO2 = O(0);
        b.b.h.i.g gVar2 = iVarO2.h;
        if (gVar2 == null || iVarO2.p || !callbackP.onPreparePanel(0, iVarO2.g, gVar2)) {
            return;
        }
        callbackP.onMenuOpened(108, iVarO2.h);
        this.m.f();
    }

    @Override // b.b.c.i
    public void c(View view, ViewGroup.LayoutParams layoutParams) {
        K();
        ((ViewGroup) this.v.findViewById(R.id.content)).addView(view, layoutParams);
        this.h.f838b.onContentChanged();
    }

    @Override // b.b.c.i
    public boolean d() {
        return B(true);
    }

    @Override // b.b.c.i
    public Context e(Context context) {
        Configuration configuration;
        boolean z;
        int i2 = Build.VERSION.SDK_INT;
        this.J = true;
        int i3 = this.N;
        if (i3 == -100) {
            i3 = b.b.c.i.f716b;
        }
        int iS = S(context, i3);
        if (d0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(G(context, iS, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof b.b.h.c) {
            try {
                ((b.b.h.c) context).a(G(context, iS, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!c0) {
            return context;
        }
        Configuration configuration2 = new Configuration();
        configuration2.uiMode = -1;
        configuration2.fontScale = 0.0f;
        Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
        Configuration configuration4 = context.getResources().getConfiguration();
        configuration3.uiMode = configuration4.uiMode;
        if (configuration3.equals(configuration4)) {
            configuration = null;
        } else {
            configuration = new Configuration();
            configuration.fontScale = 0.0f;
            if (configuration3.diff(configuration4) != 0) {
                float f2 = configuration3.fontScale;
                float f3 = configuration4.fontScale;
                if (f2 != f3) {
                    configuration.fontScale = f3;
                }
                int i4 = configuration3.mcc;
                int i5 = configuration4.mcc;
                if (i4 != i5) {
                    configuration.mcc = i5;
                }
                int i6 = configuration3.mnc;
                int i7 = configuration4.mnc;
                if (i6 != i7) {
                    configuration.mnc = i7;
                }
                if (i2 >= 24) {
                    LocaleList locales = configuration3.getLocales();
                    LocaleList locales2 = configuration4.getLocales();
                    if (!locales.equals(locales2)) {
                        configuration.setLocales(locales2);
                        configuration.locale = configuration4.locale;
                    }
                } else if (!Objects.equals(configuration3.locale, configuration4.locale)) {
                    configuration.locale = configuration4.locale;
                }
                int i8 = configuration3.touchscreen;
                int i9 = configuration4.touchscreen;
                if (i8 != i9) {
                    configuration.touchscreen = i9;
                }
                int i10 = configuration3.keyboard;
                int i11 = configuration4.keyboard;
                if (i10 != i11) {
                    configuration.keyboard = i11;
                }
                int i12 = configuration3.keyboardHidden;
                int i13 = configuration4.keyboardHidden;
                if (i12 != i13) {
                    configuration.keyboardHidden = i13;
                }
                int i14 = configuration3.navigation;
                int i15 = configuration4.navigation;
                if (i14 != i15) {
                    configuration.navigation = i15;
                }
                int i16 = configuration3.navigationHidden;
                int i17 = configuration4.navigationHidden;
                if (i16 != i17) {
                    configuration.navigationHidden = i17;
                }
                int i18 = configuration3.orientation;
                int i19 = configuration4.orientation;
                if (i18 != i19) {
                    configuration.orientation = i19;
                }
                int i20 = configuration3.screenLayout & 15;
                int i21 = configuration4.screenLayout & 15;
                if (i20 != i21) {
                    configuration.screenLayout |= i21;
                }
                int i22 = configuration3.screenLayout & 192;
                int i23 = configuration4.screenLayout & 192;
                if (i22 != i23) {
                    configuration.screenLayout |= i23;
                }
                int i24 = configuration3.screenLayout & 48;
                int i25 = configuration4.screenLayout & 48;
                if (i24 != i25) {
                    configuration.screenLayout |= i25;
                }
                int i26 = configuration3.screenLayout & 768;
                int i27 = configuration4.screenLayout & 768;
                if (i26 != i27) {
                    configuration.screenLayout |= i27;
                }
                if (i2 >= 26) {
                    int i28 = configuration3.colorMode & 3;
                    int i29 = configuration4.colorMode & 3;
                    if (i28 != i29) {
                        configuration.colorMode |= i29;
                    }
                    int i30 = configuration3.colorMode & 12;
                    int i31 = configuration4.colorMode & 12;
                    if (i30 != i31) {
                        configuration.colorMode |= i31;
                    }
                }
                int i32 = configuration3.uiMode & 15;
                int i33 = configuration4.uiMode & 15;
                if (i32 != i33) {
                    configuration.uiMode |= i33;
                }
                int i34 = configuration3.uiMode & 48;
                int i35 = configuration4.uiMode & 48;
                if (i34 != i35) {
                    configuration.uiMode |= i35;
                }
                int i36 = configuration3.screenWidthDp;
                int i37 = configuration4.screenWidthDp;
                if (i36 != i37) {
                    configuration.screenWidthDp = i37;
                }
                int i38 = configuration3.screenHeightDp;
                int i39 = configuration4.screenHeightDp;
                if (i38 != i39) {
                    configuration.screenHeightDp = i39;
                }
                int i40 = configuration3.smallestScreenWidthDp;
                int i41 = configuration4.smallestScreenWidthDp;
                if (i40 != i41) {
                    configuration.smallestScreenWidthDp = i41;
                }
                int i42 = configuration3.densityDpi;
                int i43 = configuration4.densityDpi;
                if (i42 != i43) {
                    configuration.densityDpi = i43;
                }
            }
        }
        Configuration configurationG = G(context, iS, configuration);
        b.b.h.c cVar = new b.b.h.c(context, tech.maryandrew.mangacolorizer.R.style.Theme_AppCompat_Empty);
        cVar.a(configurationG);
        try {
            z = context.getTheme() != null;
        } catch (NullPointerException unused3) {
        }
        if (z) {
            Resources.Theme theme = cVar.getTheme();
            if (i2 >= 29) {
                theme.rebase();
            } else {
                synchronized (b.i.c.b.i.f1403a) {
                    if (!b.i.c.b.i.f1405c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            b.i.c.b.i.f1404b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e2) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e2);
                        }
                        b.i.c.b.i.f1405c = true;
                    }
                    Method method = b.i.c.b.i.f1404b;
                    if (method != null) {
                        try {
                            method.invoke(theme, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException e3) {
                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e3);
                            b.i.c.b.i.f1404b = null;
                        }
                    }
                }
            }
        }
        return cVar;
    }

    @Override // b.b.c.i
    public <T extends View> T f(int i2) {
        K();
        return (T) this.g.findViewById(i2);
    }

    @Override // b.b.c.i
    public int g() {
        return this.N;
    }

    @Override // b.b.c.i
    public MenuInflater h() {
        if (this.k == null) {
            Q();
            b.b.c.a aVar = this.j;
            this.k = new b.b.h.f(aVar != null ? aVar.b() : this.f);
        }
        return this.k;
    }

    @Override // b.b.c.i
    public b.b.c.a i() {
        Q();
        return this.j;
    }

    @Override // b.b.c.i
    public void j() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof j) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // b.b.c.i
    public void k() {
        Q();
        b.b.c.a aVar = this.j;
        R(0);
    }

    @Override // b.b.c.i
    public void l(Configuration configuration) {
        if (this.A && this.u) {
            Q();
            b.b.c.a aVar = this.j;
            if (aVar != null) {
                t tVar = (t) aVar;
                tVar.f(tVar.f766a.getResources().getBoolean(tech.maryandrew.mangacolorizer.R.bool.abc_action_bar_embed_tabs));
            }
        }
        b.b.i.j jVarA = b.b.i.j.a();
        Context context = this.f;
        synchronized (jVarA) {
            p0 p0Var = jVarA.f998a;
            synchronized (p0Var) {
                b.f.e<WeakReference<Drawable.ConstantState>> eVar = p0Var.f1040d.get(context);
                if (eVar != null) {
                    eVar.b();
                }
            }
        }
        B(false);
    }

    @Override // b.b.c.i
    public void m(Bundle bundle) {
        this.J = true;
        B(false);
        L();
        Object obj = this.f719e;
        if (obj instanceof Activity) {
            String strW = null;
            try {
                Activity activity = (Activity) obj;
                try {
                    strW = b.i.b.e.w(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new IllegalArgumentException(e2);
                }
            } catch (IllegalArgumentException unused) {
            }
            if (strW != null) {
                b.b.c.a aVar = this.j;
                if (aVar == null) {
                    this.W = true;
                } else {
                    aVar.c(true);
                }
            }
            synchronized (b.b.c.i.f718d) {
                b.b.c.i.t(this);
                b.b.c.i.f717c.add(new WeakReference<>(this));
            }
        }
        this.K = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    @Override // b.b.c.i
    public void n() {
        b.f.h<String, Integer> hVar = a0;
        if (this.f719e instanceof Activity) {
            synchronized (b.b.c.i.f718d) {
                b.b.c.i.t(this);
            }
        }
        if (this.T) {
            this.g.getDecorView().removeCallbacks(this.V);
        }
        this.L = false;
        this.M = true;
        if (this.N != -100) {
            Object obj = this.f719e;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                hVar.put(this.f719e.getClass().getName(), Integer.valueOf(this.N));
            } else {
                hVar.remove(this.f719e.getClass().getName());
            }
        } else {
            hVar.remove(this.f719e.getClass().getName());
        }
        b.b.c.a aVar = this.j;
        if (aVar != null) {
            Objects.requireNonNull(aVar);
        }
        f fVar = this.R;
        if (fVar != null) {
            fVar.a();
        }
        f fVar2 = this.S;
        if (fVar2 != null) {
            fVar2.a();
        }
    }

    @Override // b.b.c.i
    public void o(Bundle bundle) {
        K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View sVar;
        q qVar;
        if (this.Z == null) {
            String string = this.f.obtainStyledAttributes(b.b.b.j).getString(116);
            if (string == null) {
                qVar = new q();
            } else {
                try {
                    this.Z = (q) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    qVar = new q();
                    this.Z = qVar;
                }
            }
            this.Z = qVar;
        }
        q qVar2 = this.Z;
        int i2 = f1.f974a;
        Objects.requireNonNull(qVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.b.b.y, 0, 0);
        byte b2 = 4;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        Context cVar = (resourceId == 0 || ((context instanceof b.b.h.c) && ((b.b.h.c) context).f804a == resourceId)) ? context : new b.b.h.c(context, resourceId);
        str.hashCode();
        switch (str.hashCode()) {
            case -1946472170:
                b2 = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b2 = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b2 = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b2 = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b2 = -1;
                }
                break;
            case -658531749:
                b2 = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b2 = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b2 = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b2 = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b2 = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b2 = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b2 = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b2 = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b2 = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                sVar = new b.b.i.s(cVar, attributeSet);
                qVar2.h(sVar, str);
                break;
            case 1:
                sVar = new b.b.i.h(cVar, attributeSet);
                qVar2.h(sVar, str);
                break;
            case 2:
                sVar = new b.b.i.o(cVar, attributeSet);
                qVar2.h(sVar, str);
                break;
            case 3:
                sVar = qVar2.e(cVar, attributeSet);
                qVar2.h(sVar, str);
                break;
            case 4:
                sVar = new b.b.i.l(cVar, attributeSet);
                qVar2.h(sVar, str);
                break;
            case 5:
                sVar = new u(cVar, attributeSet);
                qVar2.h(sVar, str);
                break;
            case 6:
                sVar = new x(cVar, attributeSet, tech.maryandrew.mangacolorizer.R.attr.spinnerStyle);
                qVar2.h(sVar, str);
                break;
            case 7:
                sVar = qVar2.d(cVar, attributeSet);
                qVar2.h(sVar, str);
                break;
            case 8:
                sVar = new d0(cVar, attributeSet);
                qVar2.h(sVar, str);
                break;
            case 9:
                sVar = new b.b.i.n(cVar, attributeSet, 0);
                qVar2.h(sVar, str);
                break;
            case 10:
                sVar = qVar2.a(cVar, attributeSet);
                qVar2.h(sVar, str);
                break;
            case 11:
                sVar = qVar2.c(cVar, attributeSet);
                qVar2.h(sVar, str);
                break;
            case 12:
                sVar = new b.b.i.k(cVar, attributeSet);
                qVar2.h(sVar, str);
                break;
            case 13:
                sVar = qVar2.b(cVar, attributeSet);
                qVar2.h(sVar, str);
                break;
            default:
                sVar = qVar2.f();
                break;
        }
        if (sVar == null && context != cVar) {
            sVar = null;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                Object[] objArr = qVar2.f751a;
                objArr[0] = cVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i3 = 0;
                    while (true) {
                        String[] strArr = q.f749d;
                        if (i3 < strArr.length) {
                            View viewG = qVar2.g(cVar, str, strArr[i3]);
                            if (viewG != null) {
                                Object[] objArr2 = qVar2.f751a;
                                objArr2[0] = null;
                                objArr2[1] = null;
                                sVar = viewG;
                                qVar2 = objArr2;
                            } else {
                                i3++;
                            }
                        } else {
                            Object[] objArr3 = qVar2.f751a;
                            objArr3[0] = null;
                            objArr3[1] = null;
                            qVar2 = objArr3;
                        }
                    }
                } else {
                    View viewG2 = qVar2.g(cVar, str, null);
                    Object[] objArr4 = qVar2.f751a;
                    objArr4[0] = null;
                    objArr4[1] = null;
                    sVar = viewG2;
                    qVar2 = objArr4;
                }
            } catch (Exception unused) {
                Object[] objArr5 = qVar2.f751a;
                objArr5[0] = sVar;
                objArr5[1] = sVar;
            } catch (Throwable th2) {
                Object[] objArr6 = qVar2.f751a;
                objArr6[0] = sVar;
                objArr6[1] = sVar;
                throw th2;
            }
        }
        if (sVar != null) {
            Context context2 = sVar.getContext();
            if (context2 instanceof ContextWrapper) {
                AtomicInteger atomicInteger = b.i.j.p.f1567a;
                if (sVar.hasOnClickListeners()) {
                    TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, q.f748c);
                    String string2 = typedArrayObtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        sVar.setOnClickListener(new q.a(sVar, string2));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
        }
        return sVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // b.b.c.i
    public void p() {
        Q();
        b.b.c.a aVar = this.j;
        if (aVar != null) {
            ((t) aVar).u = true;
        }
    }

    @Override // b.b.c.i
    public void q(Bundle bundle) {
    }

    @Override // b.b.c.i
    public void r() {
        this.L = true;
        d();
    }

    @Override // b.b.c.i
    public void s() {
        this.L = false;
        Q();
        b.b.c.a aVar = this.j;
        if (aVar != null) {
            t tVar = (t) aVar;
            tVar.u = false;
            b.b.h.g gVar = tVar.t;
            if (gVar != null) {
                gVar.a();
            }
        }
    }

    @Override // b.b.c.i
    public boolean u(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i2 = 108;
        } else if (i2 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i2 = 109;
        }
        if (this.E && i2 == 108) {
            return false;
        }
        if (this.A && i2 == 1) {
            this.A = false;
        }
        if (i2 == 1) {
            X();
            this.E = true;
            return true;
        }
        if (i2 == 2) {
            X();
            this.y = true;
            return true;
        }
        if (i2 == 5) {
            X();
            this.z = true;
            return true;
        }
        if (i2 == 10) {
            X();
            this.C = true;
            return true;
        }
        if (i2 == 108) {
            X();
            this.A = true;
            return true;
        }
        if (i2 != 109) {
            return this.g.requestFeature(i2);
        }
        X();
        this.B = true;
        return true;
    }

    @Override // b.b.c.i
    public void v(int i2) {
        K();
        ViewGroup viewGroup = (ViewGroup) this.v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f).inflate(i2, viewGroup);
        this.h.f838b.onContentChanged();
    }

    @Override // b.b.c.i
    public void w(View view) {
        K();
        ViewGroup viewGroup = (ViewGroup) this.v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.h.f838b.onContentChanged();
    }

    @Override // b.b.c.i
    public void x(View view, ViewGroup.LayoutParams layoutParams) {
        K();
        ViewGroup viewGroup = (ViewGroup) this.v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.h.f838b.onContentChanged();
    }

    @Override // b.b.c.i
    public void z(int i2) {
        this.O = i2;
    }
}
