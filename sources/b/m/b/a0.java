package b.m.b;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class a0 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0 f1648b;

    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i0 f1649b;

        public a(i0 i0Var) {
            this.f1649b = i0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            i0 i0Var = this.f1649b;
            m mVar = i0Var.f1723c;
            i0Var.k();
            y0.f((ViewGroup) mVar.F.getParent(), a0.this.f1648b).e();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public a0(c0 c0Var) {
        this.f1648b = c0Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        i0 i0VarH;
        StringBuilder sb;
        String str2;
        if (w.class.getName().equals(str)) {
            return new w(context, attributeSet, this.f1648b);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.m.a.f1646a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue != null) {
            ClassLoader classLoader = context.getClassLoader();
            b.f.h<ClassLoader, b.f.h<String, Class<?>>> hVar = y.f1832a;
            try {
                zIsAssignableFrom = m.class.isAssignableFrom(y.b(classLoader, attributeValue));
            } catch (ClassNotFoundException unused) {
                zIsAssignableFrom = false;
            }
            if (zIsAssignableFrom) {
                int id = view != null ? view.getId() : 0;
                if (id == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                m mVarH = resourceId != -1 ? this.f1648b.H(resourceId) : null;
                if (mVarH == null && string != null) {
                    mVarH = this.f1648b.I(string);
                }
                if (mVarH == null && id != -1) {
                    mVarH = this.f1648b.H(id);
                }
                if (mVarH == null) {
                    mVarH = this.f1648b.K().a(context.getClassLoader(), attributeValue);
                    mVarH.n = true;
                    mVarH.w = resourceId != 0 ? resourceId : id;
                    mVarH.x = id;
                    mVarH.y = string;
                    mVarH.o = true;
                    c0 c0Var = this.f1648b;
                    mVarH.s = c0Var;
                    z<?> zVar = c0Var.q;
                    mVarH.t = zVar;
                    Context context2 = zVar.f1857c;
                    mVarH.W(attributeSet, mVarH.f1752c);
                    i0VarH = this.f1648b.a(mVarH);
                    if (c0.N(2)) {
                        sb = new StringBuilder();
                        sb.append("Fragment ");
                        sb.append(mVarH);
                        str2 = " has been inflated via the <fragment> tag: id=0x";
                        sb.append(str2);
                        sb.append(Integer.toHexString(resourceId));
                        Log.v("FragmentManager", sb.toString());
                    }
                } else {
                    if (mVarH.o) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    mVarH.o = true;
                    c0 c0Var2 = this.f1648b;
                    mVarH.s = c0Var2;
                    z<?> zVar2 = c0Var2.q;
                    mVarH.t = zVar2;
                    Context context3 = zVar2.f1857c;
                    mVarH.W(attributeSet, mVarH.f1752c);
                    i0VarH = this.f1648b.h(mVarH);
                    if (c0.N(2)) {
                        sb = new StringBuilder();
                        sb.append("Retained Fragment ");
                        sb.append(mVarH);
                        str2 = " has been re-attached via the <fragment> tag: id=0x";
                        sb.append(str2);
                        sb.append(Integer.toHexString(resourceId));
                        Log.v("FragmentManager", sb.toString());
                    }
                }
                mVarH.E = (ViewGroup) view;
                i0VarH.k();
                i0VarH.j();
                View view2 = mVarH.F;
                if (view2 == null) {
                    throw new IllegalStateException(c.a.a.a.a.e("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (mVarH.F.getTag() == null) {
                    mVarH.F.setTag(string);
                }
                mVarH.F.addOnAttachStateChangeListener(new a(i0VarH));
                return mVarH.F;
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
