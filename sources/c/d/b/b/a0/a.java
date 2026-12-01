package c.d.b.b.a0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import b.f.h;

/* JADX INFO: loaded from: classes.dex */
public class a extends b.k.a.a {
    public static final Parcelable.Creator<a> CREATOR = new C0083a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h<String, Bundle> f9905d;

    /* JADX INFO: renamed from: c.d.b.b.a0.a$a, reason: collision with other inner class name */
    public static class C0083a implements Parcelable.ClassLoaderCreator<a> {
        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new a(parcel, null, null);
        }

        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new a[i];
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new a(parcel, classLoader, null);
        }
    }

    public a(Parcel parcel, ClassLoader classLoader, C0083a c0083a) {
        super(parcel, classLoader);
        int i = parcel.readInt();
        String[] strArr = new String[i];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f9905d = new h<>(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.f9905d.put(strArr[i2], bundleArr[i2]);
        }
    }

    public a(Parcelable parcelable) {
        super(parcelable);
        this.f9905d = new h<>();
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("ExtendableSavedState{");
        sbJ.append(Integer.toHexString(System.identityHashCode(this)));
        sbJ.append(" states=");
        sbJ.append(this.f9905d);
        sbJ.append("}");
        return sbJ.toString();
    }

    @Override // b.k.a.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f1614b, i);
        int i2 = this.f9905d.f1180d;
        parcel.writeInt(i2);
        String[] strArr = new String[i2];
        Bundle[] bundleArr = new Bundle[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            strArr[i3] = this.f9905d.h(i3);
            bundleArr[i3] = this.f9905d.l(i3);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
