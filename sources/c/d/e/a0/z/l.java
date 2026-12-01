package c.d.e.a0.z;

import c.d.e.v;
import c.d.e.x;
import c.d.e.y;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class l extends x<Time> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f10563b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DateFormat f10564a = new SimpleDateFormat("hh:mm:ss a");

    public class a implements y {
        @Override // c.d.e.y
        public <T> x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
            if (aVar.f10594a == Time.class) {
                return new l();
            }
            return null;
        }
    }

    @Override // c.d.e.x
    public Time a(c.d.e.c0.a aVar) {
        synchronized (this) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            try {
                return new Time(this.f10564a.parse(aVar.v()).getTime());
            } catch (ParseException e2) {
                throw new v(e2);
            }
        }
    }

    @Override // c.d.e.x
    public void b(c.d.e.c0.c cVar, Time time) {
        Time time2 = time;
        synchronized (this) {
            cVar.s(time2 == null ? null : this.f10564a.format((Date) time2));
        }
    }
}
