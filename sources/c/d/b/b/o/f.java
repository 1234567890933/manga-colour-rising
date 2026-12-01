package c.d.b.b.o;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class f extends BaseAdapter {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10116e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Calendar f10117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10119d;

    static {
        f10116e = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public f() {
        Calendar calendarE = a0.e();
        this.f10117b = calendarE;
        this.f10118c = calendarE.getMaximum(7);
        this.f10119d = calendarE.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f10118c;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        int i2 = this.f10118c;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.f10119d;
        if (i3 > i2) {
            i3 -= i2;
        }
        return Integer.valueOf(i3);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        Calendar calendar = this.f10117b;
        int i2 = i + this.f10119d;
        int i3 = this.f10118c;
        if (i2 > i3) {
            i2 -= i3;
        }
        calendar.set(7, i2);
        textView.setText(this.f10117b.getDisplayName(7, f10116e, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), this.f10117b.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
