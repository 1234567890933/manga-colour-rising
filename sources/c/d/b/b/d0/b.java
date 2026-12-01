package c.d.b.b.d0;

import android.view.View;
import com.google.android.material.timepicker.ClockFaceView;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class b extends b.i.j.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f10014d;

    public b(ClockFaceView clockFaceView) {
        this.f10014d = clockFaceView;
    }

    @Override // b.i.j.a
    public void d(View view, b.i.j.b0.b bVar) {
        this.f1500a.onInitializeAccessibilityNodeInfo(view, bVar.f1521a);
        int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (iIntValue > 0) {
            bVar.f1521a.setTraversalAfter(this.f10014d.A.get(iIntValue - 1));
        }
        bVar.j(b.i.j.b0.b.c.a(0, 1, iIntValue, 1, false, view.isSelected()));
    }
}
