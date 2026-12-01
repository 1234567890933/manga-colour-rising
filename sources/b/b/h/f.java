package b.b.h;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import b.b.h.i.i;
import b.b.h.i.j;
import b.b.i.a1;
import b.b.i.g0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class f extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class<?>[] f817e;
    public static final Class<?>[] f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f821d;

    public static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Class<?>[] f822c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Method f824b;

        public a(Object obj, String str) {
            this.f823a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f824b = cls.getMethod(str, f822c);
            } catch (Exception e2) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f824b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f824b.invoke(this.f823a, menuItem)).booleanValue();
                }
                this.f824b.invoke(this.f823a, menuItem);
                return true;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public class b {
        public b.i.j.b A;
        public CharSequence B;
        public CharSequence C;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Menu f825a;
        public boolean h;
        public int i;
        public int j;
        public CharSequence k;
        public CharSequence l;
        public int m;
        public char n;
        public int o;
        public char p;
        public int q;
        public int r;
        public boolean s;
        public boolean t;
        public boolean u;
        public int v;
        public int w;
        public String x;
        public String y;
        public String z;
        public ColorStateList D = null;
        public PorterDuff.Mode E = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f826b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f827c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f828d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f829e = 0;
        public boolean f = true;
        public boolean g = true;

        public b(Menu menu) {
            this.f825a = menu;
        }

        public SubMenu a() {
            this.h = true;
            SubMenu subMenuAddSubMenu = this.f825a.addSubMenu(this.f826b, this.i, this.j, this.k);
            c(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public final <T> T b(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, f.this.f820c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e2) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
                return null;
            }
        }

        public final void c(MenuItem menuItem) {
            int i = Build.VERSION.SDK_INT;
            boolean z = false;
            menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
            int i2 = this.v;
            if (i2 >= 0) {
                menuItem.setShowAsAction(i2);
            }
            if (this.z != null) {
                if (f.this.f820c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                f fVar = f.this;
                if (fVar.f821d == null) {
                    fVar.f821d = fVar.a(fVar.f820c);
                }
                menuItem.setOnMenuItemClickListener(new a(fVar.f821d, this.z));
            }
            if (this.r >= 2) {
                if (menuItem instanceof i) {
                    ((i) menuItem).k(true);
                } else if (menuItem instanceof j) {
                    j jVar = (j) menuItem;
                    try {
                        if (jVar.f889e == null) {
                            jVar.f889e = jVar.f888d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        jVar.f889e.invoke(jVar.f888d, Boolean.TRUE);
                    } catch (Exception e2) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                    }
                }
            }
            String str = this.x;
            if (str != null) {
                menuItem.setActionView((View) b(str, f.f817e, f.this.f818a));
                z = true;
            }
            int i3 = this.w;
            if (i3 > 0) {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i3);
                }
            }
            b.i.j.b bVar = this.A;
            if (bVar != null) {
                if (menuItem instanceof b.i.e.a.b) {
                    ((b.i.e.a.b) menuItem).a(bVar);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.B;
            boolean z2 = menuItem instanceof b.i.e.a.b;
            if (z2) {
                ((b.i.e.a.b) menuItem).setContentDescription(charSequence);
            } else if (i >= 26) {
                menuItem.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = this.C;
            if (z2) {
                ((b.i.e.a.b) menuItem).setTooltipText(charSequence2);
            } else if (i >= 26) {
                menuItem.setTooltipText(charSequence2);
            }
            char c2 = this.n;
            int i4 = this.o;
            if (z2) {
                ((b.i.e.a.b) menuItem).setAlphabeticShortcut(c2, i4);
            } else if (i >= 26) {
                menuItem.setAlphabeticShortcut(c2, i4);
            }
            char c3 = this.p;
            int i5 = this.q;
            if (z2) {
                ((b.i.e.a.b) menuItem).setNumericShortcut(c3, i5);
            } else if (i >= 26) {
                menuItem.setNumericShortcut(c3, i5);
            }
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                if (z2) {
                    ((b.i.e.a.b) menuItem).setIconTintMode(mode);
                } else if (i >= 26) {
                    menuItem.setIconTintMode(mode);
                }
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                if (z2) {
                    ((b.i.e.a.b) menuItem).setIconTintList(colorStateList);
                } else if (i >= 26) {
                    menuItem.setIconTintList(colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f817e = clsArr;
        f = clsArr;
    }

    public f(Context context) {
        super(context);
        this.f820c = context;
        Object[] objArr = {context};
        this.f818a = objArr;
        this.f819b = objArr;
    }

    public final Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e4 A[PHI: r9
      0x00e4: PHI (r9v2 boolean) = 
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v4 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
     binds: [B:40:0x00a4, B:80:0x0209, B:44:0x00b3, B:17:0x0045, B:38:0x00a0, B:39:0x00a2, B:30:0x0078, B:36:0x0088, B:35:0x0084, B:26:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b.i.j.b bVar;
        ColorStateList colorStateListC;
        b bVar2 = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException(c.a.a.a.a.d("Expecting menu, got ", name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        str = null;
                        z2 = false;
                    } else if (name2.equals("group")) {
                        bVar2.f826b = 0;
                        bVar2.f827c = 0;
                        bVar2.f828d = 0;
                        bVar2.f829e = 0;
                        bVar2.f = true;
                        bVar2.g = true;
                    } else if (name2.equals("item")) {
                        if (!bVar2.h) {
                            b.i.j.b bVar3 = bVar2.A;
                            if (bVar3 == null || !bVar3.a()) {
                                bVar2.h = true;
                                bVar2.c(bVar2.f825a.add(bVar2.f826b, bVar2.i, bVar2.j, bVar2.k));
                            } else {
                                bVar2.a();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    TypedArray typedArrayObtainStyledAttributes = f.this.f820c.obtainStyledAttributes(attributeSet, b.b.b.o);
                    bVar2.f826b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                    bVar2.f827c = typedArrayObtainStyledAttributes.getInt(3, 0);
                    bVar2.f828d = typedArrayObtainStyledAttributes.getInt(4, 0);
                    bVar2.f829e = typedArrayObtainStyledAttributes.getInt(5, 0);
                    bVar2.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                    bVar2.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    a1 a1VarQ = a1.q(f.this.f820c, attributeSet, b.b.b.p);
                    bVar2.i = a1VarQ.m(2, 0);
                    bVar2.j = (a1VarQ.j(5, bVar2.f827c) & (-65536)) | (a1VarQ.j(6, bVar2.f828d) & 65535);
                    bVar2.k = a1VarQ.o(7);
                    bVar2.l = a1VarQ.o(8);
                    bVar2.m = a1VarQ.m(0, 0);
                    String strN = a1VarQ.n(9);
                    bVar2.n = strN == null ? (char) 0 : strN.charAt(0);
                    bVar2.o = a1VarQ.j(16, 4096);
                    String strN2 = a1VarQ.n(10);
                    bVar2.p = strN2 == null ? (char) 0 : strN2.charAt(0);
                    bVar2.q = a1VarQ.j(20, 4096);
                    bVar2.r = a1VarQ.p(11) ? a1VarQ.a(11, false) : bVar2.f829e;
                    bVar2.s = a1VarQ.a(3, false);
                    bVar2.t = a1VarQ.a(4, bVar2.f);
                    bVar2.u = a1VarQ.a(1, bVar2.g);
                    bVar2.v = a1VarQ.j(21, -1);
                    bVar2.z = a1VarQ.n(12);
                    bVar2.w = a1VarQ.m(13, 0);
                    bVar2.x = a1VarQ.n(15);
                    String strN3 = a1VarQ.n(14);
                    bVar2.y = strN3;
                    boolean z3 = strN3 != null;
                    if (z3 && bVar2.w == 0 && bVar2.x == null) {
                        bVar = (b.i.j.b) bVar2.b(strN3, f, f.this.f819b);
                    } else {
                        if (z3) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        bVar = null;
                    }
                    bVar2.A = bVar;
                    bVar2.B = a1VarQ.o(17);
                    bVar2.C = a1VarQ.o(22);
                    if (a1VarQ.p(19)) {
                        bVar2.E = g0.c(a1VarQ.j(19, -1), bVar2.E);
                        colorStateListC = null;
                    } else {
                        colorStateListC = null;
                        bVar2.E = null;
                    }
                    if (a1VarQ.p(18)) {
                        colorStateListC = a1VarQ.c(18);
                    }
                    bVar2.D = colorStateListC;
                    a1VarQ.f923b.recycle();
                    bVar2.h = false;
                } else if (name3.equals("menu")) {
                    b(xmlPullParser, attributeSet, bVar2.a());
                } else {
                    str = name3;
                    z2 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof b.i.e.a.a)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f820c.getResources().getLayout(i);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (XmlPullParserException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (IOException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
