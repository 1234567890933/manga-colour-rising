package b.i.j;

import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f1499c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f1500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View.AccessibilityDelegate f1501b;

    /* JADX INFO: renamed from: b.i.j.a$a, reason: collision with other inner class name */
    public static final class C0029a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f1502a;

        public C0029a(a aVar) {
            this.f1502a = aVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f1502a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            b.i.j.b0.c cVarB = this.f1502a.b(view);
            if (cVarB != null) {
                return (AccessibilityNodeProvider) cVarB.f1531a;
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f1502a.c(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            int iKeyAt;
            b.i.j.b0.b bVar = new b.i.j.b0.b(accessibilityNodeInfo);
            AtomicInteger atomicInteger = p.f1567a;
            Boolean boolD = new q(R.id.tag_screen_reader_focusable, Boolean.class, 28).d(view);
            boolean zBooleanValue = boolD == null ? false : boolD.booleanValue();
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                bVar.f1521a.setScreenReaderFocusable(zBooleanValue);
            } else {
                bVar.h(1, zBooleanValue);
            }
            Boolean boolD2 = new t(R.id.tag_accessibility_heading, Boolean.class, 28).d(view);
            boolean zBooleanValue2 = boolD2 == null ? false : boolD2.booleanValue();
            if (i >= 28) {
                bVar.f1521a.setHeading(zBooleanValue2);
            } else {
                bVar.h(2, zBooleanValue2);
            }
            CharSequence charSequenceG = p.g(view);
            AccessibilityNodeInfo accessibilityNodeInfo2 = bVar.f1521a;
            if (i >= 28) {
                accessibilityNodeInfo2.setPaneTitle(charSequenceG);
            } else {
                accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequenceG);
            }
            CharSequence charSequenceD = new s(R.id.tag_state_description, CharSequence.class, 64, 30).d(view);
            if (i >= 30) {
                bVar.f1521a.setStateDescription(charSequenceD);
            } else {
                bVar.f1521a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequenceD);
            }
            this.f1502a.d(view, bVar);
            CharSequence text = accessibilityNodeInfo.getText();
            if (i < 26) {
                bVar.f1521a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
                bVar.f1521a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
                bVar.f1521a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
                bVar.f1521a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
                SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
                if (sparseArray != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                        if (((WeakReference) sparseArray.valueAt(i2)).get() == null) {
                            arrayList.add(Integer.valueOf(i2));
                        }
                    }
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        sparseArray.remove(((Integer) arrayList.get(i3)).intValue());
                    }
                }
                ClickableSpan[] clickableSpanArrD = b.i.j.b0.b.d(text);
                if (clickableSpanArrD != null && clickableSpanArrD.length > 0) {
                    bVar.f().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", R.id.accessibility_action_clickable_span);
                    SparseArray sparseArray2 = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
                    if (sparseArray2 == null) {
                        sparseArray2 = new SparseArray();
                        view.setTag(R.id.tag_accessibility_clickable_spans, sparseArray2);
                    }
                    for (int i4 = 0; i4 < clickableSpanArrD.length; i4++) {
                        ClickableSpan clickableSpan = clickableSpanArrD[i4];
                        int i5 = 0;
                        while (true) {
                            if (i5 >= sparseArray2.size()) {
                                iKeyAt = b.i.j.b0.b.f1520d;
                                b.i.j.b0.b.f1520d = iKeyAt + 1;
                                break;
                            } else {
                                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray2.valueAt(i5)).get())) {
                                    iKeyAt = sparseArray2.keyAt(i5);
                                    break;
                                }
                                i5++;
                            }
                        }
                        sparseArray2.put(iKeyAt, new WeakReference(clickableSpanArrD[i4]));
                        ClickableSpan clickableSpan2 = clickableSpanArrD[i4];
                        Spanned spanned = (Spanned) text;
                        bVar.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan2)));
                        bVar.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan2)));
                        bVar.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan2)));
                        bVar.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(iKeyAt));
                    }
                }
            }
            List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
            if (listEmptyList == null) {
                listEmptyList = Collections.emptyList();
            }
            for (int i6 = 0; i6 < listEmptyList.size(); i6++) {
                bVar.a((b.i.j.b0.b.a) listEmptyList.get(i6));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f1502a.e(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f1502a.f(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f1502a.g(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f1502a.h(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f1502a.i(view, accessibilityEvent);
        }
    }

    public a() {
        this.f1500a = f1499c;
        this.f1501b = new C0029a(this);
    }

    public a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f1500a = accessibilityDelegate;
        this.f1501b = new C0029a(this);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f1500a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public b.i.j.b0.c b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f1500a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new b.i.j.b0.c(accessibilityNodeProvider);
        }
        return null;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f1500a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, b.i.j.b0.b bVar) {
        this.f1500a.onInitializeAccessibilityNodeInfo(view, bVar.f1521a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f1500a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f1500a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean g(View view, int i, Bundle bundle) {
        boolean zPerformAccessibilityAction;
        WeakReference weakReference;
        boolean z;
        b.i.j.b0.d.a aVarNewInstance;
        Exception e2;
        List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 < listEmptyList.size()) {
                b.i.j.b0.b.a aVar = (b.i.j.b0.b.a) listEmptyList.get(i2);
                if (aVar.a() != i) {
                    i2++;
                } else if (aVar.f1528d != null) {
                    b.i.j.b0.d.a aVar2 = null;
                    Class<? extends b.i.j.b0.d.a> cls = aVar.f1527c;
                    if (cls != null) {
                        try {
                            aVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                            try {
                                Objects.requireNonNull(aVarNewInstance);
                            } catch (Exception e3) {
                                e2 = e3;
                                Class<? extends b.i.j.b0.d.a> cls2 = aVar.f1527c;
                                Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e2);
                            }
                        } catch (Exception e4) {
                            aVarNewInstance = null;
                            e2 = e4;
                        }
                        aVar2 = aVarNewInstance;
                    }
                    zPerformAccessibilityAction = aVar.f1528d.a(view, aVar2);
                    break;
                }
            }
            zPerformAccessibilityAction = false;
            break;
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f1500a.performAccessibilityAction(view, i, bundle);
        }
        if (zPerformAccessibilityAction || i != R.id.accessibility_action_clickable_span) {
            return zPerformAccessibilityAction;
        }
        int i3 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i3)) != null) {
            ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
            if (clickableSpan == null) {
                z = false;
                break;
            }
            ClickableSpan[] clickableSpanArrD = b.i.j.b0.b.d(view.createAccessibilityNodeInfo().getText());
            int i4 = 0;
            while (true) {
                if (clickableSpanArrD == null || i4 >= clickableSpanArrD.length) {
                    z = false;
                    break;
                }
                if (clickableSpan.equals(clickableSpanArrD[i4])) {
                    z = true;
                    break;
                }
                i4++;
            }
            if (z) {
                clickableSpan.onClick(view);
                z2 = true;
            }
        }
        return z2;
    }

    public void h(View view, int i) {
        this.f1500a.sendAccessibilityEvent(view, i);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.f1500a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
