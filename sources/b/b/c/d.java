package b.b.c;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.core.widget.NestedScrollView;
import b.b.i.k0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class d extends o implements DialogInterface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AlertController f711d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AlertController.b f712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f713b;

        public a(Context context) {
            int iC = d.c(context, 0);
            this.f712a = new AlertController.b(new ContextThemeWrapper(context, d.c(context, iC)));
            this.f713b = iC;
        }

        public d a() {
            d dVar = new d(this.f712a.f31a, this.f713b);
            AlertController.b bVar = this.f712a;
            AlertController alertController = dVar.f711d;
            View view = bVar.f;
            if (view != null) {
                alertController.G = view;
            } else {
                CharSequence charSequence = bVar.f35e;
                if (charSequence != null) {
                    alertController.f27e = charSequence;
                    TextView textView = alertController.E;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.f34d;
                if (drawable != null) {
                    alertController.C = drawable;
                    alertController.B = 0;
                    ImageView imageView = alertController.D;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.D.setImageDrawable(drawable);
                    }
                }
                int i = bVar.f33c;
                if (i != 0) {
                    alertController.f(i);
                }
            }
            CharSequence charSequence2 = bVar.g;
            if (charSequence2 != null) {
                alertController.f = charSequence2;
                TextView textView2 = alertController.F;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = bVar.h;
            if (charSequence3 != null) {
                alertController.e(-1, charSequence3, bVar.i, null, null);
            }
            CharSequence charSequence4 = bVar.j;
            if (charSequence4 != null) {
                alertController.e(-2, charSequence4, bVar.k, null, null);
            }
            if (bVar.n != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.f32b.inflate(alertController.L, (ViewGroup) null);
                int i2 = bVar.q ? alertController.N : alertController.O;
                ListAdapter dVar2 = bVar.n;
                if (dVar2 == null) {
                    dVar2 = new AlertController.d(bVar.f31a, i2, R.id.text1, null);
                }
                alertController.H = dVar2;
                alertController.I = bVar.r;
                if (bVar.o != null) {
                    recycleListView.setOnItemClickListener(new c(bVar, alertController));
                }
                if (bVar.q) {
                    recycleListView.setChoiceMode(1);
                }
                alertController.g = recycleListView;
            }
            View view2 = bVar.p;
            if (view2 != null) {
                alertController.h = view2;
                alertController.i = 0;
                alertController.n = false;
            }
            dVar.setCancelable(this.f712a.l);
            if (this.f712a.l) {
                dVar.setCanceledOnTouchOutside(true);
            }
            Objects.requireNonNull(this.f712a);
            dVar.setOnCancelListener(null);
            Objects.requireNonNull(this.f712a);
            dVar.setOnDismissListener(null);
            DialogInterface.OnKeyListener onKeyListener = this.f712a.m;
            if (onKeyListener != null) {
                dVar.setOnKeyListener(onKeyListener);
            }
            return dVar;
        }

        public a b(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f712a;
            bVar.j = bVar.f31a.getText(i);
            this.f712a.k = onClickListener;
            return this;
        }

        public a c(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f712a;
            bVar.h = bVar.f31a.getText(i);
            this.f712a.i = onClickListener;
            return this;
        }

        public a d(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f712a;
            bVar.h = charSequence;
            bVar.i = onClickListener;
            return this;
        }

        public a e(int i) {
            AlertController.b bVar = this.f712a;
            bVar.f35e = bVar.f31a.getText(i);
            return this;
        }

        public d f() {
            d dVarA = a();
            dVarA.show();
            return dVarA;
        }
    }

    public d(Context context, int i) {
        super(context, c(context, i));
        this.f711d = new AlertController(getContext(), this, getWindow());
    }

    public static int c(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // b.b.c.o, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        View view;
        ListAdapter listAdapter;
        View viewFindViewById;
        Button button;
        super.onCreate(bundle);
        AlertController alertController = this.f711d;
        int i2 = alertController.K;
        alertController.f24b.setContentView(alertController.J);
        View viewFindViewById2 = alertController.f25c.findViewById(tech.maryandrew.mangacolorizer.R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(tech.maryandrew.mangacolorizer.R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(tech.maryandrew.mangacolorizer.R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(tech.maryandrew.mangacolorizer.R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(tech.maryandrew.mangacolorizer.R.id.customPanel);
        View viewInflate = alertController.h;
        if (viewInflate == null) {
            viewInflate = alertController.i != 0 ? LayoutInflater.from(alertController.f23a).inflate(alertController.i, viewGroup, false) : null;
        }
        boolean z = viewInflate != null;
        if (!z || !AlertController.a(viewInflate)) {
            alertController.f25c.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) alertController.f25c.findViewById(tech.maryandrew.mangacolorizer.R.id.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.n) {
                frameLayout.setPadding(alertController.j, alertController.k, alertController.l, alertController.m);
            }
            if (alertController.g != null) {
                ((LinearLayout.LayoutParams) ((k0.a) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(tech.maryandrew.mangacolorizer.R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(tech.maryandrew.mangacolorizer.R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(tech.maryandrew.mangacolorizer.R.id.buttonPanel);
        ViewGroup viewGroupD = alertController.d(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupD2 = alertController.d(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupD3 = alertController.d(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) alertController.f25c.findViewById(tech.maryandrew.mangacolorizer.R.id.scrollView);
        alertController.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        alertController.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupD2.findViewById(R.id.message);
        alertController.F = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.A.removeView(alertController.F);
                if (alertController.g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.A.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(alertController.A);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(alertController.g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupD2.setVisibility(8);
                }
            }
        }
        Button button2 = (Button) viewGroupD3.findViewById(R.id.button1);
        alertController.o = button2;
        button2.setOnClickListener(alertController.R);
        if (TextUtils.isEmpty(alertController.p) && alertController.r == null) {
            alertController.o.setVisibility(8);
            i = 0;
        } else {
            alertController.o.setText(alertController.p);
            Drawable drawable = alertController.r;
            if (drawable != null) {
                int i3 = alertController.f26d;
                drawable.setBounds(0, 0, i3, i3);
                alertController.o.setCompoundDrawables(alertController.r, null, null, null);
            }
            alertController.o.setVisibility(0);
            i = 1;
        }
        Button button3 = (Button) viewGroupD3.findViewById(R.id.button2);
        alertController.s = button3;
        button3.setOnClickListener(alertController.R);
        if (TextUtils.isEmpty(alertController.t) && alertController.v == null) {
            alertController.s.setVisibility(8);
        } else {
            alertController.s.setText(alertController.t);
            Drawable drawable2 = alertController.v;
            if (drawable2 != null) {
                int i4 = alertController.f26d;
                drawable2.setBounds(0, 0, i4, i4);
                alertController.s.setCompoundDrawables(alertController.v, null, null, null);
            }
            alertController.s.setVisibility(0);
            i |= 2;
        }
        Button button4 = (Button) viewGroupD3.findViewById(R.id.button3);
        alertController.w = button4;
        button4.setOnClickListener(alertController.R);
        if (TextUtils.isEmpty(alertController.x) && alertController.z == null) {
            alertController.w.setVisibility(8);
            view = null;
        } else {
            alertController.w.setText(alertController.x);
            Drawable drawable3 = alertController.z;
            if (drawable3 != null) {
                int i5 = alertController.f26d;
                drawable3.setBounds(0, 0, i5, i5);
                view = null;
                alertController.w.setCompoundDrawables(alertController.z, null, null, null);
            } else {
                view = null;
            }
            alertController.w.setVisibility(0);
            i |= 4;
        }
        Context context = alertController.f23a;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                button = alertController.o;
            } else if (i == 2) {
                button = alertController.s;
            } else if (i == 4) {
                button = alertController.w;
            }
            alertController.b(button);
        }
        if (!(i != 0)) {
            viewGroupD3.setVisibility(8);
        }
        if (alertController.G != null) {
            viewGroupD.addView(alertController.G, 0, new ViewGroup.LayoutParams(-1, -2));
            alertController.f25c.findViewById(tech.maryandrew.mangacolorizer.R.id.title_template).setVisibility(8);
        } else {
            alertController.D = (ImageView) alertController.f25c.findViewById(R.id.icon);
            if ((!TextUtils.isEmpty(alertController.f27e)) && alertController.P) {
                TextView textView2 = (TextView) alertController.f25c.findViewById(tech.maryandrew.mangacolorizer.R.id.alertTitle);
                alertController.E = textView2;
                textView2.setText(alertController.f27e);
                int i6 = alertController.B;
                if (i6 != 0) {
                    alertController.D.setImageResource(i6);
                } else {
                    Drawable drawable4 = alertController.C;
                    if (drawable4 != null) {
                        alertController.D.setImageDrawable(drawable4);
                    } else {
                        alertController.E.setPadding(alertController.D.getPaddingLeft(), alertController.D.getPaddingTop(), alertController.D.getPaddingRight(), alertController.D.getPaddingBottom());
                        alertController.D.setVisibility(8);
                    }
                }
            } else {
                alertController.f25c.findViewById(tech.maryandrew.mangacolorizer.R.id.title_template).setVisibility(8);
                alertController.D.setVisibility(8);
                viewGroupD.setVisibility(8);
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i7 = (viewGroupD == null || viewGroupD.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupD3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupD2.findViewById(tech.maryandrew.mangacolorizer.R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i7 != 0) {
            NestedScrollView nestedScrollView2 = alertController.A;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (alertController.f == null && alertController.g == null) ? view : viewGroupD.findViewById(tech.maryandrew.mangacolorizer.R.id.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupD2.findViewById(tech.maryandrew.mangacolorizer.R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        ListView listView = alertController.g;
        if (listView instanceof AlertController.RecycleListView) {
            AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) listView;
            Objects.requireNonNull(recycleListView);
            if (!z3 || i7 == 0) {
                recycleListView.setPadding(recycleListView.getPaddingLeft(), i7 != 0 ? recycleListView.getPaddingTop() : recycleListView.f28b, recycleListView.getPaddingRight(), z3 ? recycleListView.getPaddingBottom() : recycleListView.f29c);
            }
        }
        if (!z2) {
            View view2 = alertController.g;
            if (view2 == null) {
                view2 = alertController.A;
            }
            if (view2 != null) {
                int i8 = z3 ? 2 : 0;
                View viewFindViewById11 = alertController.f25c.findViewById(tech.maryandrew.mangacolorizer.R.id.scrollIndicatorUp);
                View viewFindViewById12 = alertController.f25c.findViewById(tech.maryandrew.mangacolorizer.R.id.scrollIndicatorDown);
                AtomicInteger atomicInteger = b.i.j.p.f1567a;
                view2.setScrollIndicators(i7 | i8, 3);
                if (viewFindViewById11 != null) {
                    viewGroupD2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupD2.removeView(viewFindViewById12);
                }
            }
        }
        ListView listView2 = alertController.g;
        if (listView2 == null || (listAdapter = alertController.H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i9 = alertController.I;
        if (i9 > -1) {
            listView2.setItemChecked(i9, true);
            listView2.setSelection(i9);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f711d.A;
        if (nestedScrollView != null && nestedScrollView.l(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f711d.A;
        if (nestedScrollView != null && nestedScrollView.l(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // b.b.c.o, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f711d;
        alertController.f27e = charSequence;
        TextView textView = alertController.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
