package c.d.b.b.t;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public class a extends b.i.j.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckableImageButton f10200d;

    public a(CheckableImageButton checkableImageButton) {
        this.f10200d = checkableImageButton;
    }

    @Override // b.i.j.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f1500a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setChecked(this.f10200d.isChecked());
    }

    @Override // b.i.j.a
    public void d(View view, b.i.j.b0.b bVar) {
        this.f1500a.onInitializeAccessibilityNodeInfo(view, bVar.f1521a);
        bVar.f1521a.setCheckable(this.f10200d.f10757e);
        bVar.f1521a.setChecked(this.f10200d.isChecked());
    }
}
