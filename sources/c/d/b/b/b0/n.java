package c.d.b.b.b0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextInputLayout f9945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f9946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f9948e;
    public Animator f;
    public final float g;
    public int h;
    public int i;
    public CharSequence j;
    public boolean k;
    public TextView l;
    public CharSequence m;
    public int n;
    public ColorStateList o;
    public CharSequence p;
    public boolean q;
    public TextView r;
    public int s;
    public ColorStateList t;
    public Typeface u;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f9949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f9950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f9951c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ TextView f9952d;

        public a(int i, TextView textView, int i2, TextView textView2) {
            this.f9949a = i;
            this.f9950b = textView;
            this.f9951c = i2;
            this.f9952d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TextView textView;
            n nVar = n.this;
            nVar.h = this.f9949a;
            nVar.f = null;
            TextView textView2 = this.f9950b;
            if (textView2 != null) {
                textView2.setVisibility(4);
                if (this.f9951c == 1 && (textView = n.this.l) != null) {
                    textView.setText((CharSequence) null);
                }
            }
            TextView textView3 = this.f9952d;
            if (textView3 != null) {
                textView3.setTranslationY(0.0f);
                this.f9952d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f9952d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public n(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f9944a = context;
        this.f9945b = textInputLayout;
        this.g = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
    }

    public void a(TextView textView, int i) {
        if (this.f9946c == null && this.f9948e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f9944a);
            this.f9946c = linearLayout;
            linearLayout.setOrientation(0);
            this.f9945b.addView(this.f9946c, -1, -2);
            this.f9948e = new FrameLayout(this.f9944a);
            this.f9946c.addView(this.f9948e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f9945b.getEditText() != null) {
                b();
            }
        }
        if (i == 0 || i == 1) {
            this.f9948e.setVisibility(0);
            this.f9948e.addView(textView);
        } else {
            this.f9946c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f9946c.setVisibility(0);
        this.f9947d++;
    }

    public void b() {
        if ((this.f9946c == null || this.f9945b.getEditText() == null) ? false : true) {
            EditText editText = this.f9945b.getEditText();
            boolean zP = c.d.b.b.a.p(this.f9944a);
            LinearLayout linearLayout = this.f9946c;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            linearLayout.setPaddingRelative(h(zP, R.dimen.material_helper_text_font_1_3_padding_horizontal, editText.getPaddingStart()), h(zP, R.dimen.material_helper_text_font_1_3_padding_top, this.f9944a.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top)), h(zP, R.dimen.material_helper_text_font_1_3_padding_horizontal, editText.getPaddingEnd()), 0);
        }
    }

    public void c() {
        Animator animator = this.f;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void d(List<Animator> list, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView == null || !z) {
            return;
        }
        if (i == i3 || i == i2) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, i3 == i ? 1.0f : 0.0f);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(c.d.b.b.c.a.f9964a);
            list.add(objectAnimatorOfFloat);
            if (i3 == i) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.g, 0.0f);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(c.d.b.b.c.a.f9967d);
                list.add(objectAnimatorOfFloat2);
            }
        }
    }

    public boolean e() {
        return (this.i != 1 || this.l == null || TextUtils.isEmpty(this.j)) ? false : true;
    }

    public final TextView f(int i) {
        if (i == 1) {
            return this.l;
        }
        if (i != 2) {
            return null;
        }
        return this.r;
    }

    public int g() {
        TextView textView = this.l;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public final int h(boolean z, int i, int i2) {
        return z ? this.f9944a.getResources().getDimensionPixelSize(i) : i2;
    }

    public void i() {
        this.j = null;
        c();
        if (this.h == 1) {
            this.i = (!this.q || TextUtils.isEmpty(this.p)) ? 0 : 2;
        }
        l(this.h, this.i, k(this.l, null));
    }

    public void j(TextView textView, int i) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f9946c;
        if (linearLayout == null) {
            return;
        }
        if (!(i == 0 || i == 1) || (frameLayout = this.f9948e) == null) {
            linearLayout.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i2 = this.f9947d - 1;
        this.f9947d = i2;
        LinearLayout linearLayout2 = this.f9946c;
        if (i2 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean k(TextView textView, CharSequence charSequence) {
        TextInputLayout textInputLayout = this.f9945b;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        return textInputLayout.isLaidOut() && this.f9945b.isEnabled() && !(this.i == this.h && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    public final void l(int i, int i2, boolean z) {
        TextView textViewF;
        TextView textViewF2;
        if (i == i2) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.q, this.r, 2, i, i2);
            d(arrayList, this.k, this.l, 1, i, i2);
            c.d.b.b.a.v(animatorSet, arrayList);
            animatorSet.addListener(new a(i2, f(i), i, f(i2)));
            animatorSet.start();
        } else if (i != i2) {
            if (i2 != 0 && (textViewF2 = f(i2)) != null) {
                textViewF2.setVisibility(0);
                textViewF2.setAlpha(1.0f);
            }
            if (i != 0 && (textViewF = f(i)) != null) {
                textViewF.setVisibility(4);
                if (i == 1) {
                    textViewF.setText((CharSequence) null);
                }
            }
            this.h = i2;
        }
        this.f9945b.w();
        this.f9945b.y(z, false);
        this.f9945b.F();
    }
}
