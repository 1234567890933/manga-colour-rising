package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b.i.j.p;
import c.d.b.b.c.d;
import c.d.b.b.c.g;
import c.d.b.b.c.h;
import c.d.b.b.c.i;
import c.d.b.b.e0.e;
import c.d.b.b.n.c;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f10807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f10808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f10809e;
    public final int[] f;
    public float g;
    public float h;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f10810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f10811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f10812c;

        public a(FabTransformationBehavior fabTransformationBehavior, boolean z, View view, View view2) {
            this.f10810a = z;
            this.f10811b = view;
            this.f10812c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f10810a) {
                return;
            }
            this.f10811b.setVisibility(4);
            this.f10812c.setAlpha(1.0f);
            this.f10812c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f10810a) {
                this.f10811b.setVisibility(0);
                this.f10812c.setAlpha(0.0f);
                this.f10812c.setVisibility(4);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f10813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public i f10814b;
    }

    public FabTransformationBehavior() {
        this.f10807c = new Rect();
        this.f10808d = new RectF();
        this.f10809e = new RectF();
        this.f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10807c = new Rect();
        this.f10808d = new RectF();
        this.f10809e = new RectF();
        this.f = new int[2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public AnimatorSet D(View view, View view2, boolean z, boolean z2) {
        c cVar;
        Animator animatorE;
        ArrayList arrayList;
        ObjectAnimator objectAnimatorOfInt;
        b bVarN = N(view2.getContext(), z);
        if (z) {
            this.g = view.getTranslationX();
            this.h = view.getTranslationY();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        L(view, view2, z, z2, bVarN, arrayList2);
        RectF rectF = this.f10808d;
        M(view, view2, z, z2, bVarN, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float F = F(view, view2, bVarN.f10814b);
        float fG = G(view, view2, bVarN.f10814b);
        Pair<h, h> pairE = E(F, fG, z, bVarN);
        h hVar = (h) pairE.first;
        h hVar2 = (h) pairE.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z) {
            F = this.g;
        }
        fArr[0] = F;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z) {
            fG = this.h;
        }
        fArr2[0] = fG;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        hVar.a(objectAnimatorOfFloat);
        hVar2.a(objectAnimatorOfFloat2);
        arrayList2.add(objectAnimatorOfFloat);
        arrayList2.add(objectAnimatorOfFloat2);
        boolean z3 = view2 instanceof c;
        if (z3 && (view instanceof ImageView)) {
            c cVar2 = (c) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z) {
                    if (!z2) {
                        drawable.setAlpha(255);
                    }
                    objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, d.f9971b, 0);
                } else {
                    objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, d.f9971b, 255);
                }
                objectAnimatorOfInt.addUpdateListener(new c.d.b.b.e0.a(this, view2));
                bVarN.f10813a.d("iconFade").a(objectAnimatorOfInt);
                arrayList2.add(objectAnimatorOfInt);
                arrayList3.add(new c.d.b.b.e0.b(this, cVar2, drawable));
            }
        }
        if (z3) {
            c cVar3 = (c) view2;
            i iVar = bVarN.f10814b;
            RectF rectF2 = this.f10808d;
            RectF rectF3 = this.f10809e;
            I(view, rectF2);
            rectF2.offset(this.g, this.h);
            I(view2, rectF3);
            rectF3.offset(-F(view, view2, iVar), 0.0f);
            float fCenterX = rectF2.centerX() - rectF3.left;
            i iVar2 = bVarN.f10814b;
            RectF rectF4 = this.f10808d;
            RectF rectF5 = this.f10809e;
            I(view, rectF4);
            rectF4.offset(this.g, this.h);
            I(view2, rectF5);
            rectF5.offset(0.0f, -G(view, view2, iVar2));
            float fCenterY = rectF4.centerY() - rectF5.top;
            ((FloatingActionButton) view).g(this.f10807c);
            float fWidth2 = this.f10807c.width() / 2.0f;
            h hVarD = bVarN.f10813a.d("expansion");
            if (z) {
                if (!z2) {
                    cVar3.setRevealInfo(new c.e(fCenterX, fCenterY, fWidth2));
                }
                if (z2) {
                    fWidth2 = cVar3.getRevealInfo().f10091c;
                }
                float fH = c.d.b.b.a.h(fCenterX, fCenterY, 0.0f, 0.0f);
                float fH2 = c.d.b.b.a.h(fCenterX, fCenterY, fWidth, 0.0f);
                float fH3 = c.d.b.b.a.h(fCenterX, fCenterY, fWidth, fHeight);
                float fH4 = c.d.b.b.a.h(fCenterX, fCenterY, 0.0f, fHeight);
                if (fH <= fH2 || fH <= fH3 || fH <= fH4) {
                    fH = (fH2 <= fH3 || fH2 <= fH4) ? fH3 > fH4 ? fH3 : fH4 : fH2;
                }
                animatorE = c.d.b.b.a.e(cVar3, fCenterX, fCenterY, fH);
                animatorE.addListener(new c.d.b.b.e0.c(this, cVar3));
                long j = hVarD.f9979a;
                int i = (int) fCenterX;
                int i2 = (int) fCenterY;
                if (j > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i, i2, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j);
                    arrayList2.add(animatorCreateCircularReveal);
                }
                cVar = cVar3;
            } else {
                float f = cVar3.getRevealInfo().f10091c;
                Animator animatorE2 = c.d.b.b.a.e(cVar3, fCenterX, fCenterY, fWidth2);
                long j2 = hVarD.f9979a;
                int i3 = (int) fCenterX;
                int i4 = (int) fCenterY;
                if (j2 > 0) {
                    Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i3, i4, f, f);
                    animatorCreateCircularReveal2.setStartDelay(0L);
                    animatorCreateCircularReveal2.setDuration(j2);
                    arrayList2.add(animatorCreateCircularReveal2);
                }
                long j3 = hVarD.f9979a;
                long j4 = hVarD.f9980b;
                g gVar = bVarN.f10813a;
                int i5 = gVar.f9977a.f1180d;
                int i6 = 0;
                long jMax = 0;
                while (i6 < i5) {
                    int i7 = i5;
                    h hVarL = gVar.f9977a.l(i6);
                    jMax = Math.max(jMax, hVarL.f9979a + hVarL.f9980b);
                    i6++;
                    i5 = i7;
                    cVar3 = cVar3;
                    i3 = i3;
                    gVar = gVar;
                }
                cVar = cVar3;
                int i8 = i3;
                long j5 = j3 + j4;
                if (j5 < jMax) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i8, i4, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j5);
                    animatorCreateCircularReveal3.setDuration(jMax - j5);
                    arrayList2.add(animatorCreateCircularReveal3);
                }
                animatorE = animatorE2;
            }
            hVarD.a(animatorE);
            arrayList2.add(animatorE);
            arrayList = arrayList3;
            arrayList.add(new c.d.b.b.n.a(cVar));
        } else {
            bVarN = bVarN;
            arrayList = arrayList3;
        }
        K(view, view2, z, z2, bVarN, arrayList2);
        J(view2, z, z2, bVarN, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        c.d.b.b.a.v(animatorSet, arrayList2);
        animatorSet.addListener(new a(this, z, view2, view));
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList.get(i9));
        }
        return animatorSet;
    }

    public final Pair<h, h> E(float f, float f2, boolean z, b bVar) {
        h hVarD;
        g gVar;
        String str;
        if (f == 0.0f || f2 == 0.0f) {
            hVarD = bVar.f10813a.d("translationXLinear");
            gVar = bVar.f10813a;
            str = "translationYLinear";
        } else if ((!z || f2 >= 0.0f) && (z || f2 <= 0.0f)) {
            hVarD = bVar.f10813a.d("translationXCurveDownwards");
            gVar = bVar.f10813a;
            str = "translationYCurveDownwards";
        } else {
            hVarD = bVar.f10813a.d("translationXCurveUpwards");
            gVar = bVar.f10813a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(hVarD, gVar.d(str));
    }

    public final float F(View view, View view2, i iVar) {
        RectF rectF = this.f10808d;
        RectF rectF2 = this.f10809e;
        I(view, rectF);
        rectF.offset(this.g, this.h);
        I(view2, rectF2);
        Objects.requireNonNull(iVar);
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float G(View view, View view2, i iVar) {
        RectF rectF = this.f10808d;
        RectF rectF2 = this.f10809e;
        I(view, rectF);
        rectF.offset(this.g, this.h);
        I(view2, rectF2);
        Objects.requireNonNull(iVar);
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final float H(b bVar, h hVar, float f, float f2) {
        long j = hVar.f9979a;
        long j2 = hVar.f9980b;
        h hVarD = bVar.f10813a.d("expansion");
        float interpolation = hVar.b().getInterpolation((((hVarD.f9979a + hVarD.f9980b) + 17) - j) / j2);
        TimeInterpolator timeInterpolator = c.d.b.b.c.a.f9964a;
        return c.a.a.a.a.a(f2, f, interpolation, f);
    }

    public final void I(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public final void J(View view, boolean z, boolean z2, b bVar, List list) {
        ViewGroup viewGroupO;
        ObjectAnimator objectAnimatorOfFloat;
        if (view instanceof ViewGroup) {
            boolean z3 = view instanceof c;
            View viewFindViewById = view.findViewById(R.id.mtrl_child_content_container);
            if (viewFindViewById != null) {
                viewGroupO = O(viewFindViewById);
            } else {
                if ((view instanceof e) || (view instanceof c.d.b.b.e0.d)) {
                    view = ((ViewGroup) view).getChildAt(0);
                }
                viewGroupO = O(view);
            }
            if (viewGroupO == null) {
                return;
            }
            if (z) {
                if (!z2) {
                    c.d.b.b.c.c.f9970a.set(viewGroupO, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupO, c.d.b.b.c.c.f9970a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupO, c.d.b.b.c.c.f9970a, 0.0f);
            }
            bVar.f10813a.d("contentFade").a(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K(View view, View view2, boolean z, boolean z2, b bVar, List list) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof c) {
            c cVar = (c) view2;
            AtomicInteger atomicInteger = p.f1567a;
            ColorStateList backgroundTintList = view.getBackgroundTintList();
            int colorForState = backgroundTintList != null ? backgroundTintList.getColorForState(view.getDrawableState(), backgroundTintList.getDefaultColor()) : 0;
            int i = 16777215 & colorForState;
            if (z) {
                if (!z2) {
                    cVar.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(cVar, c.d.f10088a, i);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(cVar, c.d.f10088a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(c.d.b.b.c.b.f9969a);
            bVar.f10813a.d("color").a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    @TargetApi(21)
    public final void L(View view, View view2, boolean z, boolean z2, b bVar, List list) {
        ObjectAnimator objectAnimatorOfFloat;
        AtomicInteger atomicInteger = p.f1567a;
        float elevation = view2.getElevation() - view.getElevation();
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-elevation);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -elevation);
        }
        bVar.f10813a.d("elevation").a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    public final void M(View view, View view2, boolean z, boolean z2, b bVar, List list, RectF rectF) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float F = F(view, view2, bVar.f10814b);
        float fG = G(view, view2, bVar.f10814b);
        Pair<h, h> pairE = E(F, fG, z, bVar);
        h hVar = (h) pairE.first;
        h hVar2 = (h) pairE.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-F);
                view2.setTranslationY(-fG);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float fH = H(bVar, hVar, -F, 0.0f);
            float fH2 = H(bVar, hVar2, -fG, 0.0f);
            Rect rect = this.f10807c;
            view2.getWindowVisibleDisplayFrame(rect);
            RectF rectF2 = this.f10808d;
            rectF2.set(rect);
            RectF rectF3 = this.f10809e;
            I(view2, rectF3);
            rectF3.offset(fH, fH2);
            rectF3.intersect(rectF2);
            rectF.set(rectF3);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -F);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fG);
        }
        hVar.a(objectAnimatorOfFloat);
        hVar2.a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    public abstract b N(Context context, boolean z);

    public final ViewGroup O(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void f(CoordinatorLayout.f fVar) {
        if (fVar.h == 0) {
            fVar.h = 80;
        }
    }
}
