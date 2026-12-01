package c.d.b.b.n;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* JADX INFO: loaded from: classes.dex */
public interface c {

    public static class b implements TypeEvaluator<e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TypeEvaluator<e> f10085b = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f10086a = new e(null);

        @Override // android.animation.TypeEvaluator
        public e evaluate(float f, e eVar, e eVar2) {
            e eVar3 = eVar;
            e eVar4 = eVar2;
            e eVar5 = this.f10086a;
            float fT = c.d.b.b.a.t(eVar3.f10089a, eVar4.f10089a, f);
            float fT2 = c.d.b.b.a.t(eVar3.f10090b, eVar4.f10090b, f);
            float fT3 = c.d.b.b.a.t(eVar3.f10091c, eVar4.f10091c, f);
            eVar5.f10089a = fT;
            eVar5.f10090b = fT2;
            eVar5.f10091c = fT3;
            return this.f10086a;
        }
    }

    /* JADX INFO: renamed from: c.d.b.b.n.c$c, reason: collision with other inner class name */
    public static class C0091c extends Property<c, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property<c, e> f10087a = new C0091c("circularReveal");

        public C0091c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        public e get(c cVar) {
            return cVar.getRevealInfo();
        }

        @Override // android.util.Property
        public void set(c cVar, e eVar) {
            cVar.setRevealInfo(eVar);
        }
    }

    public static class d extends Property<c, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property<c, Integer> f10088a = new d("circularRevealScrimColor");

        public d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        public Integer get(c cVar) {
            return Integer.valueOf(cVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public void set(c cVar, Integer num) {
            cVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f10089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f10090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f10091c;

        public e() {
        }

        public e(float f, float f2, float f3) {
            this.f10089a = f;
            this.f10090b = f2;
            this.f10091c = f3;
        }

        public e(a aVar) {
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(e eVar);
}
