package c.d.e.a0.z;

import c.d.e.v;
import c.d.e.x;
import c.d.e.y;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class k extends x<Date> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f10561b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DateFormat f10562a = new SimpleDateFormat("MMM d, yyyy");

    public class a implements y {
        @Override // c.d.e.y
        public <T> x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
            if (aVar.f10594a == Date.class) {
                return new k();
            }
            return null;
        }
    }

    @Override // c.d.e.x
    public Date a(c.d.e.c0.a aVar) {
        Date date;
        synchronized (this) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                date = null;
            } else {
                try {
                    date = new Date(this.f10562a.parse(aVar.v()).getTime());
                } catch (ParseException e2) {
                    throw new v(e2);
                }
            }
        }
        return date;
    }

    @Override // c.d.e.x
    public void b(c.d.e.c0.c cVar, Date date) {
        Date date2 = date;
        synchronized (this) {
            cVar.s(date2 == null ? null : this.f10562a.format((java.util.Date) date2));
        }
    }
}
