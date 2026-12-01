package b.x.a.a;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import b.i.c.b.h;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class b extends e implements Animatable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0051b f2205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f2206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArgbEvaluator f2207e;
    public final Drawable.Callback f;

    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            b.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            b.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            b.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: b.x.a.a.b$b, reason: collision with other inner class name */
    public static class C0051b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f f2210b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public AnimatorSet f2211c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ArrayList<Animator> f2212d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public b.f.a<Animator, String> f2213e;

        public C0051b(C0051b c0051b, Drawable.Callback callback, Resources resources) {
            if (c0051b != null) {
                this.f2209a = c0051b.f2209a;
                f fVar = c0051b.f2210b;
                if (fVar != null) {
                    Drawable.ConstantState constantState = fVar.getConstantState();
                    f fVar2 = (f) (resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
                    this.f2210b = fVar2;
                    fVar2.mutate();
                    this.f2210b = fVar2;
                    fVar2.setCallback(callback);
                    this.f2210b.setBounds(c0051b.f2210b.getBounds());
                    this.f2210b.g = false;
                }
                ArrayList<Animator> arrayList = c0051b.f2212d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f2212d = new ArrayList<>(size);
                    this.f2213e = new b.f.a<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = c0051b.f2212d.get(i);
                        Animator animatorClone = animator.clone();
                        String orDefault = c0051b.f2213e.getOrDefault(animator, null);
                        animatorClone.setTarget(this.f2210b.f2218c.f2237b.p.getOrDefault(orDefault, null));
                        this.f2212d.add(animatorClone);
                        this.f2213e.put(animatorClone, orDefault);
                    }
                    if (this.f2211c == null) {
                        this.f2211c = new AnimatorSet();
                    }
                    this.f2211c.playTogether(this.f2212d);
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2209a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public b() {
        this(null, null, null);
    }

    public b(Context context, C0051b c0051b, Resources resources) {
        this.f2207e = null;
        a aVar = new a();
        this.f = aVar;
        this.f2206d = context;
        this.f2205c = new C0051b(null, aVar, null);
    }

    @Override // b.x.a.a.e, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f2205c.f2210b.draw(canvas);
        if (this.f2205c.f2211c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.getAlpha() : this.f2205c.f2210b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f2205c.f2209a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.getColorFilter() : this.f2205c.f2210b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f2217b == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new c(this.f2217b.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f2205c.f2210b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f2205c.f2210b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.getOpacity() : this.f2205c.f2210b.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        XmlResourceParser animation;
        Animator animatorA;
        f fVarA;
        int next;
        int i = Build.VERSION.SDK_INT;
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayG = b.i.b.e.G(resources, theme, attributeSet, b.x.a.a.a.f2204e);
                    int resourceId = typedArrayG.getResourceId(0, 0);
                    if (resourceId != 0) {
                        PorterDuff.Mode mode = f.k;
                        if (i >= 24) {
                            fVarA = new f();
                            ThreadLocal<TypedValue> threadLocal = h.f1396a;
                            fVarA.f2217b = resources.getDrawable(resourceId, theme);
                            new f.i(fVarA.f2217b.getConstantState());
                        } else {
                            try {
                                XmlResourceParser xml = resources.getXml(resourceId);
                                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                                do {
                                    next = xml.next();
                                    if (next == 2) {
                                        break;
                                    }
                                } while (next != 1);
                                if (next != 2) {
                                    throw new XmlPullParserException("No start tag found");
                                }
                                fVarA = f.a(resources, xml, attributeSetAsAttributeSet, theme);
                            } catch (IOException | XmlPullParserException e2) {
                                Log.e("VectorDrawableCompat", "parser error", e2);
                                fVarA = null;
                            }
                        }
                        fVarA.g = false;
                        fVarA.setCallback(this.f);
                        f fVar = this.f2205c.f2210b;
                        if (fVar != null) {
                            fVar.setCallback(null);
                        }
                        this.f2205c.f2210b = fVarA;
                    }
                    typedArrayG.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, b.x.a.a.a.f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f2206d;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        if (i >= 24) {
                            animatorA = AnimatorInflater.loadAnimator(context, resourceId2);
                        } else {
                            Resources resources2 = context.getResources();
                            Resources.Theme theme2 = context.getTheme();
                            try {
                                try {
                                    animation = resources2.getAnimation(resourceId2);
                                    try {
                                        animatorA = b.x.a.a.c.a(context, resources2, theme2, animation, Xml.asAttributeSet(animation), null, 0, 1.0f);
                                        animation.close();
                                    } catch (IOException e3) {
                                        e = e3;
                                        Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException.initCause(e);
                                        throw notFoundException;
                                    } catch (XmlPullParserException e4) {
                                        e = e4;
                                        Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException2.initCause(e);
                                        throw notFoundException2;
                                    } catch (Throwable th) {
                                        th = th;
                                        if (animation != null) {
                                            animation.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    animation = null;
                                }
                            } catch (IOException e5) {
                                e = e5;
                            } catch (XmlPullParserException e6) {
                                e = e6;
                            }
                        }
                        animatorA.setTarget(this.f2205c.f2210b.f2218c.f2237b.p.getOrDefault(string, null));
                        C0051b c0051b = this.f2205c;
                        if (c0051b.f2212d == null) {
                            c0051b.f2212d = new ArrayList<>();
                            this.f2205c.f2213e = new b.f.a<>();
                        }
                        this.f2205c.f2212d.add(animatorA);
                        this.f2205c.f2213e.put(animatorA, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        C0051b c0051b2 = this.f2205c;
        if (c0051b2.f2211c == null) {
            c0051b2.f2211c = new AnimatorSet();
        }
        c0051b2.f2211c.playTogether(c0051b2.f2212d);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.isAutoMirrored() : this.f2205c.f2210b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f2217b;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f2205c.f2211c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.isStateful() : this.f2205c.f2210b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f2205c.f2210b.setBounds(rect);
        }
    }

    @Override // b.x.a.a.e, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.setLevel(i) : this.f2205c.f2210b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.setState(iArr) : this.f2205c.f2210b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f2205c.f2210b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
            return;
        }
        f fVar = this.f2205c.f2210b;
        Drawable drawable2 = fVar.f2217b;
        if (drawable2 != null) {
            drawable2.setAutoMirrored(z);
        } else {
            fVar.f2218c.f2240e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        f fVar = this.f2205c.f2210b;
        Drawable drawable2 = fVar.f2217b;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        } else {
            fVar.f2220e = colorFilter;
            fVar.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            b.i.b.e.M(drawable, i);
        } else {
            this.f2205c.f2210b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            b.i.b.e.N(drawable, colorStateList);
        } else {
            this.f2205c.f2210b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            b.i.b.e.O(drawable, mode);
        } else {
            this.f2205c.f2210b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f2205c.f2210b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f2205c.f2211c.isStarted()) {
                return;
            }
            this.f2205c.f2211c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f2205c.f2211c.end();
        }
    }

    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f2214a;

        public c(Drawable.ConstantState constantState) {
            this.f2214a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f2214a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2214a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            b bVar = new b(null, null, null);
            Drawable drawableNewDrawable = this.f2214a.newDrawable();
            bVar.f2217b = drawableNewDrawable;
            drawableNewDrawable.setCallback(bVar.f);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            b bVar = new b(null, null, null);
            Drawable drawableNewDrawable = this.f2214a.newDrawable(resources);
            bVar.f2217b = drawableNewDrawable;
            drawableNewDrawable.setCallback(bVar.f);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            b bVar = new b(null, null, null);
            Drawable drawableNewDrawable = this.f2214a.newDrawable(resources, theme);
            bVar.f2217b = drawableNewDrawable;
            drawableNewDrawable.setCallback(bVar.f);
            return bVar;
        }
    }
}
