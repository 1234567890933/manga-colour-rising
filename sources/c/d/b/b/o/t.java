package c.d.b.b.o;

import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class t extends BaseAdapter {
    public static final int g = a0.e().getMaximum(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f10147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d<?> f10148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Collection<Long> f10149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f10150e;
    public final a f;

    public t(s sVar, d<?> dVar, a aVar) {
        this.f10147b = sVar;
        this.f10148c = dVar;
        this.f = aVar;
        this.f10149d = dVar.o();
    }

    public int a(int i) {
        return b() + (i - 1);
    }

    public int b() {
        return this.f10147b.q();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i) {
        if (i < this.f10147b.q() || i > d()) {
            return null;
        }
        s sVar = this.f10147b;
        int iQ = (i - sVar.q()) + 1;
        Calendar calendarB = a0.b(sVar.f10143b);
        calendarB.set(5, iQ);
        return Long.valueOf(calendarB.getTimeInMillis());
    }

    public int d() {
        return (this.f10147b.q() + this.f10147b.f) - 1;
    }

    public final void e(TextView textView, long j) {
        b bVar;
        if (textView == null) {
            return;
        }
        boolean z = false;
        if (this.f.f10094d.k(j)) {
            textView.setEnabled(true);
            Iterator<Long> it = this.f10148c.o().iterator();
            while (it.hasNext()) {
                if (a0.a(j) == a0.a(it.next().longValue())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                bVar = this.f10150e.f10110b;
            } else {
                bVar = a0.d().getTimeInMillis() == j ? this.f10150e.f10111c : this.f10150e.f10109a;
            }
        } else {
            textView.setEnabled(false);
            bVar = this.f10150e.g;
        }
        bVar.b(textView);
    }

    public final void f(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (s.n(j).equals(this.f10147b)) {
            Calendar calendarB = a0.b(this.f10147b.f10143b);
            calendarB.setTimeInMillis(j);
            e((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(calendarB.get(5)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return b() + this.f10147b.f;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f10147b.f10146e;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0105  */
    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        CharSequence charSequence;
        int i2 = Build.VERSION.SDK_INT;
        Context context = viewGroup.getContext();
        if (this.f10150e == null) {
            this.f10150e = new c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i - b();
        if (iB >= 0) {
            s sVar = this.f10147b;
            if (iB >= sVar.f) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                int i3 = iB + 1;
                textView.setTag(sVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i3)));
                Calendar calendarB = a0.b(this.f10147b.f10143b);
                calendarB.set(5, i3);
                long timeInMillis = calendarB.getTimeInMillis();
                int i4 = this.f10147b.f10145d;
                Calendar calendarD = a0.d();
                calendarD.set(5, 1);
                Calendar calendarB2 = a0.b(calendarD);
                calendarB2.get(2);
                int i5 = calendarB2.get(1);
                calendarB2.getMaximum(7);
                calendarB2.getActualMaximum(5);
                calendarB2.getTimeInMillis();
                if (i4 == i5) {
                    Locale locale = Locale.getDefault();
                    if (i2 >= 24) {
                        AtomicReference<z> atomicReference = a0.f10101a;
                        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMEd", locale);
                        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
                        charSequence = instanceForSkeleton.format(new Date(timeInMillis));
                    } else {
                        AtomicReference<z> atomicReference2 = a0.f10101a;
                        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(0, locale);
                        dateInstance.setTimeZone(a0.c());
                        charSequence = dateInstance.format(new Date(timeInMillis));
                    }
                } else {
                    Locale locale2 = Locale.getDefault();
                    if (i2 >= 24) {
                        AtomicReference<z> atomicReference3 = a0.f10101a;
                        DateFormat instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("yMMMEd", locale2);
                        instanceForSkeleton2.setTimeZone(TimeZone.getTimeZone("UTC"));
                        charSequence = instanceForSkeleton2.format(new Date(timeInMillis));
                    } else {
                        AtomicReference<z> atomicReference4 = a0.f10101a;
                        java.text.DateFormat dateInstance2 = java.text.DateFormat.getDateInstance(0, locale2);
                        dateInstance2.setTimeZone(a0.c());
                        charSequence = dateInstance2.format(new Date(timeInMillis));
                    }
                }
                textView.setContentDescription(charSequence);
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        Long item = getItem(i);
        if (item != null) {
            e(textView, item.longValue());
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
