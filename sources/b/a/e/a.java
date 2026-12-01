package b.a.e;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0005a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f374c;

    /* JADX INFO: renamed from: b.a.e.a$a, reason: collision with other inner class name */
    public class C0005a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    public a(int i, Intent intent) {
        this.f373b = i;
        this.f374c = intent;
    }

    public a(Parcel parcel) {
        this.f373b = parcel.readInt();
        this.f374c = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        String strValueOf;
        StringBuilder sbJ = c.a.a.a.a.j("ActivityResult{resultCode=");
        int i = this.f373b;
        if (i != -1) {
            strValueOf = i != 0 ? String.valueOf(i) : "RESULT_CANCELED";
        } else {
            strValueOf = "RESULT_OK";
        }
        sbJ.append(strValueOf);
        sbJ.append(", data=");
        sbJ.append(this.f374c);
        sbJ.append('}');
        return sbJ.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f373b);
        parcel.writeInt(this.f374c == null ? 0 : 1);
        Intent intent = this.f374c;
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }
}
