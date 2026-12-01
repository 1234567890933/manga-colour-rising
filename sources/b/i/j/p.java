package b.i.j;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f1569c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f1567a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static WeakHashMap<View, w> f1568b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f1570d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f1571e = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public static final m f = new a();

    public class a implements m {
        @Override // b.i.j.m
        public b.i.j.c a(b.i.j.c cVar) {
            return cVar;
        }
    }

    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<T> f1573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1574c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1575d;

        public b(int i, Class<T> cls, int i2) {
            this.f1572a = i;
            this.f1573b = cls;
            this.f1575d = 0;
            this.f1574c = i2;
        }

        public b(int i, Class<T> cls, int i2, int i3) {
            this.f1572a = i;
            this.f1573b = cls;
            this.f1575d = i2;
            this.f1574c = i3;
        }

        public boolean a(Boolean bool, Boolean bool2) {
            return (bool == null ? false : bool.booleanValue()) == (bool2 == null ? false : bool2.booleanValue());
        }

        public abstract T b(View view);

        public abstract void c(View view, T t);

        public T d(View view) {
            if (Build.VERSION.SDK_INT >= this.f1574c) {
                return b(view);
            }
            T t = (T) view.getTag(this.f1572a);
            if (this.f1573b.isInstance(t)) {
                return t;
            }
            return null;
        }

        public void e(View view, T t) {
            if (Build.VERSION.SDK_INT >= this.f1574c) {
                c(view, t);
                return;
            }
            if (f(d(view), t)) {
                b.i.j.a aVarE = p.e(view);
                if (aVarE == null) {
                    aVarE = new b.i.j.a();
                }
                p.p(view, aVarE);
                view.setTag(this.f1572a, t);
                p.j(view, this.f1575d);
            }
        }

        public abstract boolean f(T t, T t2);
    }

    public interface c {
        boolean a(View view, KeyEvent keyEvent);
    }

    public static class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ArrayList<WeakReference<View>> f1576d = new ArrayList<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakHashMap<View, Boolean> f1577a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SparseArray<WeakReference<View>> f1578b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WeakReference<KeyEvent> f1579c = null;

        public final View a(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f1577a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewA = a(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewA != null) {
                            return viewA;
                        }
                    }
                }
                if (b(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        public final boolean b(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((c) arrayList.get(size)).a(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }
    }

    static {
        new WeakHashMap();
    }

    public static void a(View view, b.i.j.b0.b.a aVar) {
        b.i.j.a aVarE = e(view);
        if (aVarE == null) {
            aVarE = new b.i.j.a();
        }
        p(view, aVarE);
        m(aVar.a(), view);
        h(view).add(aVar);
        j(view, 0);
    }

    public static w b(View view) {
        if (f1568b == null) {
            f1568b = new WeakHashMap<>();
        }
        w wVar = f1568b.get(view);
        if (wVar != null) {
            return wVar;
        }
        w wVar2 = new w(view);
        f1568b.put(view, wVar2);
        return wVar2;
    }

    public static a0 c(View view, a0 a0Var) {
        WindowInsets windowInsetsH = a0Var.h();
        if (windowInsetsH != null) {
            WindowInsets windowInsetsDispatchApplyWindowInsets = view.dispatchApplyWindowInsets(windowInsetsH);
            if (!windowInsetsDispatchApplyWindowInsets.equals(windowInsetsH)) {
                return a0.j(windowInsetsDispatchApplyWindowInsets, view);
            }
        }
        return a0Var;
    }

    public static boolean d(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList<WeakReference<View>> arrayList = d.f1576d;
        d dVar = (d) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (dVar == null) {
            dVar = new d();
            view.setTag(R.id.tag_unhandled_key_event_manager, dVar);
        }
        if (keyEvent.getAction() == 0) {
            Boolean bool = Boolean.TRUE;
            WeakHashMap<View, Boolean> weakHashMap = dVar.f1577a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList2 = d.f1576d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    if (dVar.f1577a == null) {
                        dVar.f1577a = new WeakHashMap<>();
                    }
                    int size = arrayList2.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        ArrayList<WeakReference<View>> arrayList3 = d.f1576d;
                        View view2 = arrayList3.get(size).get();
                        if (view2 == null) {
                            arrayList3.remove(size);
                        } else {
                            dVar.f1577a.put(view2, bool);
                            for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                dVar.f1577a.put((View) parent, bool);
                            }
                        }
                    }
                }
            }
        }
        View viewA = dVar.a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (dVar.f1578b == null) {
                    dVar.f1578b = new SparseArray<>();
                }
                dVar.f1578b.put(keyCode, new WeakReference<>(viewA));
            }
        }
        return viewA != null;
    }

    public static b.i.j.a e(View view) {
        View.AccessibilityDelegate accessibilityDelegateF = f(view);
        if (accessibilityDelegateF == null) {
            return null;
        }
        return accessibilityDelegateF instanceof b.i.j.a.C0029a ? ((b.i.j.a.C0029a) accessibilityDelegateF).f1502a : new b.i.j.a(accessibilityDelegateF);
    }

    public static View.AccessibilityDelegate f(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getAccessibilityDelegate();
        }
        if (f1570d) {
            return null;
        }
        if (f1569c == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f1569c = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f1570d = true;
                return null;
            }
        }
        Object obj = f1569c.get(view);
        if (obj instanceof View.AccessibilityDelegate) {
            return (View.AccessibilityDelegate) obj;
        }
        return null;
    }

    public static CharSequence g(View view) {
        return new r(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28).d(view);
    }

    public static List<b.i.j.b0.b.a> h(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static a0 i(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        a0 a0VarI = a0.i(rootWindowInsets);
        a0VarI.f1504a.m(a0VarI);
        a0VarI.f1504a.d(view.getRootView());
        return a0VarI;
    }

    public static void j(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = g(view) != null && view.getVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    accessibilityEventObtain.getText().add(g(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                        if (((View) parent).getImportantForAccessibility() == 4) {
                            view.setImportantForAccessibility(2);
                            break;
                        }
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(g(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e2);
                }
            }
        }
    }

    public static a0 k(View view, a0 a0Var) {
        WindowInsets windowInsetsH = a0Var.h();
        if (windowInsetsH != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsH);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsH)) {
                return a0.j(windowInsetsOnApplyWindowInsets, view);
            }
        }
        return a0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static b.i.j.c l(View view, b.i.j.c cVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + cVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        l lVar = (l) view.getTag(R.id.tag_on_receive_content_listener);
        if (lVar == null) {
            return (view instanceof m ? (m) view : f).a(cVar);
        }
        b.i.j.c cVarA = lVar.a(view, cVar);
        if (cVarA == null) {
            return null;
        }
        return (view instanceof m ? (m) view : f).a(cVarA);
    }

    public static void m(int i, View view) {
        List<b.i.j.b0.b.a> listH = h(view);
        for (int i2 = 0; i2 < listH.size(); i2++) {
            if (listH.get(i2).a() == i) {
                listH.remove(i2);
                return;
            }
        }
    }

    public static void n(View view, b.i.j.b0.b.a aVar, CharSequence charSequence, b.i.j.b0.d dVar) {
        a(view, new b.i.j.b0.b.a(null, aVar.f1526b, null, dVar, aVar.f1527c));
    }

    public static void o(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    public static void p(View view, b.i.j.a aVar) {
        if (aVar == null && (f(view) instanceof b.i.j.a.C0029a)) {
            aVar = new b.i.j.a();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.f1501b);
    }

    public static void q(View view, k kVar) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, kVar);
        }
        if (kVar == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new u(view, kVar));
        }
    }
}
