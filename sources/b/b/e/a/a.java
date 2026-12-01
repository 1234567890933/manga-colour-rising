package b.b.e.a;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import b.b.i.p0;
import b.f.i;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public class a extends b.b.e.a.d {
    public c q;
    public g r;
    public int s;
    public int t;
    public boolean u;

    public static class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animatable f779a;

        public b(Animatable animatable) {
            super(null);
            this.f779a = animatable;
        }

        @Override // b.b.e.a.a.g
        public void c() {
            this.f779a.start();
        }

        @Override // b.b.e.a.a.g
        public void d() {
            this.f779a.stop();
        }
    }

    public static class c extends b.b.e.a.d.a {
        public b.f.e<Long> K;
        public i<Integer> L;

        public c(c cVar, a aVar, Resources resources) {
            i<Integer> iVar;
            super(cVar, aVar, resources);
            if (cVar != null) {
                this.K = cVar.K;
                iVar = cVar.L;
            } else {
                this.K = new b.f.e<>();
                iVar = new i<>();
            }
            this.L = iVar;
        }

        public static long h(int i, int i2) {
            return ((long) i2) | (((long) i) << 32);
        }

        @Override // b.b.e.a.d.a, b.b.e.a.b.c
        public void e() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        public int i(int i) {
            if (i < 0) {
                return 0;
            }
            return this.L.d(i, 0).intValue();
        }

        @Override // b.b.e.a.d.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // b.b.e.a.d.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    public static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b.x.a.a.b f780a;

        public d(b.x.a.a.b bVar) {
            super(null);
            this.f780a = bVar;
        }

        @Override // b.b.e.a.a.g
        public void c() {
            this.f780a.start();
        }

        @Override // b.b.e.a.a.g
        public void d() {
            this.f780a.stop();
        }
    }

    public static class e extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ObjectAnimator f781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f782b;

        public e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super(null);
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            objectAnimatorOfInt.setAutoCancel(true);
            objectAnimatorOfInt.setDuration(fVar.f785c);
            objectAnimatorOfInt.setInterpolator(fVar);
            this.f782b = z2;
            this.f781a = objectAnimatorOfInt;
        }

        @Override // b.b.e.a.a.g
        public boolean a() {
            return this.f782b;
        }

        @Override // b.b.e.a.a.g
        public void b() {
            this.f781a.reverse();
        }

        @Override // b.b.e.a.a.g
        public void c() {
            this.f781a.start();
        }

        @Override // b.b.e.a.a.g
        public void d() {
            this.f781a.cancel();
        }
    }

    public static class f implements TimeInterpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f785c;

        public f(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f784b = numberOfFrames;
            int[] iArr = this.f783a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f783a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f783a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f785c = i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f785c) + 0.5f);
            int i2 = this.f784b;
            int[] iArr = this.f783a;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f785c : 0.0f);
        }
    }

    public static abstract class g {
        public g(C0011a c0011a) {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    public a(c cVar, Resources resources) {
        super(null);
        this.s = -1;
        this.t = -1;
        c cVar2 = new c(cVar, this, resources);
        super.e(cVar2);
        this.q = cVar2;
        onStateChange(getState());
        jumpToCurrentState();
    }

    public static a g(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int i;
        int next;
        int next2;
        Context context2 = context;
        Resources resources2 = resources;
        String name = xmlPullParser.getName();
        if (!name.equals("animated-selector")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
        }
        Drawable drawableA = null;
        a aVar = new a(null, null);
        TypedArray typedArrayG = b.i.b.e.G(resources2, theme, attributeSet, b.b.f.a.f798a);
        int i2 = 1;
        aVar.setVisible(typedArrayG.getBoolean(1, true), true);
        c cVar = aVar.q;
        cVar.f795d |= typedArrayG.getChangingConfigurations();
        int i3 = 2;
        cVar.i = typedArrayG.getBoolean(2, cVar.i);
        int i4 = 3;
        cVar.l = typedArrayG.getBoolean(3, cVar.l);
        int i5 = 4;
        cVar.A = typedArrayG.getInt(4, cVar.A);
        cVar.B = typedArrayG.getInt(5, cVar.B);
        boolean z = false;
        aVar.setDither(typedArrayG.getBoolean(0, cVar.x));
        aVar.f786b.f(resources2);
        typedArrayG.recycle();
        int depth2 = xmlPullParser.getDepth() + 1;
        while (true) {
            int next3 = xmlPullParser.next();
            if (next3 == i2 || ((depth = xmlPullParser.getDepth()) < depth2 && next3 == i4)) {
                break;
            }
            if (next3 == i3 && depth <= depth2) {
                if (xmlPullParser.getName().equals("item")) {
                    TypedArray typedArrayG2 = b.i.b.e.G(resources2, theme, attributeSet, b.b.f.a.f799b);
                    int resourceId = typedArrayG2.getResourceId(z ? 1 : 0, z ? 1 : 0);
                    int resourceId2 = typedArrayG2.getResourceId(i2, -1);
                    if (resourceId2 > 0) {
                        drawableA = p0.d().f(context2, resourceId2);
                    }
                    typedArrayG2.recycle();
                    int attributeCount = attributeSet.getAttributeCount();
                    int[] iArr = new int[attributeCount];
                    int i6 = z ? 1 : 0;
                    int i7 = i6;
                    while (i6 < attributeCount) {
                        int attributeNameResource = attributeSet.getAttributeNameResource(i6);
                        int i8 = depth2;
                        if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                            int i9 = (i7 == true ? 1 : 0) + 1;
                            if (!attributeSet.getAttributeBooleanValue(i6, z)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr[i7 == true ? 1 : 0] = attributeNameResource;
                            i7 = i9;
                        }
                        i6++;
                        depth2 = i8;
                    }
                    i = depth2;
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr, i7 == true ? 1 : 0);
                    if (drawableA == null) {
                        do {
                            next2 = xmlPullParser.next();
                        } while (next2 == i5);
                        if (next2 != 2) {
                            throw new XmlPullParserException(c.a.a.a.a.i(xmlPullParser, new StringBuilder(), ": <item> tag requires a 'drawable' attribute or child tag defining a drawable"));
                        }
                        drawableA = xmlPullParser.getName().equals("vector") ? b.x.a.a.f.a(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                    }
                    if (drawableA == null) {
                        throw new XmlPullParserException(c.a.a.a.a.i(xmlPullParser, new StringBuilder(), ": <item> tag requires a 'drawable' attribute or child tag defining a drawable"));
                    }
                    c cVar2 = aVar.q;
                    int iA = cVar2.a(drawableA);
                    cVar2.J[iA] = iArrTrimStateSet;
                    cVar2.L.f(iA, Integer.valueOf(resourceId));
                    drawableA = null;
                    i2 = 1;
                    i3 = 2;
                    i4 = 3;
                } else {
                    i = depth2;
                    if (xmlPullParser.getName().equals("transition")) {
                        TypedArray typedArrayG3 = b.i.b.e.G(resources2, theme, attributeSet, b.b.f.a.f800c);
                        int resourceId3 = typedArrayG3.getResourceId(2, -1);
                        int resourceId4 = typedArrayG3.getResourceId(1, -1);
                        int resourceId5 = typedArrayG3.getResourceId(z ? 1 : 0, -1);
                        Drawable drawableF = resourceId5 > 0 ? p0.d().f(context2, resourceId5) : null;
                        boolean z2 = typedArrayG3.getBoolean(3, z);
                        typedArrayG3.recycle();
                        if (drawableF == null) {
                            do {
                                next = xmlPullParser.next();
                            } while (next == i5);
                            if (next != 2) {
                                throw new XmlPullParserException(c.a.a.a.a.i(xmlPullParser, new StringBuilder(), ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable"));
                            }
                            if (xmlPullParser.getName().equals("animated-vector")) {
                                drawableF = new b.x.a.a.b(context2, null, null);
                                drawableF.inflate(resources2, xmlPullParser, attributeSet, theme);
                            } else {
                                drawableF = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                            }
                        }
                        if (drawableF == null) {
                            throw new XmlPullParserException(c.a.a.a.a.i(xmlPullParser, new StringBuilder(), ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable"));
                        }
                        if (resourceId3 == -1 || resourceId4 == -1) {
                            throw new XmlPullParserException(c.a.a.a.a.i(xmlPullParser, new StringBuilder(), ": <transition> tag requires 'fromId' & 'toId' attributes"));
                        }
                        c cVar3 = aVar.q;
                        int iA2 = cVar3.a(drawableF);
                        long jH = c.h(resourceId3, resourceId4);
                        long j = z2 ? 8589934592L : 0L;
                        long j2 = iA2;
                        cVar3.K.a(jH, Long.valueOf(j2 | j));
                        if (z2) {
                            cVar3.K.a(c.h(resourceId4, resourceId3), Long.valueOf(j2 | 4294967296L | j));
                        }
                    }
                    drawableA = null;
                    i2 = 1;
                    z = false;
                    i3 = 2;
                    i4 = 3;
                    i5 = 4;
                    context2 = context;
                    resources2 = resources;
                }
                depth2 = i;
            }
        }
        aVar.onStateChange(aVar.getState());
        return aVar;
    }

    @Override // b.b.e.a.d, b.b.e.a.b
    public b.b.e.a.b.c b() {
        return new c(this.q, this, null);
    }

    @Override // b.b.e.a.d, b.b.e.a.b
    public void e(b.b.e.a.b.c cVar) {
        super.e(cVar);
        if (cVar instanceof c) {
            this.q = (c) cVar;
        }
    }

    @Override // b.b.e.a.d
    /* JADX INFO: renamed from: f */
    public b.b.e.a.d.a b() {
        return new c(this.q, this, null);
    }

    @Override // b.b.e.a.d, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // b.b.e.a.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.r;
        if (gVar != null) {
            gVar.d();
            this.r = null;
            d(this.s);
            this.s = -1;
            this.t = -1;
        }
    }

    @Override // b.b.e.a.d, b.b.e.a.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.u) {
            super.mutate();
            if (this == this) {
                this.q.e();
                this.u = true;
            }
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x008c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ed  */
    @Override // b.b.e.a.d, b.b.e.a.b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        c cVar;
        int i;
        int i2;
        boolean z;
        int iLongValue;
        boolean z2;
        Object obj;
        g bVar;
        boolean z3;
        c cVar2 = this.q;
        int iG = cVar2.g(iArr);
        if (iG < 0) {
            iG = cVar2.g(StateSet.WILD_CARD);
        }
        int i3 = this.h;
        boolean z4 = true;
        if (iG == i3) {
            z4 = false;
        } else {
            g gVar = this.r;
            if (gVar == null) {
                this.r = null;
                this.t = -1;
                this.s = -1;
                cVar = this.q;
                i = cVar.i(i3);
                i2 = cVar.i(iG);
                if (i2 != 0 && i != 0) {
                    iLongValue = (int) cVar.K.f(c.h(i, i2), -1L).longValue();
                    if (iLongValue >= 0) {
                        if ((cVar.K.f(c.h(i, i2), -1L).longValue() & 8589934592L) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        d(iLongValue);
                        obj = this.f788d;
                        if (obj instanceof AnimationDrawable) {
                            if ((cVar.K.f(c.h(i, i2), -1L).longValue() & 4294967296L) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            bVar = new e((AnimationDrawable) obj, z3, z2);
                        } else if (obj instanceof b.x.a.a.b) {
                            bVar = new d((b.x.a.a.b) obj);
                        } else if (obj instanceof Animatable) {
                            bVar = new b((Animatable) obj);
                        }
                        bVar.c();
                        this.r = bVar;
                        this.t = i3;
                        this.s = iG;
                        z = true;
                    }
                }
                z = false;
            } else {
                if (iG != this.s) {
                    if (iG == this.t && gVar.a()) {
                        gVar.b();
                        this.s = this.t;
                        this.t = iG;
                    } else {
                        i3 = this.s;
                        gVar.d();
                        this.r = null;
                        this.t = -1;
                        this.s = -1;
                        cVar = this.q;
                        i = cVar.i(i3);
                        i2 = cVar.i(iG);
                        if (i2 != 0) {
                            iLongValue = (int) cVar.K.f(c.h(i, i2), -1L).longValue();
                            if (iLongValue >= 0) {
                                if ((cVar.K.f(c.h(i, i2), -1L).longValue() & 8589934592L) != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                d(iLongValue);
                                obj = this.f788d;
                                if (obj instanceof AnimationDrawable) {
                                    if ((cVar.K.f(c.h(i, i2), -1L).longValue() & 4294967296L) != 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    bVar = new e((AnimationDrawable) obj, z3, z2);
                                } else if (obj instanceof b.x.a.a.b) {
                                    bVar = new d((b.x.a.a.b) obj);
                                } else if (obj instanceof Animatable) {
                                    bVar = new b((Animatable) obj);
                                }
                                bVar.c();
                                this.r = bVar;
                                this.t = i3;
                                this.s = iG;
                            }
                        }
                        z = false;
                    }
                }
                z = true;
            }
            if (!z && !d(iG)) {
                z4 = false;
            }
        }
        Drawable drawable = this.f788d;
        return drawable != null ? z4 | drawable.setState(iArr) : z4;
    }

    @Override // b.b.e.a.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        g gVar = this.r;
        if (gVar != null && (visible || z2)) {
            if (z) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
