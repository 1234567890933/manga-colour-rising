package b.x.a.a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class c {

    public static class a implements TypeEvaluator<b.i.d.c[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b.i.d.c[] f2215a;

        @Override // android.animation.TypeEvaluator
        public b.i.d.c[] evaluate(float f, b.i.d.c[] cVarArr, b.i.d.c[] cVarArr2) {
            b.i.d.c[] cVarArr3 = cVarArr;
            b.i.d.c[] cVarArr4 = cVarArr2;
            if (!b.i.b.e.d(cVarArr3, cVarArr4)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!b.i.b.e.d(this.f2215a, cVarArr3)) {
                this.f2215a = b.i.b.e.q(cVarArr3);
            }
            for (int i = 0; i < cVarArr3.length; i++) {
                b.i.d.c cVar = this.f2215a[i];
                b.i.d.c cVar2 = cVarArr3[i];
                b.i.d.c cVar3 = cVarArr4[i];
                Objects.requireNonNull(cVar);
                cVar.f1411a = cVar2.f1411a;
                int i2 = 0;
                while (true) {
                    float[] fArr = cVar2.f1412b;
                    if (i2 < fArr.length) {
                        cVar.f1412b[i2] = (cVar3.f1412b[i2] * f) + ((1.0f - f) * fArr[i2]);
                        i2++;
                    }
                }
            }
            return this.f2215a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0263 A[PHI: r14
      0x0263: PHI (r14v11 float) = (r14v10 float), (r14v12 float) binds: [B:135:0x025a, B:138:0x0261] A[DONT_GENERATE, DONT_INLINE]] */
    public static Animator a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i, float f) throws XmlPullParserException, IOException {
        int i2;
        PropertyValuesHolder[] propertyValuesHolderArr;
        int i3;
        int i4;
        PropertyValuesHolder propertyValuesHolderC;
        int size;
        Keyframe keyframeOfFloat;
        Resources resources2 = resources;
        Resources.Theme theme2 = theme;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int depth = xmlPullParser.getDepth();
        Animator animatorE = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            int i5 = 3;
            i2 = 0;
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            int i6 = 2;
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("objectAnimator")) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    e(context, resources, theme, attributeSet, objectAnimator, f, xmlPullParser);
                    animatorE = objectAnimator;
                } else if (name.equals("animator")) {
                    animatorE = e(context, resources, theme, attributeSet, null, f, xmlPullParser);
                } else if (name.equals("set")) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    TypedArray typedArrayG = b.i.b.e.G(resources2, theme2, attributeSet, b.x.a.a.a.h);
                    a(context, resources, theme, xmlPullParser, attributeSet, animatorSet2, !b.i.b.e.z(xmlPullParser2, "ordering") ? 0 : typedArrayG.getInt(0, 0), f);
                    typedArrayG.recycle();
                    animatorE = animatorSet2;
                } else {
                    String str = "propertyValuesHolder";
                    if (!name.equals("propertyValuesHolder")) {
                        StringBuilder sbJ = c.a.a.a.a.j("Unknown animator name: ");
                        sbJ.append(xmlPullParser.getName());
                        throw new RuntimeException(sbJ.toString());
                    }
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
                    ArrayList arrayList2 = null;
                    i2 = 1;
                    int i7 = 0;
                    while (true) {
                        int eventType = xmlPullParser.getEventType();
                        if (eventType == i5 || eventType == i2) {
                            break;
                        }
                        if (eventType != i6) {
                            xmlPullParser.next();
                        } else {
                            if (xmlPullParser.getName().equals(str)) {
                                TypedArray typedArrayG2 = b.i.b.e.G(resources2, theme2, attributeSetAsAttributeSet, b.x.a.a.a.i);
                                String strT = b.i.b.e.t(typedArrayG2, xmlPullParser2, "propertyName", i5);
                                int i8 = b.i.b.e.z(xmlPullParser2, "valueType") ? typedArrayG2.getInt(i6, 4) : 4;
                                int[] iArr = b.x.a.a.a.j;
                                ArrayList arrayList3 = null;
                                int i9 = i8;
                                while (true) {
                                    int next2 = xmlPullParser.next();
                                    if (next2 == i5) {
                                        break;
                                    }
                                    int i10 = i5;
                                    if (next2 == 1) {
                                        break;
                                    }
                                    if (xmlPullParser.getName().equals("keyframe")) {
                                        if (i9 == 4) {
                                            TypedArray typedArrayG3 = b.i.b.e.G(resources2, theme2, Xml.asAttributeSet(xmlPullParser), iArr);
                                            TypedValue typedValuePeekValue = !b.i.b.e.z(xmlPullParser2, "value") ? null : typedArrayG3.peekValue(0);
                                            if (!(typedValuePeekValue != null) || !d(typedValuePeekValue.type)) {
                                                i10 = 0;
                                            }
                                            typedArrayG3.recycle();
                                            i9 = i10;
                                        }
                                        TypedArray typedArrayG4 = b.i.b.e.G(resources2, theme2, Xml.asAttributeSet(xmlPullParser), iArr);
                                        float f2 = b.i.b.e.z(xmlPullParser2, "fraction") ? typedArrayG4.getFloat(3, -1.0f) : -1.0f;
                                        TypedValue typedValuePeekValue2 = !b.i.b.e.z(xmlPullParser2, "value") ? null : typedArrayG4.peekValue(0);
                                        boolean z = typedValuePeekValue2 != null;
                                        int i11 = i9 == 4 ? (z && d(typedValuePeekValue2.type)) ? 3 : 0 : i9;
                                        if (!z) {
                                            keyframeOfFloat = i11 == 0 ? Keyframe.ofFloat(f2) : Keyframe.ofInt(f2);
                                        } else if (i11 == 0) {
                                            keyframeOfFloat = Keyframe.ofFloat(f2, !b.i.b.e.z(xmlPullParser2, "value") ? 0.0f : typedArrayG4.getFloat(0, 0.0f));
                                        } else if (i11 == 1 || i11 == 3) {
                                            keyframeOfFloat = Keyframe.ofInt(f2, !b.i.b.e.z(xmlPullParser2, "value") ? 0 : typedArrayG4.getInt(0, 0));
                                        } else {
                                            keyframeOfFloat = null;
                                        }
                                        int resourceId = !b.i.b.e.z(xmlPullParser2, "interpolator") ? 0 : typedArrayG4.getResourceId(1, 0);
                                        if (resourceId > 0) {
                                            keyframeOfFloat.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
                                        }
                                        typedArrayG4.recycle();
                                        if (keyframeOfFloat != null) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(keyframeOfFloat);
                                        }
                                        xmlPullParser.next();
                                    }
                                    i5 = 3;
                                    resources2 = resources;
                                    theme2 = theme;
                                    iArr = iArr;
                                }
                                if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
                                    i3 = 3;
                                    i4 = 2;
                                    propertyValuesHolderC = null;
                                } else {
                                    Keyframe keyframe = (Keyframe) arrayList3.get(0);
                                    Keyframe keyframe2 = (Keyframe) arrayList3.get(size - 1);
                                    float fraction = keyframe2.getFraction();
                                    if (fraction < 1.0f) {
                                        if (fraction < 0.0f) {
                                            keyframe2.setFraction(1.0f);
                                        } else {
                                            arrayList3.add(arrayList3.size(), b(keyframe2, 1.0f));
                                            size++;
                                        }
                                    }
                                    float fraction2 = keyframe.getFraction();
                                    if (fraction2 != 0.0f) {
                                        if (fraction2 < 0.0f) {
                                            keyframe.setFraction(0.0f);
                                        } else {
                                            arrayList3.add(0, b(keyframe, 0.0f));
                                            size++;
                                        }
                                    }
                                    Keyframe[] keyframeArr = new Keyframe[size];
                                    arrayList3.toArray(keyframeArr);
                                    int i12 = 0;
                                    while (i12 < size) {
                                        Keyframe keyframe3 = keyframeArr[i12];
                                        float f3 = 0.0f;
                                        if (keyframe3.getFraction() < 0.0f) {
                                            if (i12 == 0) {
                                                keyframe3.setFraction(f3);
                                            } else {
                                                int i13 = size - 1;
                                                f3 = 1.0f;
                                                if (i12 == i13) {
                                                    keyframe3.setFraction(f3);
                                                } else {
                                                    int i14 = i12;
                                                    for (int i15 = i12 + 1; i15 < i13 && keyframeArr[i15].getFraction() < 0.0f; i15++) {
                                                        i14 = i15;
                                                    }
                                                    float fraction3 = (keyframeArr[i14 + 1].getFraction() - keyframeArr[i12 - 1].getFraction()) / ((i14 - i12) + 2);
                                                    int i16 = i12;
                                                    while (i16 <= i14) {
                                                        keyframeArr[i16].setFraction(keyframeArr[i16 - 1].getFraction() + fraction3);
                                                        i16++;
                                                        size = size;
                                                    }
                                                }
                                            }
                                        }
                                        i12++;
                                        size = size;
                                    }
                                    i4 = 2;
                                    propertyValuesHolderC = PropertyValuesHolder.ofKeyframe(strT, keyframeArr);
                                    i3 = 3;
                                    if (i9 == 3) {
                                        propertyValuesHolderC.setEvaluator(d.f2216a);
                                    }
                                }
                                i2 = 1;
                                if (propertyValuesHolderC == null) {
                                    propertyValuesHolderC = c(typedArrayG2, i8, 0, 1, strT);
                                }
                                if (propertyValuesHolderC != null) {
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(propertyValuesHolderC);
                                }
                                typedArrayG2.recycle();
                                i7 = 0;
                                i6 = i4;
                                i5 = i3;
                            }
                            xmlPullParser.next();
                            resources2 = resources;
                            theme2 = theme;
                            xmlPullParser2 = xmlPullParser;
                            attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                            str = str;
                        }
                    }
                    if (arrayList2 != null) {
                        int size2 = arrayList2.size();
                        propertyValuesHolderArr = new PropertyValuesHolder[size2];
                        while (i7 < size2) {
                            propertyValuesHolderArr[i7] = (PropertyValuesHolder) arrayList2.get(i7);
                            i7++;
                        }
                    } else {
                        propertyValuesHolderArr = null;
                    }
                    if (propertyValuesHolderArr != null && (animatorE instanceof ValueAnimator)) {
                        ((ValueAnimator) animatorE).setValues(propertyValuesHolderArr);
                    }
                }
                if (animatorSet != null && i2 == 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(animatorE);
                }
                resources2 = resources;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorArr[i2] = (Animator) it.next();
                i2++;
            }
            if (i == 0) {
                animatorSet.playTogether(animatorArr);
            } else {
                animatorSet.playSequentially(animatorArr);
            }
        }
        return animatorE;
    }

    public static Keyframe b(Keyframe keyframe, float f) {
        if (keyframe.getType() == Float.TYPE) {
            return Keyframe.ofFloat(f);
        }
        return keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f) : Keyframe.ofObject(f);
    }

    public static PropertyValuesHolder c(TypedArray typedArray, int i, int i2, int i3, String str) {
        int color;
        PropertyValuesHolder propertyValuesHolderOfInt;
        int color2;
        int color3;
        PropertyValuesHolder propertyValuesHolderOfObject;
        TypedValue typedValuePeekValue = typedArray.peekValue(i2);
        boolean z = typedValuePeekValue != null;
        int i4 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i3);
        boolean z2 = typedValuePeekValue2 != null;
        int i5 = z2 ? typedValuePeekValue2.type : 0;
        if (i == 4) {
            i = ((z && d(i4)) || (z2 && d(i5))) ? 3 : 0;
        }
        boolean z3 = i == 0;
        PropertyValuesHolder propertyValuesHolder = null;
        if (i == 2) {
            String string = typedArray.getString(i2);
            String string2 = typedArray.getString(i3);
            b.i.d.c[] cVarArrO = b.i.b.e.o(string);
            b.i.d.c[] cVarArrO2 = b.i.b.e.o(string2);
            if (cVarArrO == null && cVarArrO2 == null) {
                return null;
            }
            if (cVarArrO == null) {
                if (cVarArrO2 != null) {
                    return PropertyValuesHolder.ofObject(str, new a(), cVarArrO2);
                }
                return null;
            }
            a aVar = new a();
            if (cVarArrO2 == null) {
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, aVar, cVarArrO);
            } else {
                if (!b.i.b.e.d(cVarArrO, cVarArrO2)) {
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, aVar, cVarArrO, cVarArrO2);
            }
            return propertyValuesHolderOfObject;
        }
        d dVar = i == 3 ? d.f2216a : null;
        if (z3) {
            if (z) {
                float dimension = i4 == 5 ? typedArray.getDimension(i2, 0.0f) : typedArray.getFloat(i2, 0.0f);
                if (z2) {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, dimension, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                } else {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, dimension);
                }
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
            }
        } else {
            if (!z) {
                if (z2) {
                    if (i5 == 5) {
                        color = (int) typedArray.getDimension(i3, 0.0f);
                    } else {
                        color = d(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0);
                    }
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
                }
                if (propertyValuesHolder == null && dVar != null) {
                    propertyValuesHolder.setEvaluator(dVar);
                    return propertyValuesHolder;
                }
            }
            if (i4 == 5) {
                color2 = (int) typedArray.getDimension(i2, 0.0f);
            } else {
                color2 = d(i4) ? typedArray.getColor(i2, 0) : typedArray.getInt(i2, 0);
            }
            if (z2) {
                if (i5 == 5) {
                    color3 = (int) typedArray.getDimension(i3, 0.0f);
                } else {
                    color3 = d(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        }
        propertyValuesHolder = propertyValuesHolderOfInt;
        return propertyValuesHolder == null ? propertyValuesHolder : propertyValuesHolder;
    }

    public static boolean d(int i) {
        return i >= 28 && i <= 31;
    }

    public static ValueAnimator e(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f, XmlPullParser xmlPullParser) {
        ValueAnimator valueAnimator2;
        TypedArray typedArray;
        TypedArray typedArray2;
        ValueAnimator valueAnimator3;
        TypedArray typedArrayG = b.i.b.e.G(resources, theme, attributeSet, b.x.a.a.a.g);
        TypedArray typedArrayG2 = b.i.b.e.G(resources, theme, attributeSet, b.x.a.a.a.k);
        ValueAnimator valueAnimator4 = valueAnimator == null ? new ValueAnimator() : valueAnimator;
        long j = b.i.b.e.z(xmlPullParser, "duration") ? typedArrayG.getInt(1, 300) : 300;
        int resourceId = 0;
        long j2 = !b.i.b.e.z(xmlPullParser, "startOffset") ? 0 : typedArrayG.getInt(2, 0);
        int i = !b.i.b.e.z(xmlPullParser, "valueType") ? 4 : typedArrayG.getInt(7, 4);
        if (b.i.b.e.z(xmlPullParser, "valueFrom") && b.i.b.e.z(xmlPullParser, "valueTo")) {
            if (i == 4) {
                TypedValue typedValuePeekValue = typedArrayG.peekValue(5);
                boolean z = typedValuePeekValue != null;
                int i2 = z ? typedValuePeekValue.type : 0;
                TypedValue typedValuePeekValue2 = typedArrayG.peekValue(6);
                boolean z2 = typedValuePeekValue2 != null;
                i = ((z && d(i2)) || (z2 && d(z2 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
            }
            PropertyValuesHolder propertyValuesHolderC = c(typedArrayG, i, 5, 6, "");
            if (propertyValuesHolderC != null) {
                valueAnimator4.setValues(propertyValuesHolderC);
            }
        }
        valueAnimator4.setDuration(j);
        valueAnimator4.setStartDelay(j2);
        valueAnimator4.setRepeatCount(!b.i.b.e.z(xmlPullParser, "repeatCount") ? 0 : typedArrayG.getInt(3, 0));
        valueAnimator4.setRepeatMode(!b.i.b.e.z(xmlPullParser, "repeatMode") ? 1 : typedArrayG.getInt(4, 1));
        if (typedArrayG2 != null) {
            ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator4;
            String strT = b.i.b.e.t(typedArrayG2, xmlPullParser, "pathData", 1);
            if (strT != null) {
                String strT2 = b.i.b.e.t(typedArrayG2, xmlPullParser, "propertyXName", 2);
                String strT3 = b.i.b.e.t(typedArrayG2, xmlPullParser, "propertyYName", 3);
                if (strT2 == null && strT3 == null) {
                    throw new InflateException(typedArrayG2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path pathP = b.i.b.e.p(strT);
                float f2 = 0.5f * f;
                PathMeasure pathMeasure = new PathMeasure(pathP, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float length = 0.0f;
                do {
                    length += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(length));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(pathP, false);
                int iMin = Math.min(100, ((int) (length / f2)) + 1);
                float[] fArr = new float[iMin];
                float[] fArr2 = new float[iMin];
                float[] fArr3 = new float[2];
                float f3 = length / (iMin - 1);
                valueAnimator2 = valueAnimator4;
                typedArray = typedArrayG;
                int i3 = 0;
                float f4 = 0.0f;
                while (true) {
                    if (resourceId >= iMin) {
                        break;
                    }
                    int i4 = iMin;
                    pathMeasure2.getPosTan(f4 - ((Float) arrayList.get(i3)).floatValue(), fArr3, null);
                    fArr[resourceId] = fArr3[0];
                    fArr2[resourceId] = fArr3[1];
                    f4 += f3;
                    int i5 = i3 + 1;
                    if (i5 < arrayList.size() && f4 > ((Float) arrayList.get(i5)).floatValue()) {
                        pathMeasure2.nextContour();
                        i3 = i5;
                    }
                    resourceId++;
                    iMin = i4;
                }
                PropertyValuesHolder propertyValuesHolderOfFloat = strT2 != null ? PropertyValuesHolder.ofFloat(strT2, fArr) : null;
                PropertyValuesHolder propertyValuesHolderOfFloat2 = strT3 != null ? PropertyValuesHolder.ofFloat(strT3, fArr2) : null;
                if (propertyValuesHolderOfFloat == null) {
                    resourceId = 0;
                    objectAnimator.setValues(propertyValuesHolderOfFloat2);
                } else {
                    resourceId = 0;
                    if (propertyValuesHolderOfFloat2 == null) {
                        objectAnimator.setValues(propertyValuesHolderOfFloat);
                    } else {
                        objectAnimator.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
                    }
                }
            } else {
                valueAnimator2 = valueAnimator4;
                typedArray = typedArrayG;
                objectAnimator.setPropertyName(b.i.b.e.t(typedArrayG2, xmlPullParser, "propertyName", 0));
            }
        } else {
            valueAnimator2 = valueAnimator4;
            typedArray = typedArrayG;
        }
        if (b.i.b.e.z(xmlPullParser, "interpolator")) {
            typedArray2 = typedArray;
            resourceId = typedArray2.getResourceId(resourceId, resourceId);
        } else {
            typedArray2 = typedArray;
        }
        if (resourceId > 0) {
            valueAnimator3 = valueAnimator2;
            valueAnimator3.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
        } else {
            valueAnimator3 = valueAnimator2;
        }
        typedArray2.recycle();
        if (typedArrayG2 != null) {
            typedArrayG2.recycle();
        }
        return valueAnimator3;
    }
}
