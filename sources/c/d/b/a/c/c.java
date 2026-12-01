package c.d.b.a.c;

import android.content.Context;
import android.os.IBinder;
import androidx.annotation.RecentlyNonNull;
import c.d.b.a.b.f;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f3378b;

    public static class a extends Exception {
        public a(@RecentlyNonNull String str) {
            super(str);
        }

        public a(@RecentlyNonNull String str, @RecentlyNonNull Throwable th) {
            super(str, th);
        }
    }

    public c(@RecentlyNonNull String str) {
        this.f3377a = str;
    }

    @RecentlyNonNull
    public abstract T a(@RecentlyNonNull IBinder iBinder);

    @RecentlyNonNull
    public final T b(@RecentlyNonNull Context context) throws a {
        if (this.f3378b == null) {
            Objects.requireNonNull(context, "null reference");
            Context contextA = f.a(context);
            if (contextA == null) {
                throw new a("Could not get remote context.");
            }
            try {
                this.f3378b = a((IBinder) contextA.getClassLoader().loadClass(this.f3377a).newInstance());
            } catch (ClassNotFoundException e2) {
                throw new a("Could not load creator class.", e2);
            } catch (IllegalAccessException e3) {
                throw new a("Could not access creator.", e3);
            } catch (InstantiationException e4) {
                throw new a("Could not instantiate creator.", e4);
            }
        }
        return this.f3378b;
    }
}
