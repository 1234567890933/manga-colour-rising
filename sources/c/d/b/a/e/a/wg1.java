package c.d.b.a.e.a;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes.dex */
public final class wg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f8154a;

    public wg1() {
        Pattern patternCompile;
        try {
            patternCompile = Pattern.compile((String) ct2.j.f.a(w2.l4));
        } catch (PatternSyntaxException unused) {
            patternCompile = null;
        }
        this.f8154a = patternCompile;
    }

    public final String a(String str) {
        Pattern pattern = this.f8154a;
        if (pattern != null && str != null) {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                return matcher.group();
            }
        }
        return null;
    }
}
