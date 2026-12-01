package b.g.c;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.util.Xml;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EnumC0021a f1283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1286e;
    public boolean f;
    public int g;

    /* JADX INFO: renamed from: b.g.c.a$a, reason: collision with other inner class name */
    public enum EnumC0021a {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE
    }

    public a(a aVar, Object obj) {
        this.f1282a = aVar.f1282a;
        this.f1283b = aVar.f1283b;
        b(obj);
    }

    public a(String str, EnumC0021a enumC0021a, Object obj) {
        this.f1282a = str;
        this.f1283b = enumC0021a;
        b(obj);
    }

    public static void a(Context context, XmlPullParser xmlPullParser, HashMap<String, a> map) {
        EnumC0021a enumC0021a;
        Object string;
        int integer;
        float dimension;
        EnumC0021a enumC0021a2 = EnumC0021a.DIMENSION_TYPE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.f1343d);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string2 = null;
        Object objValueOf = null;
        EnumC0021a enumC0021a3 = null;
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                string2 = typedArrayObtainStyledAttributes.getString(index);
                if (string2 != null && string2.length() > 0) {
                    string2 = Character.toUpperCase(string2.charAt(0)) + string2.substring(1);
                }
            } else if (index == 1) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                enumC0021a3 = EnumC0021a.BOOLEAN_TYPE;
            } else {
                if (index == 3) {
                    enumC0021a = EnumC0021a.COLOR_TYPE;
                } else if (index == 2) {
                    enumC0021a = EnumC0021a.COLOR_DRAWABLE_TYPE;
                } else {
                    if (index == 7) {
                        dimension = TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics());
                    } else if (index == 4) {
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                    } else {
                        if (index == 5) {
                            enumC0021a = EnumC0021a.FLOAT_TYPE;
                            string = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                        } else if (index == 6) {
                            enumC0021a = EnumC0021a.INT_TYPE;
                            integer = typedArrayObtainStyledAttributes.getInteger(index, -1);
                            string = Integer.valueOf(integer);
                        } else if (index == 8) {
                            enumC0021a = EnumC0021a.STRING_TYPE;
                            string = typedArrayObtainStyledAttributes.getString(index);
                        }
                        Object obj = string;
                        enumC0021a3 = enumC0021a;
                        objValueOf = obj;
                    }
                    objValueOf = Float.valueOf(dimension);
                    enumC0021a3 = enumC0021a2;
                }
                integer = typedArrayObtainStyledAttributes.getColor(index, 0);
                string = Integer.valueOf(integer);
                Object obj2 = string;
                enumC0021a3 = enumC0021a;
                objValueOf = obj2;
            }
        }
        if (string2 != null && objValueOf != null) {
            map.put(string2, new a(string2, enumC0021a3, objValueOf));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void b(Object obj) {
        switch (this.f1283b) {
            case INT_TYPE:
                this.f1284c = ((Integer) obj).intValue();
                break;
            case FLOAT_TYPE:
            case DIMENSION_TYPE:
                this.f1285d = ((Float) obj).floatValue();
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                this.g = ((Integer) obj).intValue();
                break;
            case STRING_TYPE:
                this.f1286e = (String) obj;
                break;
            case BOOLEAN_TYPE:
                this.f = ((Boolean) obj).booleanValue();
                break;
        }
    }
}
