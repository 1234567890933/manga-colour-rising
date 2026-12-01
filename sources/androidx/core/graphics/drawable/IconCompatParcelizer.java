package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import b.y.a;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        Parcelable parcelable;
        IconCompat iconCompat = new IconCompat();
        iconCompat.f155a = aVar.k(iconCompat.f155a, 1);
        byte[] bArrG = iconCompat.f157c;
        if (aVar.i(2)) {
            bArrG = aVar.g();
        }
        iconCompat.f157c = bArrG;
        iconCompat.f158d = aVar.m(iconCompat.f158d, 3);
        iconCompat.f159e = aVar.k(iconCompat.f159e, 4);
        iconCompat.f = aVar.k(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) aVar.m(iconCompat.g, 6);
        String strN = iconCompat.i;
        if (aVar.i(7)) {
            strN = aVar.n();
        }
        iconCompat.i = strN;
        String strN2 = iconCompat.j;
        if (aVar.i(8)) {
            strN2 = aVar.n();
        }
        iconCompat.j = strN2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.f155a) {
            case -1:
                parcelable = iconCompat.f158d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f156b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                parcelable = iconCompat.f158d;
                if (parcelable != null) {
                    iconCompat.f156b = parcelable;
                } else {
                    byte[] bArr = iconCompat.f157c;
                    iconCompat.f156b = bArr;
                    iconCompat.f155a = 3;
                    iconCompat.f159e = 0;
                    iconCompat.f = bArr.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f157c, Charset.forName("UTF-16"));
                iconCompat.f156b = str;
                if (iconCompat.f155a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f156b = iconCompat.f157c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        Objects.requireNonNull(aVar);
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.f155a) {
            case -1:
            case 1:
            case 5:
                iconCompat.f158d = (Parcelable) iconCompat.f156b;
                break;
            case 2:
                iconCompat.f157c = ((String) iconCompat.f156b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f157c = (byte[]) iconCompat.f156b;
                break;
            case 4:
            case 6:
                iconCompat.f157c = iconCompat.f156b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.f155a;
        if (-1 != i) {
            aVar.p(1);
            aVar.t(i);
        }
        byte[] bArr = iconCompat.f157c;
        if (bArr != null) {
            aVar.p(2);
            aVar.r(bArr);
        }
        Parcelable parcelable = iconCompat.f158d;
        if (parcelable != null) {
            aVar.p(3);
            aVar.u(parcelable);
        }
        int i2 = iconCompat.f159e;
        if (i2 != 0) {
            aVar.p(4);
            aVar.t(i2);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            aVar.p(5);
            aVar.t(i3);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            aVar.p(6);
            aVar.u(colorStateList);
        }
        String str = iconCompat.i;
        if (str != null) {
            aVar.p(7);
            aVar.v(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            aVar.p(8);
            aVar.v(str2);
        }
    }
}
