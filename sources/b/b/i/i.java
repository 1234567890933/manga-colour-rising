package b.b.i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CompoundButton f991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f992b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f993c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f994d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f995e = false;
    public boolean f;

    public i(CompoundButton compoundButton) {
        this.f991a = compoundButton;
    }

    public void a() {
        Drawable buttonDrawable = this.f991a.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.f994d || this.f995e) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.f994d) {
                    drawableMutate.setTintList(this.f992b);
                }
                if (this.f995e) {
                    drawableMutate.setTintMode(this.f993c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f991a.getDrawableState());
                }
                this.f991a.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b(AttributeSet attributeSet, int i) {
        int iM;
        int iM2;
        Context context = this.f991a.getContext();
        int[] iArr = b.b.b.l;
        a1 a1VarR = a1.r(context, attributeSet, iArr, i, 0);
        CompoundButton compoundButton = this.f991a;
        b.i.j.p.o(compoundButton, compoundButton.getContext(), iArr, attributeSet, a1VarR.f923b, i, 0);
        boolean z = true;
        try {
            if (!a1VarR.p(1) || (iM2 = a1VarR.m(1, 0)) == 0) {
                z = false;
            } else {
                try {
                    CompoundButton compoundButton2 = this.f991a;
                    compoundButton2.setButtonDrawable(b.b.d.a.a.a(compoundButton2.getContext(), iM2));
                } catch (Resources.NotFoundException unused) {
                    z = false;
                }
            }
            if (!z && a1VarR.p(0) && (iM = a1VarR.m(0, 0)) != 0) {
                CompoundButton compoundButton3 = this.f991a;
                compoundButton3.setButtonDrawable(b.b.d.a.a.a(compoundButton3.getContext(), iM));
            }
            if (a1VarR.p(2)) {
                this.f991a.setButtonTintList(a1VarR.c(2));
            }
            if (a1VarR.p(3)) {
                this.f991a.setButtonTintMode(g0.c(a1VarR.j(3, -1), null));
            }
        } finally {
            a1VarR.f923b.recycle();
        }
    }
}
