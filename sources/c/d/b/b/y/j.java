package c.d.b.b.y;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class j {
    public static final c m = new h(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f10274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f10275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f10276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f10277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f10278e;
    public c f;
    public c g;
    public c h;
    public f i;
    public f j;
    public f k;
    public f l;

    public j() {
        this.f10274a = new i();
        this.f10275b = new i();
        this.f10276c = new i();
        this.f10277d = new i();
        this.f10278e = new c.d.b.b.y.a(0.0f);
        this.f = new c.d.b.b.y.a(0.0f);
        this.g = new c.d.b.b.y.a(0.0f);
        this.h = new c.d.b.b.y.a(0.0f);
        this.i = new f();
        this.j = new f();
        this.k = new f();
        this.l = new f();
    }

    public static b a(Context context, int i, int i2, c cVar) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, c.d.b.b.b.B);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            c cVarC = c(typedArrayObtainStyledAttributes, 5, cVar);
            c cVarC2 = c(typedArrayObtainStyledAttributes, 8, cVarC);
            c cVarC3 = c(typedArrayObtainStyledAttributes, 9, cVarC);
            c cVarC4 = c(typedArrayObtainStyledAttributes, 7, cVarC);
            c cVarC5 = c(typedArrayObtainStyledAttributes, 6, cVarC);
            b bVar = new b();
            d dVarF = c.d.b.b.a.f(i4);
            bVar.f10279a = dVarF;
            b.b(dVarF);
            bVar.f10283e = cVarC2;
            d dVarF2 = c.d.b.b.a.f(i5);
            bVar.f10280b = dVarF2;
            b.b(dVarF2);
            bVar.f = cVarC3;
            d dVarF3 = c.d.b.b.a.f(i6);
            bVar.f10281c = dVarF3;
            b.b(dVarF3);
            bVar.g = cVarC4;
            d dVarF4 = c.d.b.b.a.f(i7);
            bVar.f10282d = dVarF4;
            b.b(dVarF4);
            bVar.h = cVarC5;
            return bVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b b(Context context, AttributeSet attributeSet, int i, int i2, c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.d.b.b.b.v, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, cVar);
    }

    public static c c(TypedArray typedArray, int i, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i2 = typedValuePeekValue.type;
        if (i2 == 5) {
            return new c.d.b.b.y.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i2 == 6 ? new h(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public boolean d(RectF rectF) {
        boolean z = this.l.getClass().equals(f.class) && this.j.getClass().equals(f.class) && this.i.getClass().equals(f.class) && this.k.getClass().equals(f.class);
        float fA = this.f10278e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f10275b instanceof i) && (this.f10274a instanceof i) && (this.f10276c instanceof i) && (this.f10277d instanceof i));
    }

    public j e(float f) {
        b bVar = new b(this);
        bVar.c(f);
        return bVar.a();
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f10279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f10280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f10281c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public d f10282d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f10283e;
        public c f;
        public c g;
        public c h;
        public f i;
        public f j;
        public f k;
        public f l;

        public b() {
            this.f10279a = new i();
            this.f10280b = new i();
            this.f10281c = new i();
            this.f10282d = new i();
            this.f10283e = new c.d.b.b.y.a(0.0f);
            this.f = new c.d.b.b.y.a(0.0f);
            this.g = new c.d.b.b.y.a(0.0f);
            this.h = new c.d.b.b.y.a(0.0f);
            this.i = new f();
            this.j = new f();
            this.k = new f();
            this.l = new f();
        }

        public static float b(d dVar) {
            Object obj;
            if (dVar instanceof i) {
                obj = (i) dVar;
            } else {
                if (!(dVar instanceof e)) {
                    return -1.0f;
                }
                obj = (e) dVar;
            }
            Objects.requireNonNull(obj);
            return -1.0f;
        }

        public j a() {
            return new j(this, null);
        }

        public b c(float f) {
            this.f10283e = new c.d.b.b.y.a(f);
            this.f = new c.d.b.b.y.a(f);
            this.g = new c.d.b.b.y.a(f);
            this.h = new c.d.b.b.y.a(f);
            return this;
        }

        public b d(float f) {
            this.h = new c.d.b.b.y.a(f);
            return this;
        }

        public b e(float f) {
            this.g = new c.d.b.b.y.a(f);
            return this;
        }

        public b f(float f) {
            this.f10283e = new c.d.b.b.y.a(f);
            return this;
        }

        public b g(float f) {
            this.f = new c.d.b.b.y.a(f);
            return this;
        }

        public b(j jVar) {
            this.f10279a = new i();
            this.f10280b = new i();
            this.f10281c = new i();
            this.f10282d = new i();
            this.f10283e = new c.d.b.b.y.a(0.0f);
            this.f = new c.d.b.b.y.a(0.0f);
            this.g = new c.d.b.b.y.a(0.0f);
            this.h = new c.d.b.b.y.a(0.0f);
            this.i = new f();
            this.j = new f();
            this.k = new f();
            this.l = new f();
            this.f10279a = jVar.f10274a;
            this.f10280b = jVar.f10275b;
            this.f10281c = jVar.f10276c;
            this.f10282d = jVar.f10277d;
            this.f10283e = jVar.f10278e;
            this.f = jVar.f;
            this.g = jVar.g;
            this.h = jVar.h;
            this.i = jVar.i;
            this.j = jVar.j;
            this.k = jVar.k;
            this.l = jVar.l;
        }
    }

    public j(b bVar, a aVar) {
        this.f10274a = bVar.f10279a;
        this.f10275b = bVar.f10280b;
        this.f10276c = bVar.f10281c;
        this.f10277d = bVar.f10282d;
        this.f10278e = bVar.f10283e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
    }
}
