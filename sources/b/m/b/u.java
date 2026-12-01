package b.m.b;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes.dex */
public class u extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f1814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f1815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1817e;
    public boolean f;

    public u(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f = true;
        this.f1814b = viewGroup;
        this.f1815c = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public boolean getTransformation(long j, Transformation transformation) {
        this.f = true;
        if (this.f1816d) {
            return !this.f1817e;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f1816d = true;
            b.i.j.n.a(this.f1814b, this);
        }
        return true;
    }

    @Override // android.view.animation.Animation
    public boolean getTransformation(long j, Transformation transformation, float f) {
        this.f = true;
        if (this.f1816d) {
            return !this.f1817e;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.f1816d = true;
            b.i.j.n.a(this.f1814b, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f1816d || !this.f) {
            this.f1814b.endViewTransition(this.f1815c);
            this.f1817e = true;
        } else {
            this.f = false;
            this.f1814b.post(this);
        }
    }
}
