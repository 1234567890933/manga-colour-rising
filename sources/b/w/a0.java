package b.w;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 extends h {
    public static final String[] z = {"android:visibility:visibility", "android:visibility:parent"};
    public int y = 3;

    public static class a extends AnimatorListenerAdapter implements h.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f2127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ViewGroup f2129c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f2130d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2131e;
        public boolean f = false;

        public a(View view, int i, boolean z) {
            this.f2127a = view;
            this.f2128b = i;
            this.f2129c = (ViewGroup) view.getParent();
            this.f2130d = z;
            g(true);
        }

        @Override // b.w.h.d
        public void a(h hVar) {
        }

        @Override // b.w.h.d
        public void b(h hVar) {
        }

        @Override // b.w.h.d
        public void c(h hVar) {
            g(false);
        }

        @Override // b.w.h.d
        public void d(h hVar) {
            g(true);
        }

        @Override // b.w.h.d
        public void e(h hVar) {
            f();
            hVar.v(this);
        }

        public final void f() {
            if (!this.f) {
                s.f2189a.f(this.f2127a, this.f2128b);
                ViewGroup viewGroup = this.f2129c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        public final void g(boolean z) {
            ViewGroup viewGroup;
            if (!this.f2130d || this.f2131e == z || (viewGroup = this.f2129c) == null) {
                return;
            }
            this.f2131e = z;
            r.a(viewGroup, z);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f) {
                return;
            }
            s.f2189a.f(this.f2127a, this.f2128b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f) {
                return;
            }
            s.f2189a.f(this.f2127a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2134c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2135d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f2136e;
        public ViewGroup f;
    }

    public final void H(p pVar) {
        pVar.f2181a.put("android:visibility:visibility", Integer.valueOf(pVar.f2182b.getVisibility()));
        pVar.f2181a.put("android:visibility:parent", pVar.f2182b.getParent());
        int[] iArr = new int[2];
        pVar.f2182b.getLocationOnScreen(iArr);
        pVar.f2181a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        if (r9 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (r0.f2136e == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
    
        if (r0.f2134c == 0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b I(p pVar, p pVar2) {
        b bVar = new b();
        bVar.f2132a = false;
        bVar.f2133b = false;
        if (pVar == null || !pVar.f2181a.containsKey("android:visibility:visibility")) {
            bVar.f2134c = -1;
            bVar.f2136e = null;
        } else {
            bVar.f2134c = ((Integer) pVar.f2181a.get("android:visibility:visibility")).intValue();
            bVar.f2136e = (ViewGroup) pVar.f2181a.get("android:visibility:parent");
        }
        if (pVar2 == null || !pVar2.f2181a.containsKey("android:visibility:visibility")) {
            bVar.f2135d = -1;
            bVar.f = null;
        } else {
            bVar.f2135d = ((Integer) pVar2.f2181a.get("android:visibility:visibility")).intValue();
            bVar.f = (ViewGroup) pVar2.f2181a.get("android:visibility:parent");
        }
        if (pVar != null && pVar2 != null) {
            int i = bVar.f2134c;
            int i2 = bVar.f2135d;
            if (i == i2 && bVar.f2136e == bVar.f) {
                return bVar;
            }
            if (i != i2) {
                if (i == 0) {
                    bVar.f2133b = false;
                    bVar.f2132a = true;
                }
            } else if (bVar.f == null) {
                bVar.f2133b = false;
                bVar.f2132a = true;
            }
        } else if (pVar == null && bVar.f2135d == 0) {
            bVar.f2133b = true;
            bVar.f2132a = true;
        } else if (pVar2 == null) {
        }
        return bVar;
    }

    public abstract Animator J(ViewGroup viewGroup, View view, p pVar, p pVar2);

    @Override // b.w.h
    public void d(p pVar) {
        H(pVar);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x0131  */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Code duplicated, block: B:71:0x013e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0186 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x01da  */
    /* JADX WARN: Code duplicated, block: B:89:0x01dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:94:0x0204  */
    /* JADX WARN: Code duplicated, block: B:96:0x0212  */
    /* JADX WARN: Code duplicated, block: B:99:0x0219  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (I(n(r1, false), q(r1, false)).f2132a != false) goto L29;
     */
    @Override // b.w.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator k(ViewGroup viewGroup, p pVar, p pVar2) {
        boolean z2;
        int i;
        View view;
        int id;
        RectF rectF;
        ImageView imageView;
        boolean z3;
        boolean zIsAttachedToWindow;
        boolean z4;
        ViewGroup viewGroup2;
        int i2;
        int iRound;
        Bitmap bitmapCreateBitmap;
        Animator animator;
        a0 a0Var;
        h.d zVar;
        Float f;
        b bVarI = I(pVar, pVar2);
        if (!bVarI.f2132a || (bVarI.f2136e == null && bVarI.f == null)) {
            return null;
        }
        boolean z5 = true;
        if (bVarI.f2133b) {
            if ((this.y & 1) == 1 && pVar2 != null) {
                if (pVar == null) {
                    View view2 = (View) pVar2.f2182b.getParent();
                }
                View view3 = pVar2.f2182b;
                c cVar = (c) this;
                float fFloatValue = (pVar == null || (f = (Float) pVar.f2181a.get("android:fade:transitionAlpha")) == null) ? 0.0f : f.floatValue();
                return cVar.K(view3, fFloatValue != 1.0f ? fFloatValue : 0.0f, 1.0f);
            }
            return null;
        }
        int i3 = bVarI.f2135d;
        if ((this.y & 2) == 2 && pVar != null) {
            View view4 = pVar.f2182b;
            View view5 = pVar2 != null ? pVar2.f2182b : null;
            View view6 = (View) view4.getTag(R.id.save_overlay_view);
            if (view6 != null) {
                i = i3;
                view5 = null;
            } else {
                if (view5 == null || view5.getParent() == null) {
                    if (view5 != null) {
                        z2 = false;
                        view6 = view5;
                        view5 = null;
                    }
                    if (!z2) {
                        i = i3;
                        view5 = view5;
                        view5 = view5;
                        z5 = false;
                    } else if (view4.getParent() == null) {
                        i = i3;
                        view6 = view4;
                        z5 = false;
                    } else {
                        if (view4.getParent() instanceof View) {
                            view = (View) view4.getParent();
                            if (I(q(view, true), n(view, true)).f2132a) {
                                i = i3;
                                view5 = view5;
                                id = view.getId();
                                if (view.getParent() == null && id != -1) {
                                    viewGroup.findViewById(id);
                                }
                            } else {
                                boolean z6 = o.f2178a;
                                Matrix matrix = new Matrix();
                                matrix.setTranslate(-view.getScrollX(), -view.getScrollY());
                                y yVar = s.f2189a;
                                yVar.g(view4, matrix);
                                yVar.h(viewGroup, matrix);
                                rectF = new RectF(0.0f, 0.0f, view4.getWidth(), view4.getHeight());
                                matrix.mapRect(rectF);
                                int iRound2 = Math.round(rectF.left);
                                int iRound3 = Math.round(rectF.top);
                                int iRound4 = Math.round(rectF.right);
                                int iRound5 = Math.round(rectF.bottom);
                                imageView = new ImageView(view4.getContext());
                                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                if (o.f2178a) {
                                    z3 = !view4.isAttachedToWindow();
                                    if (viewGroup != null) {
                                        zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                                    }
                                    z4 = o.f2179b;
                                    if (z4 || !z3) {
                                        viewGroup2 = null;
                                        i2 = 0;
                                    } else {
                                        if (zIsAttachedToWindow) {
                                            ViewGroup viewGroup3 = (ViewGroup) view4.getParent();
                                            int iIndexOfChild = viewGroup3.indexOfChild(view4);
                                            viewGroup.getOverlay().add(view4);
                                            viewGroup2 = viewGroup3;
                                            i2 = iIndexOfChild;
                                        } else {
                                            i = i3;
                                            view5 = view5;
                                            bitmapCreateBitmap = null;
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                        imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                        view6 = imageView;
                                    }
                                    i = i3;
                                    iRound = Math.round(rectF.width());
                                    int iRound6 = Math.round(rectF.height());
                                    if (iRound > 0 || iRound6 <= 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound6));
                                        int iRound7 = Math.round(iRound * fMin);
                                        int iRound8 = Math.round(iRound6 * fMin);
                                        matrix.postTranslate(-rectF.left, -rectF.top);
                                        matrix.postScale(fMin, fMin);
                                        if (o.f2180c) {
                                            Picture picture = new Picture();
                                            Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                                            canvasBeginRecording.concat(matrix);
                                            view4.draw(canvasBeginRecording);
                                            picture.endRecording();
                                            bitmapCreateBitmap = Bitmap.createBitmap(picture);
                                        } else {
                                            bitmapCreateBitmap = Bitmap.createBitmap(iRound7, iRound8, Bitmap.Config.ARGB_8888);
                                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                                            canvas.concat(matrix);
                                            view4.draw(canvas);
                                        }
                                    }
                                    if (z4 && z3) {
                                        viewGroup.getOverlay().remove(view4);
                                        viewGroup2.addView(view4, i2);
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                    imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                    view6 = imageView;
                                } else {
                                    z3 = false;
                                }
                                zIsAttachedToWindow = false;
                                z4 = o.f2179b;
                                if (z4) {
                                    viewGroup2 = null;
                                    i2 = 0;
                                    i = i3;
                                    iRound = Math.round(rectF.width());
                                    int iRound9 = Math.round(rectF.height());
                                    if (iRound > 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        bitmapCreateBitmap = null;
                                    }
                                    if (z4) {
                                        viewGroup.getOverlay().remove(view4);
                                        viewGroup2.addView(view4, i2);
                                    }
                                } else {
                                    viewGroup2 = null;
                                    i2 = 0;
                                    i = i3;
                                    iRound = Math.round(rectF.width());
                                    int iRound10 = Math.round(rectF.height());
                                    if (iRound > 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        bitmapCreateBitmap = null;
                                    }
                                    if (z4) {
                                        viewGroup.getOverlay().remove(view4);
                                        viewGroup2.addView(view4, i2);
                                    }
                                }
                                if (bitmapCreateBitmap != null) {
                                    imageView.setImageBitmap(bitmapCreateBitmap);
                                }
                                imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                view6 = imageView;
                            }
                        } else {
                            i = i3;
                            view5 = view5;
                        }
                        view5 = view5;
                        z5 = false;
                    }
                } else {
                    if (i3 == 4 || view4 == view5) {
                        z2 = false;
                    }
                    view6 = null;
                    if (!z2) {
                        i = i3;
                        view5 = view5;
                        view5 = view5;
                        z5 = false;
                    } else if (view4.getParent() == null) {
                        i = i3;
                        view6 = view4;
                        z5 = false;
                    } else {
                        if (view4.getParent() instanceof View) {
                            view = (View) view4.getParent();
                            if (I(q(view, true), n(view, true)).f2132a) {
                                boolean z7 = o.f2178a;
                                Matrix matrix2 = new Matrix();
                                matrix2.setTranslate(-view.getScrollX(), -view.getScrollY());
                                y yVar2 = s.f2189a;
                                yVar2.g(view4, matrix2);
                                yVar2.h(viewGroup, matrix2);
                                rectF = new RectF(0.0f, 0.0f, view4.getWidth(), view4.getHeight());
                                matrix2.mapRect(rectF);
                                int iRound11 = Math.round(rectF.left);
                                int iRound12 = Math.round(rectF.top);
                                int iRound13 = Math.round(rectF.right);
                                int iRound14 = Math.round(rectF.bottom);
                                imageView = new ImageView(view4.getContext());
                                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                if (o.f2178a) {
                                    z3 = !view4.isAttachedToWindow();
                                    if (viewGroup != null) {
                                        zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                                    }
                                    z4 = o.f2179b;
                                    if (z4) {
                                        viewGroup2 = null;
                                        i2 = 0;
                                        i = i3;
                                        iRound = Math.round(rectF.width());
                                        int iRound15 = Math.round(rectF.height());
                                        if (iRound > 0) {
                                            bitmapCreateBitmap = null;
                                        } else {
                                            bitmapCreateBitmap = null;
                                        }
                                        if (z4) {
                                            viewGroup.getOverlay().remove(view4);
                                            viewGroup2.addView(view4, i2);
                                        }
                                    } else {
                                        viewGroup2 = null;
                                        i2 = 0;
                                        i = i3;
                                        iRound = Math.round(rectF.width());
                                        int iRound16 = Math.round(rectF.height());
                                        if (iRound > 0) {
                                            bitmapCreateBitmap = null;
                                        } else {
                                            bitmapCreateBitmap = null;
                                        }
                                        if (z4) {
                                            viewGroup.getOverlay().remove(view4);
                                            viewGroup2.addView(view4, i2);
                                        }
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound13 - iRound11, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound14 - iRound12, 1073741824));
                                    imageView.layout(iRound11, iRound12, iRound13, iRound14);
                                    view6 = imageView;
                                } else {
                                    z3 = false;
                                }
                                zIsAttachedToWindow = false;
                                z4 = o.f2179b;
                                if (z4) {
                                    viewGroup2 = null;
                                    i2 = 0;
                                    i = i3;
                                    iRound = Math.round(rectF.width());
                                    int iRound17 = Math.round(rectF.height());
                                    if (iRound > 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        bitmapCreateBitmap = null;
                                    }
                                    if (z4) {
                                        viewGroup.getOverlay().remove(view4);
                                        viewGroup2.addView(view4, i2);
                                    }
                                } else {
                                    viewGroup2 = null;
                                    i2 = 0;
                                    i = i3;
                                    iRound = Math.round(rectF.width());
                                    int iRound18 = Math.round(rectF.height());
                                    if (iRound > 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        bitmapCreateBitmap = null;
                                    }
                                    if (z4) {
                                        viewGroup.getOverlay().remove(view4);
                                        viewGroup2.addView(view4, i2);
                                    }
                                }
                                if (bitmapCreateBitmap != null) {
                                    imageView.setImageBitmap(bitmapCreateBitmap);
                                }
                                imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound13 - iRound11, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound14 - iRound12, 1073741824));
                                imageView.layout(iRound11, iRound12, iRound13, iRound14);
                                view6 = imageView;
                            } else {
                                i = i3;
                                view5 = view5;
                                id = view.getId();
                                if (view.getParent() == null) {
                                    viewGroup.findViewById(id);
                                }
                            }
                        } else {
                            i = i3;
                            view5 = view5;
                        }
                        view5 = view5;
                        z5 = false;
                    }
                }
                z2 = true;
                view5 = null;
                view6 = null;
                if (!z2) {
                    i = i3;
                    view5 = view5;
                    view5 = view5;
                    z5 = false;
                } else if (view4.getParent() == null) {
                    i = i3;
                    view6 = view4;
                    z5 = false;
                } else {
                    if (view4.getParent() instanceof View) {
                        view = (View) view4.getParent();
                        if (I(q(view, true), n(view, true)).f2132a) {
                            boolean z8 = o.f2178a;
                            Matrix matrix3 = new Matrix();
                            matrix3.setTranslate(-view.getScrollX(), -view.getScrollY());
                            y yVar3 = s.f2189a;
                            yVar3.g(view4, matrix3);
                            yVar3.h(viewGroup, matrix3);
                            rectF = new RectF(0.0f, 0.0f, view4.getWidth(), view4.getHeight());
                            matrix3.mapRect(rectF);
                            int iRound19 = Math.round(rectF.left);
                            int iRound110 = Math.round(rectF.top);
                            int iRound111 = Math.round(rectF.right);
                            int iRound112 = Math.round(rectF.bottom);
                            imageView = new ImageView(view4.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            if (o.f2178a) {
                                z3 = !view4.isAttachedToWindow();
                                if (viewGroup != null) {
                                    zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                                }
                                z4 = o.f2179b;
                                if (z4) {
                                    viewGroup2 = null;
                                    i2 = 0;
                                    i = i3;
                                    iRound = Math.round(rectF.width());
                                    int iRound113 = Math.round(rectF.height());
                                    if (iRound > 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        bitmapCreateBitmap = null;
                                    }
                                    if (z4) {
                                        viewGroup.getOverlay().remove(view4);
                                        viewGroup2.addView(view4, i2);
                                    }
                                } else {
                                    viewGroup2 = null;
                                    i2 = 0;
                                    i = i3;
                                    iRound = Math.round(rectF.width());
                                    int iRound114 = Math.round(rectF.height());
                                    if (iRound > 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        bitmapCreateBitmap = null;
                                    }
                                    if (z4) {
                                        viewGroup.getOverlay().remove(view4);
                                        viewGroup2.addView(view4, i2);
                                    }
                                }
                                if (bitmapCreateBitmap != null) {
                                    imageView.setImageBitmap(bitmapCreateBitmap);
                                }
                                imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound111 - iRound19, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound112 - iRound110, 1073741824));
                                imageView.layout(iRound19, iRound110, iRound111, iRound112);
                                view6 = imageView;
                            } else {
                                z3 = false;
                            }
                            zIsAttachedToWindow = false;
                            z4 = o.f2179b;
                            if (z4) {
                                viewGroup2 = null;
                                i2 = 0;
                                i = i3;
                                iRound = Math.round(rectF.width());
                                int iRound115 = Math.round(rectF.height());
                                if (iRound > 0) {
                                    bitmapCreateBitmap = null;
                                } else {
                                    bitmapCreateBitmap = null;
                                }
                                if (z4) {
                                    viewGroup.getOverlay().remove(view4);
                                    viewGroup2.addView(view4, i2);
                                }
                            } else {
                                viewGroup2 = null;
                                i2 = 0;
                                i = i3;
                                iRound = Math.round(rectF.width());
                                int iRound116 = Math.round(rectF.height());
                                if (iRound > 0) {
                                    bitmapCreateBitmap = null;
                                } else {
                                    bitmapCreateBitmap = null;
                                }
                                if (z4) {
                                    viewGroup.getOverlay().remove(view4);
                                    viewGroup2.addView(view4, i2);
                                }
                            }
                            if (bitmapCreateBitmap != null) {
                                imageView.setImageBitmap(bitmapCreateBitmap);
                            }
                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound111 - iRound19, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound112 - iRound110, 1073741824));
                            imageView.layout(iRound19, iRound110, iRound111, iRound112);
                            view6 = imageView;
                        } else {
                            i = i3;
                            view5 = view5;
                            id = view.getId();
                            if (view.getParent() == null) {
                                viewGroup.findViewById(id);
                            }
                        }
                    } else {
                        i = i3;
                        view5 = view5;
                    }
                    view5 = view5;
                    z5 = false;
                }
            }
            if (view6 != null) {
                if (!z5) {
                    int[] iArr = (int[]) pVar.f2181a.get("android:visibility:screenLocation");
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr2);
                    view6.offsetLeftAndRight((i4 - iArr2[0]) - view6.getLeft());
                    view6.offsetTopAndBottom((i5 - iArr2[1]) - view6.getTop());
                    viewGroup.getOverlay().add(view6);
                }
                a0 a0Var2 = this;
                Animator animatorJ = a0Var2.J(viewGroup, view6, pVar, pVar2);
                if (z5) {
                    return animatorJ;
                }
                if (animatorJ == null) {
                    viewGroup.getOverlay().remove(view6);
                    return animatorJ;
                }
                view4.setTag(R.id.save_overlay_view, view6);
                zVar = new z(a0Var2, viewGroup, view6, view4);
                a0Var = a0Var2;
                animator = animatorJ;
            } else {
                a0 a0Var3 = this;
                if (view5 != null) {
                    int visibility = view5.getVisibility();
                    y yVar4 = s.f2189a;
                    yVar4.f(view5, 0);
                    Animator animatorJ2 = a0Var3.J(viewGroup, view5, pVar, pVar2);
                    if (animatorJ2 == null) {
                        yVar4.f(view5, visibility);
                        return animatorJ2;
                    }
                    a aVar = new a(view5, i, true);
                    animatorJ2.addListener(aVar);
                    animatorJ2.addPauseListener(aVar);
                    zVar = aVar;
                    a0Var = a0Var3;
                    animator = animatorJ2;
                }
            }
            a0Var.a(zVar);
            return animator;
        }
        return null;
    }

    @Override // b.w.h
    public String[] p() {
        return z;
    }

    @Override // b.w.h
    public boolean r(p pVar, p pVar2) {
        if (pVar == null && pVar2 == null) {
            return false;
        }
        if (pVar != null && pVar2 != null && pVar2.f2181a.containsKey("android:visibility:visibility") != pVar.f2181a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b bVarI = I(pVar, pVar2);
        if (bVarI.f2132a) {
            return bVarI.f2134c == 0 || bVarI.f2135d == 0;
        }
        return false;
    }
}
