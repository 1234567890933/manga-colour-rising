package c.b.a.l.w.e;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import c.b.a.l.o;
import c.b.a.l.q;
import c.b.a.l.u.w;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d implements q<Uri, Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2760a;

    public d(Context context) {
        this.f2760a = context.getApplicationContext();
    }

    @Override // c.b.a.l.q
    public /* bridge */ /* synthetic */ w<Drawable> a(Uri uri, int i, int i2, o oVar) {
        return c(uri);
    }

    @Override // c.b.a.l.q
    public boolean b(Uri uri, o oVar) {
        return uri.getScheme().equals("android.resource");
    }

    public w c(Uri uri) {
        Context contextCreatePackageContext;
        int identifier;
        String authority = uri.getAuthority();
        if (authority.equals(this.f2760a.getPackageName())) {
            contextCreatePackageContext = this.f2760a;
        } else {
            try {
                contextCreatePackageContext = this.f2760a.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e2) {
                if (!authority.contains(this.f2760a.getPackageName())) {
                    throw new IllegalArgumentException(c.a.a.a.a.s("Failed to obtain context or unrecognized Uri format for: ", uri), e2);
                }
                contextCreatePackageContext = this.f2760a;
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            identifier = contextCreatePackageContext.getResources().getIdentifier(str2, str, authority2);
            if (identifier == 0) {
                identifier = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (identifier == 0) {
                throw new IllegalArgumentException(c.a.a.a.a.s("Failed to find resource id for: ", uri));
            }
        } else {
            if (pathSegments.size() != 1) {
                throw new IllegalArgumentException(c.a.a.a.a.s("Unrecognized Uri format: ", uri));
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e3) {
                throw new IllegalArgumentException(c.a.a.a.a.s("Unrecognized Uri format: ", uri), e3);
            }
        }
        Drawable drawableA = a.a(this.f2760a, contextCreatePackageContext, identifier, null);
        if (drawableA != null) {
            return new c(drawableA);
        }
        return null;
    }
}
