package b.i.j.b0;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1531a;

    public static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f1532a;

        public a(c cVar) {
            this.f1532a = cVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            b.i.j.b0.b bVarA = this.f1532a.a(i);
            if (bVarA == null) {
                return null;
            }
            return bVarA.f1521a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            Objects.requireNonNull(this.f1532a);
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.f1532a.c(i, i2, bundle);
        }
    }

    public static class b extends a {
        public b(c cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            b.i.j.b0.b bVarB = this.f1532a.b(i);
            if (bVarB == null) {
                return null;
            }
            return bVarB.f1521a;
        }
    }

    /* JADX INFO: renamed from: b.i.j.b0.c$c, reason: collision with other inner class name */
    public static class C0031c extends b {
        public C0031c(c cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            Objects.requireNonNull(this.f1532a);
        }
    }

    public c() {
        this.f1531a = Build.VERSION.SDK_INT >= 26 ? new C0031c(this) : new b(this);
    }

    public c(Object obj) {
        this.f1531a = obj;
    }

    public b.i.j.b0.b a(int i) {
        return null;
    }

    public b.i.j.b0.b b(int i) {
        return null;
    }

    public boolean c(int i, int i2, Bundle bundle) {
        return false;
    }
}
