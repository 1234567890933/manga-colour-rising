package c.d.b.a.b.k;

import android.content.Context;
import android.util.Log;
import androidx.annotation.RecentlyNonNull;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static boolean a(@RecentlyNonNull Context context, @RecentlyNonNull Throwable th) {
        try {
            Objects.requireNonNull(context, "null reference");
            Objects.requireNonNull(th, "null reference");
            return false;
        } catch (Exception e2) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e2);
            return false;
        }
    }
}
