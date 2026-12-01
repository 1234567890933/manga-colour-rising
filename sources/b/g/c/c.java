package b.g.c;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray<a> f1295a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SparseArray<d> f1296b = new SparseArray<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<b> f1298b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1299c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public d f1300d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f1299c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.h);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f1297a = typedArrayObtainStyledAttributes.getResourceId(index, this.f1297a);
                } else if (index == 1) {
                    this.f1299c = typedArrayObtainStyledAttributes.getResourceId(index, this.f1299c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f1299c);
                    context.getResources().getResourceName(this.f1299c);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f1300d = dVar;
                        dVar.b((ConstraintLayout) LayoutInflater.from(context).inflate(this.f1299c, (ViewGroup) null));
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f1301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1304d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1305e;
        public d f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f1301a = Float.NaN;
            this.f1302b = Float.NaN;
            this.f1303c = Float.NaN;
            this.f1304d = Float.NaN;
            this.f1305e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.j);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f1305e = typedArrayObtainStyledAttributes.getResourceId(index, this.f1305e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f1305e);
                    context.getResources().getResourceName(this.f1305e);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f = dVar;
                        dVar.b((ConstraintLayout) LayoutInflater.from(context).inflate(this.f1305e, (ViewGroup) null));
                    }
                } else if (index == 1) {
                    this.f1304d = typedArrayObtainStyledAttributes.getDimension(index, this.f1304d);
                } else if (index == 2) {
                    this.f1302b = typedArrayObtainStyledAttributes.getDimension(index, this.f1302b);
                } else if (index == 3) {
                    this.f1303c = typedArrayObtainStyledAttributes.getDimension(index, this.f1303c);
                } else if (index == 4) {
                    this.f1301a = typedArrayObtainStyledAttributes.getDimension(index, this.f1301a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public c(Context context, ConstraintLayout constraintLayout, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        a aVar = null;
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    byte b2 = -1;
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b2 = 4;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                b2 = 2;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                b2 = 1;
                            }
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                b2 = 0;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b2 = 3;
                            }
                            break;
                    }
                    if (b2 != 0 && b2 != 1) {
                        if (b2 == 2) {
                            aVar = new a(context, xml);
                            this.f1295a.put(aVar.f1297a, aVar);
                        } else if (b2 == 3) {
                            b bVar = new b(context, xml);
                            if (aVar != null) {
                                aVar.f1298b.add(bVar);
                            }
                        } else if (b2 != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            a(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    public final void a(Context context, XmlPullParser xmlPullParser) {
        d.a aVarD;
        d dVar = new d();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if ("id".equals(xmlPullParser.getAttributeName(i))) {
                String attributeValue = xmlPullParser.getAttributeValue(i);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    int eventType = xmlPullParser.getEventType();
                    d.a aVar = null;
                    while (eventType != 1) {
                        if (eventType == 0) {
                            xmlPullParser.getName();
                        } else if (eventType == 2) {
                            switch (xmlPullParser.getName()) {
                                case "Constraint":
                                    aVarD = dVar.d(context, Xml.asAttributeSet(xmlPullParser));
                                    break;
                                case "Guideline":
                                    aVarD = dVar.d(context, Xml.asAttributeSet(xmlPullParser));
                                    d.b bVar = aVarD.f1314d;
                                    bVar.f1316a = true;
                                    bVar.f1317b = true;
                                    break;
                                case "Barrier":
                                    aVarD = dVar.d(context, Xml.asAttributeSet(xmlPullParser));
                                    aVarD.f1314d.d0 = 1;
                                    break;
                                case "PropertySet":
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    aVar.f1312b.a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                    break;
                                    break;
                                case "Transform":
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    aVar.f1315e.a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                    break;
                                    break;
                                case "Layout":
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    aVar.f1314d.a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                    break;
                                    break;
                                case "Motion":
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    aVar.f1313c.a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                    break;
                                    break;
                                case "CustomAttribute":
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    b.g.c.a.a(context, xmlPullParser, aVar.f);
                                    continue;
                                    break;
                                    break;
                                default:
                                    continue;
                                    break;
                            }
                            aVar = aVarD;
                        } else if (eventType != 3) {
                            continue;
                        } else {
                            String name = xmlPullParser.getName();
                            if ("ConstraintSet".equals(name)) {
                                this.f1296b.put(identifier, dVar);
                                return;
                            } else if (name.equalsIgnoreCase("Constraint")) {
                                dVar.f1310c.put(Integer.valueOf(aVar.f1311a), aVar);
                                aVar = null;
                            }
                        }
                        eventType = xmlPullParser.next();
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                } catch (XmlPullParserException e3) {
                    e3.printStackTrace();
                }
                this.f1296b.put(identifier, dVar);
                return;
            }
        }
    }
}
