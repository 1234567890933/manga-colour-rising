package c.d.b.b.i;

import android.view.View;
import b.i.j.b0.d;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f10071b;

    public c(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.f10071b = bottomSheetBehavior;
        this.f10070a = i;
    }

    @Override // b.i.j.b0.d
    public boolean a(View view, d.a aVar) {
        this.f10071b.J(this.f10070a);
        return true;
    }
}
