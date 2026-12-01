package c.d.b.b.o;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Comparable<s>, Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Calendar f10143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10146e;
    public final int f;
    public final long g;
    public String h;

    public static class a implements Parcelable.Creator<s> {
        @Override // android.os.Parcelable.Creator
        public s createFromParcel(Parcel parcel) {
            return s.l(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public s[] newArray(int i) {
            return new s[i];
        }
    }

    public s(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = a0.b(calendar);
        this.f10143b = calendarB;
        this.f10144c = calendarB.get(2);
        this.f10145d = calendarB.get(1);
        this.f10146e = calendarB.getMaximum(7);
        this.f = calendarB.getActualMaximum(5);
        this.g = calendarB.getTimeInMillis();
    }

    public static s l(int i, int i2) {
        Calendar calendarE = a0.e();
        calendarE.set(1, i);
        calendarE.set(2, i2);
        return new s(calendarE);
    }

    public static s n(long j) {
        Calendar calendarE = a0.e();
        calendarE.setTimeInMillis(j);
        return new s(calendarE);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f10144c == sVar.f10144c && this.f10145d == sVar.f10145d;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(s sVar) {
        return this.f10143b.compareTo(sVar.f10143b);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10144c), Integer.valueOf(this.f10145d)});
    }

    public int q() {
        int firstDayOfWeek = this.f10143b.get(7) - this.f10143b.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f10146e : firstDayOfWeek;
    }

    public String t(Context context) {
        if (this.h == null) {
            long timeInMillis = this.f10143b.getTimeInMillis();
            this.h = DateUtils.formatDateTime(context, timeInMillis - ((long) TimeZone.getDefault().getOffset(timeInMillis)), 36);
        }
        return this.h;
    }

    public s u(int i) {
        Calendar calendarB = a0.b(this.f10143b);
        calendarB.add(2, i);
        return new s(calendarB);
    }

    public int v(s sVar) {
        if (!(this.f10143b instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (sVar.f10144c - this.f10144c) + ((sVar.f10145d - this.f10145d) * 12);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f10145d);
        parcel.writeInt(this.f10144c);
    }
}
