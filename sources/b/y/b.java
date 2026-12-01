package b.y;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f2245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f2246e;
    public final int f;
    public final int g;
    public final String h;
    public int i;
    public int j;
    public int k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new b.f.a(), new b.f.a(), new b.f.a());
    }

    public b(Parcel parcel, int i, int i2, String str, b.f.a<String, Method> aVar, b.f.a<String, Method> aVar2, b.f.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f2245d = new SparseIntArray();
        this.i = -1;
        this.j = 0;
        this.k = -1;
        this.f2246e = parcel;
        this.f = i;
        this.g = i2;
        this.j = i;
        this.h = str;
    }

    @Override // b.y.a
    public void a() {
        int i = this.i;
        if (i >= 0) {
            int i2 = this.f2245d.get(i);
            int iDataPosition = this.f2246e.dataPosition();
            this.f2246e.setDataPosition(i2);
            this.f2246e.writeInt(iDataPosition - i2);
            this.f2246e.setDataPosition(iDataPosition);
        }
    }

    @Override // b.y.a
    public a b() {
        Parcel parcel = this.f2246e;
        int iDataPosition = parcel.dataPosition();
        int i = this.j;
        if (i == this.f) {
            i = this.g;
        }
        return new b(parcel, iDataPosition, i, c.a.a.a.a.f(new StringBuilder(), this.h, "  "), this.f2242a, this.f2243b, this.f2244c);
    }

    @Override // b.y.a
    public boolean f() {
        return this.f2246e.readInt() != 0;
    }

    @Override // b.y.a
    public byte[] g() {
        int i = this.f2246e.readInt();
        if (i < 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        this.f2246e.readByteArray(bArr);
        return bArr;
    }

    @Override // b.y.a
    public CharSequence h() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f2246e);
    }

    @Override // b.y.a
    public boolean i(int i) {
        while (this.j < this.g) {
            int i2 = this.k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.f2246e.setDataPosition(this.j);
            int i3 = this.f2246e.readInt();
            this.k = this.f2246e.readInt();
            this.j += i3;
        }
        return this.k == i;
    }

    @Override // b.y.a
    public int j() {
        return this.f2246e.readInt();
    }

    @Override // b.y.a
    public <T extends Parcelable> T l() {
        return (T) this.f2246e.readParcelable(b.class.getClassLoader());
    }

    @Override // b.y.a
    public String n() {
        return this.f2246e.readString();
    }

    @Override // b.y.a
    public void p(int i) {
        a();
        this.i = i;
        this.f2245d.put(i, this.f2246e.dataPosition());
        this.f2246e.writeInt(0);
        this.f2246e.writeInt(i);
    }

    @Override // b.y.a
    public void q(boolean z) {
        this.f2246e.writeInt(z ? 1 : 0);
    }

    @Override // b.y.a
    public void r(byte[] bArr) {
        if (bArr == null) {
            this.f2246e.writeInt(-1);
        } else {
            this.f2246e.writeInt(bArr.length);
            this.f2246e.writeByteArray(bArr);
        }
    }

    @Override // b.y.a
    public void s(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f2246e, 0);
    }

    @Override // b.y.a
    public void t(int i) {
        this.f2246e.writeInt(i);
    }

    @Override // b.y.a
    public void u(Parcelable parcelable) {
        this.f2246e.writeParcelable(parcelable, 0);
    }

    @Override // b.y.a
    public void v(String str) {
        this.f2246e.writeString(str);
    }
}
