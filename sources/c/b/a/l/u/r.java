package c.b.a.l.u;

import android.util.Log;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r extends Exception {
    public static final StackTraceElement[] g = new StackTraceElement[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Throwable> f2552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.b.a.l.m f2553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c.b.a.l.a f2554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Class<?> f2555e;
    public String f;

    public static final class a implements Appendable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Appendable f2556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2557c = true;

        public a(Appendable appendable) {
            this.f2556b = appendable;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c2) throws IOException {
            if (this.f2557c) {
                this.f2557c = false;
                this.f2556b.append("  ");
            }
            this.f2557c = c2 == '\n';
            this.f2556b.append(c2);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) throws IOException {
            if (charSequence == null) {
                charSequence = "";
            }
            append(charSequence, 0, charSequence.length());
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
            if (charSequence == null) {
                charSequence = "";
            }
            boolean z = false;
            if (this.f2557c) {
                this.f2557c = false;
                this.f2556b.append("  ");
            }
            if (charSequence.length() > 0 && charSequence.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.f2557c = z;
            this.f2556b.append(charSequence, i, i2);
            return this;
        }
    }

    public r(String str) {
        List<Throwable> listEmptyList = Collections.emptyList();
        this.f = str;
        setStackTrace(g);
        this.f2552b = listEmptyList;
    }

    public r(String str, List<Throwable> list) {
        this.f = str;
        setStackTrace(g);
        this.f2552b = list;
    }

    public static void b(List<Throwable> list, Appendable appendable) {
        try {
            c(list, appendable);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static void c(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i);
            if (th instanceof r) {
                ((r) th).f(appendable);
            } else {
                d(th, appendable);
            }
            i = i2;
        }
    }

    public static void d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public final void a(Throwable th, List<Throwable> list) {
        if (!(th instanceof r)) {
            list.add(th);
            return;
        }
        Iterator<Throwable> it = ((r) th).f2552b.iterator();
        while (it.hasNext()) {
            a(it.next(), list);
        }
    }

    public void e(String str) {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            StringBuilder sbJ = c.a.a.a.a.j("Root cause (");
            int i2 = i + 1;
            sbJ.append(i2);
            sbJ.append(" of ");
            sbJ.append(size);
            sbJ.append(")");
            Log.i(str, sbJ.toString(), (Throwable) arrayList.get(i));
            i = i2;
        }
    }

    public final void f(Appendable appendable) {
        d(this, appendable);
        b(this.f2552b, new a(appendable));
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String string;
        String string2;
        String str;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f);
        String string3 = "";
        if (this.f2555e != null) {
            StringBuilder sbJ = c.a.a.a.a.j(", ");
            sbJ.append(this.f2555e);
            string = sbJ.toString();
        } else {
            string = "";
        }
        sb.append(string);
        if (this.f2554d != null) {
            StringBuilder sbJ2 = c.a.a.a.a.j(", ");
            sbJ2.append(this.f2554d);
            string2 = sbJ2.toString();
        } else {
            string2 = "";
        }
        sb.append(string2);
        if (this.f2553c != null) {
            StringBuilder sbJ3 = c.a.a.a.a.j(", ");
            sbJ3.append(this.f2553c);
            string3 = sbJ3.toString();
        }
        sb.append(string3);
        ArrayList<Throwable> arrayList = new ArrayList();
        a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            str = "\nThere was 1 cause:";
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            str = " causes:";
        }
        sb.append(str);
        for (Throwable th : arrayList) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        f(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        f(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        f(printWriter);
    }

    public r(String str, Throwable th) {
        List<Throwable> listSingletonList = Collections.singletonList(th);
        this.f = str;
        setStackTrace(g);
        this.f2552b = listSingletonList;
    }
}
