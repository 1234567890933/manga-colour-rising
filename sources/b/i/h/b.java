package b.i.h;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b implements Spannable {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextPaint f1482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextDirectionHeuristic f1483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1485d;

        public a(PrecomputedText.Params params) {
            this.f1482a = params.getTextPaint();
            this.f1483b = params.getTextDirection();
            this.f1484c = params.getBreakStrategy();
            this.f1485d = params.getHyphenationFrequency();
            int i = Build.VERSION.SDK_INT;
        }

        @SuppressLint({"NewApi"})
        public a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            }
            this.f1482a = textPaint;
            this.f1483b = textDirectionHeuristic;
            this.f1484c = i;
            this.f1485d = i2;
        }

        public boolean a(a aVar) {
            int i = Build.VERSION.SDK_INT;
            if (this.f1484c != aVar.f1484c || this.f1485d != aVar.f1485d || this.f1482a.getTextSize() != aVar.f1482a.getTextSize() || this.f1482a.getTextScaleX() != aVar.f1482a.getTextScaleX() || this.f1482a.getTextSkewX() != aVar.f1482a.getTextSkewX() || this.f1482a.getLetterSpacing() != aVar.f1482a.getLetterSpacing() || !TextUtils.equals(this.f1482a.getFontFeatureSettings(), aVar.f1482a.getFontFeatureSettings()) || this.f1482a.getFlags() != aVar.f1482a.getFlags()) {
                return false;
            }
            if (i >= 24) {
                if (!this.f1482a.getTextLocales().equals(aVar.f1482a.getTextLocales())) {
                    return false;
                }
            } else if (!this.f1482a.getTextLocale().equals(aVar.f1482a.getTextLocale())) {
                return false;
            }
            if (this.f1482a.getTypeface() == null) {
                return aVar.f1482a.getTypeface() == null;
            }
            return this.f1482a.getTypeface().equals(aVar.f1482a.getTypeface());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f1483b == aVar.f1483b;
        }

        public int hashCode() {
            return Build.VERSION.SDK_INT >= 24 ? Objects.hash(Float.valueOf(this.f1482a.getTextSize()), Float.valueOf(this.f1482a.getTextScaleX()), Float.valueOf(this.f1482a.getTextSkewX()), Float.valueOf(this.f1482a.getLetterSpacing()), Integer.valueOf(this.f1482a.getFlags()), this.f1482a.getTextLocales(), this.f1482a.getTypeface(), Boolean.valueOf(this.f1482a.isElegantTextHeight()), this.f1483b, Integer.valueOf(this.f1484c), Integer.valueOf(this.f1485d)) : Objects.hash(Float.valueOf(this.f1482a.getTextSize()), Float.valueOf(this.f1482a.getTextScaleX()), Float.valueOf(this.f1482a.getTextSkewX()), Float.valueOf(this.f1482a.getLetterSpacing()), Integer.valueOf(this.f1482a.getFlags()), this.f1482a.getTextLocale(), this.f1482a.getTypeface(), Boolean.valueOf(this.f1482a.isElegantTextHeight()), this.f1483b, Integer.valueOf(this.f1484c), Integer.valueOf(this.f1485d));
        }

        public String toString() {
            StringBuilder sbJ;
            Object textLocale;
            StringBuilder sb = new StringBuilder("{");
            StringBuilder sbJ2 = c.a.a.a.a.j("textSize=");
            sbJ2.append(this.f1482a.getTextSize());
            sb.append(sbJ2.toString());
            sb.append(", textScaleX=" + this.f1482a.getTextScaleX());
            sb.append(", textSkewX=" + this.f1482a.getTextSkewX());
            int i = Build.VERSION.SDK_INT;
            StringBuilder sbJ3 = c.a.a.a.a.j(", letterSpacing=");
            sbJ3.append(this.f1482a.getLetterSpacing());
            sb.append(sbJ3.toString());
            sb.append(", elegantTextHeight=" + this.f1482a.isElegantTextHeight());
            if (i >= 24) {
                sbJ = c.a.a.a.a.j(", textLocale=");
                textLocale = this.f1482a.getTextLocales();
            } else {
                sbJ = c.a.a.a.a.j(", textLocale=");
                textLocale = this.f1482a.getTextLocale();
            }
            sbJ.append(textLocale);
            sb.append(sbJ.toString());
            StringBuilder sbJ4 = c.a.a.a.a.j(", typeface=");
            sbJ4.append(this.f1482a.getTypeface());
            sb.append(sbJ4.toString());
            if (i >= 26) {
                StringBuilder sbJ5 = c.a.a.a.a.j(", variationSettings=");
                sbJ5.append(this.f1482a.getFontVariationSettings());
                sb.append(sbJ5.toString());
            }
            StringBuilder sbJ6 = c.a.a.a.a.j(", textDir=");
            sbJ6.append(this.f1483b);
            sb.append(sbJ6.toString());
            sb.append(", breakStrategy=" + this.f1484c);
            sb.append(", hyphenationFrequency=" + this.f1485d);
            sb.append("}");
            return sb.toString();
        }
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        int i3 = Build.VERSION.SDK_INT;
        throw null;
    }

    @Override // java.lang.CharSequence
    public int length() {
        throw null;
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        throw null;
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        int i = Build.VERSION.SDK_INT;
        throw null;
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        int i4 = Build.VERSION.SDK_INT;
        throw null;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        throw null;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        throw null;
    }
}
