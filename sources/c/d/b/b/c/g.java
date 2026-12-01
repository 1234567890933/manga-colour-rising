package c.d.b.b.c;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.f.h<String, h> f9977a = new b.f.h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.f.h<String, PropertyValuesHolder[]> f9978b = new b.f.h<>();

    public static g a(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return b(context, resourceId);
    }

    public static g b(Context context, int i) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return c(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return c(arrayList);
        } catch (Exception e2) {
            StringBuilder sbJ = c.a.a.a.a.j("Can't load animation resource ID #0x");
            sbJ.append(Integer.toHexString(i));
            Log.w("MotionSpec", sbJ.toString(), e2);
            return null;
        }
    }

    public static g c(List<Animator> list) {
        g gVar = new g();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Animator animator = list.get(i);
            if (!(animator instanceof ObjectAnimator)) {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            gVar.f9978b.put(objectAnimator.getPropertyName(), objectAnimator.getValues());
            String propertyName = objectAnimator.getPropertyName();
            long startDelay = objectAnimator.getStartDelay();
            long duration = objectAnimator.getDuration();
            TimeInterpolator interpolator = objectAnimator.getInterpolator();
            if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                interpolator = a.f9965b;
            } else if (interpolator instanceof AccelerateInterpolator) {
                interpolator = a.f9966c;
            } else if (interpolator instanceof DecelerateInterpolator) {
                interpolator = a.f9967d;
            }
            h hVar = new h(startDelay, duration, interpolator);
            hVar.f9982d = objectAnimator.getRepeatCount();
            hVar.f9983e = objectAnimator.getRepeatMode();
            gVar.f9977a.put(propertyName, hVar);
        }
        return gVar;
    }

    public h d(String str) {
        if (this.f9977a.getOrDefault(str, null) != null) {
            return this.f9977a.getOrDefault(str, null);
        }
        throw new IllegalArgumentException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return this.f9977a.equals(((g) obj).f9977a);
        }
        return false;
    }

    public int hashCode() {
        return this.f9977a.hashCode();
    }

    public String toString() {
        return '\n' + g.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f9977a + "}\n";
    }
}
