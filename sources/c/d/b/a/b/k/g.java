package c.d.b.a.b.k;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class g {
    static {
        Pattern.compile("\\$\\{(.*?)\\}");
    }

    public static boolean a(String str) {
        return str == null || str.trim().isEmpty();
    }
}
