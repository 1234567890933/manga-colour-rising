package b.b.h;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class c extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f808e;

    public c() {
        super(null);
    }

    public c(Context context, int i) {
        super(context);
        this.f804a = i;
    }

    public c(Context context, Resources.Theme theme) {
        super(context);
        this.f805b = theme;
    }

    public void a(Configuration configuration) {
        if (this.f808e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f807d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f807d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f805b == null) {
            this.f805b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f805b.setTo(theme);
            }
        }
        this.f805b.applyStyle(this.f804a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f808e == null) {
            Configuration configuration = this.f807d;
            this.f808e = configuration == null ? super.getResources() : createConfigurationContext(configuration).getResources();
        }
        return this.f808e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f806c == null) {
            this.f806c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f806c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f805b;
        if (theme != null) {
            return theme;
        }
        if (this.f804a == 0) {
            this.f804a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f805b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f804a != i) {
            this.f804a = i;
            b();
        }
    }
}
