package c.d.b.b.c;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeInterpolator f9981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9983e;

    public h(long j, long j2) {
        this.f9979a = 0L;
        this.f9980b = 300L;
        this.f9981c = null;
        this.f9982d = 0;
        this.f9983e = 1;
        this.f9979a = j;
        this.f9980b = j2;
    }

    public h(long j, long j2, TimeInterpolator timeInterpolator) {
        this.f9979a = 0L;
        this.f9980b = 300L;
        this.f9981c = null;
        this.f9982d = 0;
        this.f9983e = 1;
        this.f9979a = j;
        this.f9980b = j2;
        this.f9981c = timeInterpolator;
    }

    public void a(Animator animator) {
        animator.setStartDelay(this.f9979a);
        animator.setDuration(this.f9980b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f9982d);
            valueAnimator.setRepeatMode(this.f9983e);
        }
    }

    public TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f9981c;
        return timeInterpolator != null ? timeInterpolator : a.f9965b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f9979a == hVar.f9979a && this.f9980b == hVar.f9980b && this.f9982d == hVar.f9982d && this.f9983e == hVar.f9983e) {
            return b().getClass().equals(hVar.b().getClass());
        }
        return false;
    }

    public int hashCode() {
        long j = this.f9979a;
        long j2 = this.f9980b;
        return ((((b().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31)) * 31) + this.f9982d) * 31) + this.f9983e;
    }

    public String toString() {
        return '\n' + h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f9979a + " duration: " + this.f9980b + " interpolator: " + b().getClass() + " repeatCount: " + this.f9982d + " repeatMode: " + this.f9983e + "}\n";
    }
}
