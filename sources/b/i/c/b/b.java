package b.i.c.b;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Shader f1381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f1382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1383c;

    public b(Shader shader, ColorStateList colorStateList, int i) {
        this.f1381a = shader;
        this.f1382b = colorStateList;
        this.f1383c = i;
    }

    public static b a(Resources resources, int i, Resources.Theme theme) {
        int next;
        float f;
        float f2;
        float f3;
        Shader radialGradient;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.hashCode();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = a.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new b(null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayG = b.i.b.e.G(resources, theme, attributeSetAsAttributeSet, b.i.a.f1356d);
        float f4 = !b.i.b.e.z(xml, "startX") ? 0.0f : typedArrayG.getFloat(8, 0.0f);
        float f5 = !b.i.b.e.z(xml, "startY") ? 0.0f : typedArrayG.getFloat(9, 0.0f);
        float f6 = !b.i.b.e.z(xml, "endX") ? 0.0f : typedArrayG.getFloat(10, 0.0f);
        float f7 = !b.i.b.e.z(xml, "endY") ? 0.0f : typedArrayG.getFloat(11, 0.0f);
        float f8 = !b.i.b.e.z(xml, "centerX") ? 0.0f : typedArrayG.getFloat(3, 0.0f);
        float f9 = !b.i.b.e.z(xml, "centerY") ? 0.0f : typedArrayG.getFloat(4, 0.0f);
        int i2 = !b.i.b.e.z(xml, "type") ? 0 : typedArrayG.getInt(2, 0);
        int color = !b.i.b.e.z(xml, "startColor") ? 0 : typedArrayG.getColor(0, 0);
        boolean z = b.i.b.e.z(xml, "centerColor");
        int color2 = !b.i.b.e.z(xml, "centerColor") ? 0 : typedArrayG.getColor(7, 0);
        int color3 = !b.i.b.e.z(xml, "endColor") ? 0 : typedArrayG.getColor(1, 0);
        float f10 = f8;
        int i3 = b.i.b.e.z(xml, "tileMode") ? typedArrayG.getInt(6, 0) : 0;
        float f11 = !b.i.b.e.z(xml, "gradientRadius") ? 0.0f : typedArrayG.getFloat(5, 0.0f);
        typedArrayG.recycle();
        int depth = xml.getDepth() + 1;
        float f12 = f11;
        ArrayList arrayList = new ArrayList(20);
        float f13 = f7;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f6;
            if (next2 == 1) {
                f2 = f5;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f5;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayG2 = b.i.b.e.G(resources, theme, attributeSetAsAttributeSet, b.i.a.f1357e);
                boolean zHasValue = typedArrayG2.hasValue(0);
                boolean zHasValue2 = typedArrayG2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayG2.getColor(0, 0);
                float f14 = typedArrayG2.getFloat(1, 0.0f);
                typedArrayG2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f14));
            }
            f6 = f;
            f5 = f2;
        }
        g gVar = arrayList2.size() > 0 ? new g(arrayList2, arrayList) : null;
        if (gVar == null) {
            gVar = z ? new g(color, color2, color3) : new g(color, color3);
        }
        if (i2 != 1) {
            if (i2 != 2) {
                int[] iArr = gVar.f1394a;
                float[] fArr = gVar.f1395b;
                if (i3 != 1) {
                    tileMode2 = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f4, f2, f, f13, iArr, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(f10, f9, gVar.f1394a, gVar.f1395b);
            }
        } else {
            if (f12 <= 0.0f) {
                f3 = f9;
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr2 = gVar.f1394a;
            float[] fArr2 = gVar.f1395b;
            if (i3 == 1) {
                f3 = f9;
                tileMode = Shader.TileMode.REPEAT;
            } else if (i3 != 2) {
                f3 = f9;
                tileMode = Shader.TileMode.CLAMP;
            } else {
                f3 = f9;
                tileMode = Shader.TileMode.MIRROR;
            }
            radialGradient = new RadialGradient(f10, f3, f12, iArr2, fArr2, tileMode);
        }
        return new b(radialGradient, null, 0);
    }

    public boolean b() {
        return this.f1381a != null;
    }

    public boolean c() {
        ColorStateList colorStateList;
        return this.f1381a == null && (colorStateList = this.f1382b) != null && colorStateList.isStateful();
    }

    public boolean d(int[] iArr) {
        if (c()) {
            ColorStateList colorStateList = this.f1382b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f1383c) {
                this.f1383c = colorForState;
                return true;
            }
        }
        return false;
    }
}
