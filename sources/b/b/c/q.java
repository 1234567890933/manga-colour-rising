package b.b.c;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.View;
import b.b.i.b0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?>[] f747b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f748c = {R.attr.onClick};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f749d = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b.f.h<String, Constructor<? extends View>> f750e = new b.f.h<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f751a = new Object[2];

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Method f754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Context f755e;

        public a(View view, String str) {
            this.f752b = view;
            this.f753c = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String string;
            Method method;
            if (this.f754d != null) {
                break;
            }
            Context context = this.f752b.getContext();
            while (true) {
                if (context == null) {
                    int id = this.f752b.getId();
                    if (id == -1) {
                        string = "";
                    } else {
                        StringBuilder sbJ = c.a.a.a.a.j(" with id '");
                        sbJ.append(this.f752b.getContext().getResources().getResourceEntryName(id));
                        sbJ.append("'");
                        string = sbJ.toString();
                    }
                    StringBuilder sbJ2 = c.a.a.a.a.j("Could not find method ");
                    sbJ2.append(this.f753c);
                    sbJ2.append("(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    sbJ2.append(this.f752b.getClass());
                    sbJ2.append(string);
                    throw new IllegalStateException(sbJ2.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f753c, View.class)) != null) {
                        this.f754d = method;
                        this.f755e = context;
                        break;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            try {
                this.f754d.invoke(this.f755e, view);
            } catch (IllegalAccessException e2) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e2);
            } catch (InvocationTargetException e3) {
                throw new IllegalStateException("Could not execute method for android:onClick", e3);
            }
        }
    }

    public b.b.i.d a(Context context, AttributeSet attributeSet) {
        return new b.b.i.d(context, attributeSet);
    }

    public b.b.i.f b(Context context, AttributeSet attributeSet) {
        return new b.b.i.f(context, attributeSet);
    }

    public b.b.i.g c(Context context, AttributeSet attributeSet) {
        return new b.b.i.g(context, attributeSet);
    }

    public b.b.i.r d(Context context, AttributeSet attributeSet) {
        return new b.b.i.r(context, attributeSet, tech.maryandrew.mangacolorizer.R.attr.radioButtonStyle);
    }

    public b0 e(Context context, AttributeSet attributeSet) {
        return new b0(context, attributeSet);
    }

    public View f() {
        return null;
    }

    public final View g(Context context, String str, String str2) {
        String str3;
        b.f.h<String, Constructor<? extends View>> hVar = f750e;
        Constructor<? extends View> orDefault = hVar.getOrDefault(str, null);
        if (orDefault == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            orDefault = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f747b);
            hVar.put(str, orDefault);
        }
        orDefault.setAccessible(true);
        return orDefault.newInstance(this.f751a);
    }

    public final void h(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }
}
