package b.i.c.b;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f1396a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<Object, SparseArray<Object>> f1397b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f1398c = new Object();

    public static abstract class a {

        /* JADX INFO: renamed from: b.i.c.b.h$a$a, reason: collision with other inner class name */
        public class RunnableC0025a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Typeface f1399b;

            public RunnableC0025a(Typeface typeface) {
                this.f1399b = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.e(this.f1399b);
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f1401b;

            public b(int i) {
                this.f1401b = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d(this.f1401b);
            }
        }

        public static Handler c(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void a(int i, Handler handler) {
            c(handler).post(new b(i));
        }

        public final void b(Typeface typeface, Handler handler) {
            c(handler).post(new RunnableC0025a(typeface));
        }

        public abstract void d(int i);

        public abstract void e(Typeface typeface);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    public static Typeface a(Context context, int i, TypedValue typedValue, int i2, a aVar, Handler handler, boolean z, boolean z2) {
        StringBuilder sb;
        String str;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            StringBuilder sbJ = c.a.a.a.a.j("Resource \"");
            sbJ.append(resources.getResourceName(i));
            sbJ.append("\" (");
            sbJ.append(Integer.toHexString(i));
            sbJ.append(") is not a Font: ");
            sbJ.append(typedValue);
            throw new Resources.NotFoundException(sbJ.toString());
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            Typeface typefaceA2 = b.i.d.d.f1414b.a(b.i.d.d.c(resources, i, i2));
            if (typefaceA2 != null) {
                if (aVar != null) {
                    aVar.b(typefaceA2, handler);
                }
            } else if (!z2) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        c cVarH = b.i.b.e.H(resources.getXml(i), resources);
                        if (cVarH == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (aVar != null) {
                                aVar.a(-3, handler);
                            }
                        } else {
                            typefaceA = b.i.d.d.a(context, cVarH, resources, i, i2, aVar, handler, z);
                        }
                    } else {
                        typefaceA2 = b.i.d.d.b(context, resources, i, string, i2);
                        if (aVar != null) {
                            if (typefaceA2 != null) {
                                aVar.b(typefaceA2, handler);
                            } else {
                                aVar.a(-3, handler);
                            }
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    sb = new StringBuilder();
                    str = "Failed to read xml resource ";
                    sb.append(str);
                    sb.append(string);
                    Log.e("ResourcesCompat", sb.toString(), e);
                    if (aVar != null) {
                        aVar.a(-3, handler);
                    }
                } catch (XmlPullParserException e3) {
                    e = e3;
                    sb = new StringBuilder();
                    str = "Failed to parse xml resource ";
                    sb.append(str);
                    sb.append(string);
                    Log.e("ResourcesCompat", sb.toString(), e);
                    if (aVar != null) {
                        aVar.a(-3, handler);
                    }
                }
            }
            typefaceA = typefaceA2;
        } else if (aVar != null) {
            aVar.a(-3, handler);
        }
        if (typefaceA != null || aVar != null || z2) {
            return typefaceA;
        }
        StringBuilder sbJ2 = c.a.a.a.a.j("Font resource ID #0x");
        sbJ2.append(Integer.toHexString(i));
        sbJ2.append(" could not be retrieved.");
        throw new Resources.NotFoundException(sbJ2.toString());
    }
}
