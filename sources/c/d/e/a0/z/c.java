package c.d.e.a0.z;

import c.d.e.v;
import c.d.e.x;
import c.d.e.y;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c extends x<Date> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f10539b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<DateFormat> f10540a;

    public class a implements y {
        @Override // c.d.e.y
        public <T> x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
            if (aVar.f10594a == Date.class) {
                return new c();
            }
            return null;
        }
    }

    public c() {
        ArrayList arrayList = new ArrayList();
        this.f10540a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (c.d.e.a0.p.f10511a >= 9) {
            arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x003c */
    @Override // c.d.e.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Date a(c.d.e.c0.a aVar) {
        Date dateB;
        if (aVar.x() == c.d.e.c0.b.NULL) {
            aVar.t();
            return null;
        }
        String strV = aVar.v();
        synchronized (this) {
            Iterator<DateFormat> it = this.f10540a.iterator();
            try {
                while (it.hasNext()) {
                    try {
                        dateB = it.next().parse(strV);
                    } catch (ParseException unused) {
                    }
                }
                dateB = c.d.e.a0.z.t.a.b(strV, new ParsePosition(0));
            } catch (ParseException e2) {
                throw new v(strV, e2);
            }
        }
        return dateB;
    }

    @Override // c.d.e.x
    public void b(c.d.e.c0.c cVar, Date date) {
        Date date2 = date;
        synchronized (this) {
            try {
                if (date2 == null) {
                    cVar.k();
                } else {
                    cVar.s(this.f10540a.get(0).format(date2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
