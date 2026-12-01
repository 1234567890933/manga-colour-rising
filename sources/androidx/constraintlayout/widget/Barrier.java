package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import b.g.b.h.a;
import b.g.b.h.d;
import b.g.c.b;
import b.g.c.i;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends b {
    public int i;
    public int j;
    public a k;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    @Override // b.g.c.b
    public void f(AttributeSet attributeSet) {
        super.f(attributeSet);
        this.k = new a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f1341b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 15) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 14) {
                    this.k.o0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 16) {
                    this.k.p0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f1294e = this.k;
        k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 == 6) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000b, code lost:
    
        if (r0 == 6) goto L9;
     */
    @Override // b.g.c.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(d dVar, boolean z) {
        int i;
        int i2 = this.i;
        this.j = i2;
        if (z) {
            if (i2 == 5) {
                i = 1;
                this.j = i;
            }
        } else if (i2 == 5) {
            i = 0;
            this.j = i;
        }
        if (dVar instanceof a) {
            ((a) dVar).n0 = this.j;
        }
    }

    public int getMargin() {
        return this.k.p0;
    }

    public int getType() {
        return this.i;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.k.o0 = z;
    }

    public void setDpMargin(int i) {
        this.k.p0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.k.p0 = i;
    }

    public void setType(int i) {
        this.i = i;
    }
}
