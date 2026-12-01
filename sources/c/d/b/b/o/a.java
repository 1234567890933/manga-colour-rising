package c.d.b.b.o;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0092a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f10092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f10093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f10094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s f10095e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: c.d.b.b.o.a$a, reason: collision with other inner class name */
    public static class C0092a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a((s) parcel.readParcelable(s.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final long f10096e = a0.a(s.l(1900, 0).g);
        public static final long f = a0.a(s.l(2100, 11).g);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f10097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f10098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Long f10099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f10100d;

        public b(a aVar) {
            this.f10097a = f10096e;
            this.f10098b = f;
            this.f10100d = new e(Long.MIN_VALUE);
            this.f10097a = aVar.f10092b.g;
            this.f10098b = aVar.f10093c.g;
            this.f10099c = Long.valueOf(aVar.f10095e.g);
            this.f10100d = aVar.f10094d;
        }
    }

    public interface c extends Parcelable {
        boolean k(long j);
    }

    public a(s sVar, s sVar2, c cVar, s sVar3, C0092a c0092a) {
        this.f10092b = sVar;
        this.f10093c = sVar2;
        this.f10095e = sVar3;
        this.f10094d = cVar;
        if (sVar3 != null && sVar.f10143b.compareTo(sVar3.f10143b) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (sVar3 != null && sVar3.f10143b.compareTo(sVar2.f10143b) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.g = sVar.v(sVar2) + 1;
        this.f = (sVar2.f10145d - sVar.f10145d) + 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f10092b.equals(aVar.f10092b) && this.f10093c.equals(aVar.f10093c) && Objects.equals(this.f10095e, aVar.f10095e) && this.f10094d.equals(aVar.f10094d);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10092b, this.f10093c, this.f10095e, this.f10094d});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f10092b, 0);
        parcel.writeParcelable(this.f10093c, 0);
        parcel.writeParcelable(this.f10095e, 0);
        parcel.writeParcelable(this.f10094d, 0);
    }
}
