package c.c.a.a;

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import c.c.a.a.h.e;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2902a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2903b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScaleGestureDetector f2904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public VelocityTracker f2905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2906e;
    public float f;
    public float g;
    public final float h;
    public final float i;
    public b j;

    /* JADX INFO: renamed from: c.c.a.a.a$a, reason: collision with other inner class name */
    public class ScaleGestureDetectorOnScaleGestureListenerC0077a implements ScaleGestureDetector.OnScaleGestureListener {
        public ScaleGestureDetectorOnScaleGestureListenerC0077a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                return false;
            }
            ((h) a.this.j).m(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }

    public a(Context context, b bVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.h = viewConfiguration.getScaledTouchSlop();
        this.j = bVar;
        this.f2904c = new ScaleGestureDetector(context, new ScaleGestureDetectorOnScaleGestureListenerC0077a());
    }

    public final float a(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f2903b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    public final float b(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f2903b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    public boolean c() {
        return this.f2904c.isInProgress();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e A[PHI: r2
      0x004e: PHI (r2v19 android.view.VelocityTracker) = (r2v8 android.view.VelocityTracker), (r2v22 android.view.VelocityTracker) binds: [B:78:0x01a2, B:20:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean d(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int iRound;
        int i;
        int iRound2;
        int i2;
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f2902a = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f2905d = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.f = a(motionEvent);
            this.g = b(motionEvent);
            this.f2906e = false;
        } else if (action == 1) {
            this.f2902a = -1;
            if (this.f2906e && this.f2905d != null) {
                this.f = a(motionEvent);
                this.g = b(motionEvent);
                this.f2905d.addMovement(motionEvent);
                this.f2905d.computeCurrentVelocity(1000);
                float xVelocity = this.f2905d.getXVelocity();
                float yVelocity = this.f2905d.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.i) {
                    h hVar = (h) this.j;
                    h.e eVar = hVar.new e(hVar.i.getContext());
                    hVar.x = eVar;
                    int i3 = hVar.i(hVar.i);
                    int iG = hVar.g(hVar.i);
                    int i4 = (int) (-xVelocity);
                    int i5 = (int) (-yVelocity);
                    RectF rectFC = h.this.c();
                    if (rectFC != null) {
                        int iRound3 = Math.round(-rectFC.left);
                        float f = i3;
                        if (f < rectFC.width()) {
                            iRound = Math.round(rectFC.width() - f);
                            i = 0;
                        } else {
                            iRound = iRound3;
                            i = iRound;
                        }
                        int iRound4 = Math.round(-rectFC.top);
                        float f2 = iG;
                        if (f2 < rectFC.height()) {
                            iRound2 = Math.round(rectFC.height() - f2);
                            i2 = 0;
                        } else {
                            iRound2 = iRound4;
                            i2 = iRound2;
                        }
                        eVar.f2920c = iRound3;
                        eVar.f2921d = iRound4;
                        if (iRound3 != iRound || iRound4 != iRound2) {
                            eVar.f2919b.fling(iRound3, iRound4, i4, i5, i, iRound, i2, iRound2, 0, 0);
                        }
                    }
                    hVar.i.post(hVar.x);
                }
            }
            velocityTracker = this.f2905d;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f2905d = null;
            }
        } else if (action == 2) {
            float fA = a(motionEvent);
            float fB = b(motionEvent);
            float f3 = fA - this.f;
            float f4 = fB - this.g;
            if (!this.f2906e) {
                this.f2906e = Math.sqrt((double) ((f4 * f4) + (f3 * f3))) >= ((double) this.h);
            }
            if (this.f2906e) {
                h hVar2 = (h) this.j;
                if (!hVar2.k.c()) {
                    hVar2.n.postTranslate(f3, f4);
                    hVar2.a();
                    ViewParent parent = hVar2.i.getParent();
                    if (hVar2.g && !hVar2.k.c() && !hVar2.h) {
                        int i6 = hVar2.y;
                        if ((i6 == 2 || ((i6 == 0 && f3 >= 1.0f) || (i6 == 1 && f3 <= -1.0f))) && parent != null) {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                    } else if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
                this.f = fA;
                this.g = fB;
                VelocityTracker velocityTracker2 = this.f2905d;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f2902a = -1;
            velocityTracker = this.f2905d;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f2905d = null;
            }
        } else if (action == 6) {
            int action2 = (motionEvent.getAction() & 65280) >> 8;
            if (motionEvent.getPointerId(action2) == this.f2902a) {
                int i7 = action2 == 0 ? 1 : 0;
                this.f2902a = motionEvent.getPointerId(i7);
                this.f = motionEvent.getX(i7);
                this.g = motionEvent.getY(i7);
            }
        }
        int i8 = this.f2902a;
        this.f2903b = motionEvent.findPointerIndex(i8 != -1 ? i8 : 0);
        return true;
    }
}
