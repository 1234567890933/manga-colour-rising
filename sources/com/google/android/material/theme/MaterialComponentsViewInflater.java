package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import b.b.c.q;
import b.b.i.b0;
import b.b.i.d;
import b.b.i.f;
import b.b.i.g;
import b.b.i.r;
import c.d.b.b.b0.p;
import c.d.b.b.l.a;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends q {
    @Override // b.b.c.q
    public d a(Context context, AttributeSet attributeSet) {
        return new p(context, attributeSet);
    }

    @Override // b.b.c.q
    public f b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // b.b.c.q
    public g c(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }

    @Override // b.b.c.q
    public r d(Context context, AttributeSet attributeSet) {
        return new c.d.b.b.u.a(context, attributeSet);
    }

    @Override // b.b.c.q
    public b0 e(Context context, AttributeSet attributeSet) {
        return new MaterialTextView(context, attributeSet);
    }
}
