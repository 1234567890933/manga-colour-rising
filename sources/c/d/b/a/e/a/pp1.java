package c.d.b.a.e.a;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class pp1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ClipData f6737a = ClipData.newIntent("", new Intent());

    @Nullable
    public static PendingIntent a(Context context, int i, Intent intent, int i2) {
        boolean zB;
        String str;
        wh1.Z((i2 & 95) == 0, "Cannot set any dangerous parts of intent to be mutable.");
        wh1.Z(intent.getComponent() != null, "Must set component on Intent.");
        if (b(0, 1)) {
            zB = !b(i2, 67108864);
            str = "Cannot set mutability flags if PendingIntent.FLAG_IMMUTABLE is set.";
        } else {
            zB = b(i2, 67108864);
            str = "Must set PendingIntent.FLAG_IMMUTABLE for SDK >= 23 if no parts of intent are mutable.";
        }
        wh1.Z(zB, str);
        Intent intent2 = new Intent(intent);
        if (!b(i2, 67108864)) {
            if (intent2.getPackage() == null) {
                intent2.setPackage(intent2.getComponent().getPackageName());
            }
            if (!b(0, 3) && intent2.getAction() == null) {
                intent2.setAction("");
            }
            if (!b(0, 9) && intent2.getCategories() == null) {
                intent2.addCategory("");
            }
            if (!b(0, 5) && intent2.getData() == null) {
                intent2.setDataAndType(Uri.EMPTY, "*/*");
            }
            if (!b(0, 17) && intent2.getClipData() == null) {
                intent2.setClipData(f6737a);
            }
        }
        return PendingIntent.getService(context, 0, intent2, i2);
    }

    public static boolean b(int i, int i2) {
        return (i & i2) == i2;
    }
}
