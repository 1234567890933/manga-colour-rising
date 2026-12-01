package org.tensorflow.lite;

import d.a.a.a;
import d.a.a.h;
import java.lang.reflect.Array;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class TensorImpl implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f10908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f10909c;

    public TensorImpl(long j) {
        a aVar;
        this.f10907a = j;
        int iDtype = dtype(j);
        switch (iDtype) {
            case 1:
                aVar = a.FLOAT32;
                break;
            case 2:
                aVar = a.INT32;
                break;
            case 3:
                aVar = a.UINT8;
                break;
            case 4:
                aVar = a.INT64;
                break;
            case 5:
                aVar = a.STRING;
                break;
            case 6:
                aVar = a.BOOL;
                break;
            case 7:
                aVar = a.INT16;
                break;
            case 8:
            default:
                throw new IllegalArgumentException("DataType error: DataType " + iDtype + " is not recognized in Java.");
            case 9:
                aVar = a.INT8;
                break;
        }
        this.f10908b = aVar;
        this.f10909c = shape(j);
        shapeSignature(j);
        quantizationScale(j);
        quantizationZeroPoint(j);
    }

    public static int b(Object obj) {
        if (obj == null || !obj.getClass().isArray()) {
            return 0;
        }
        if (Array.getLength(obj) != 0) {
            return b(Array.get(obj, 0)) + 1;
        }
        throw new IllegalArgumentException("Array lengths cannot be 0.");
    }

    public static native ByteBuffer buffer(long j);

    public static native long create(long j, int i, int i2);

    public static void d(Object obj, int i, int[] iArr) {
        if (i == iArr.length) {
            return;
        }
        int length = Array.getLength(obj);
        if (iArr[i] == 0) {
            iArr[i] = length;
        } else if (iArr[i] != length) {
            throw new IllegalArgumentException(String.format("Mismatched lengths (%d and %d) in dimension %d", Integer.valueOf(iArr[i]), Integer.valueOf(length), Integer.valueOf(i)));
        }
        int i2 = i + 1;
        if (i2 == iArr.length) {
            return;
        }
        for (int i3 = 0; i3 < length; i3++) {
            d(Array.get(obj, i3), i2, iArr);
        }
    }

    public static native void delete(long j);

    public static native int dtype(long j);

    public static native boolean hasDelegateBufferHandle(long j);

    public static native String name(long j);

    public static native int numBytes(long j);

    public static native float quantizationScale(long j);

    public static native int quantizationZeroPoint(long j);

    public static native void readMultiDimensionalArray(long j, Object obj);

    public static native int[] shape(long j);

    public static native int[] shapeSignature(long j);

    public static native void writeDirectBuffer(long j, Buffer buffer);

    public static native void writeMultiDimensionalArray(long j, Object obj);

    public static native void writeScalar(long j, Object obj);

    public final ByteBuffer a() {
        return buffer(this.f10907a).order(ByteOrder.nativeOrder());
    }

    public final int[] c(Object obj) {
        int iB = b(obj);
        if (this.f10908b == a.STRING) {
            Class<?> componentType = obj.getClass();
            if (componentType.isArray()) {
                while (componentType.isArray()) {
                    componentType = componentType.getComponentType();
                }
                if (Byte.TYPE.equals(componentType)) {
                    iB--;
                }
            }
        }
        int[] iArr = new int[iB];
        d(obj, 0, iArr);
        return iArr;
    }

    public String e() {
        return name(this.f10907a);
    }

    public void f() {
        this.f10909c = shape(this.f10907a);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dc  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
    
        if (java.lang.String.class.equals(r1) != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b3, code lost:
    
        if (java.lang.String.class.equals(r1) != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b5, code lost:
    
        r1 = d.a.a.a.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b8, code lost:
    
        r1 = c.a.a.a.a.j("DataType error: cannot resolve DataType of ");
        r1.append(r6.getClass().getName());
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d2, code lost:
    
        throw new java.lang.IllegalArgumentException(r1.toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Object obj) {
        a aVar;
        if (obj instanceof ByteBuffer) {
            return;
        }
        Class<?> componentType = obj.getClass();
        if (componentType.isArray()) {
            while (componentType.isArray()) {
                componentType = componentType.getComponentType();
            }
            if (Float.TYPE.equals(componentType)) {
                aVar = a.FLOAT32;
            } else if (Integer.TYPE.equals(componentType)) {
                aVar = a.INT32;
            } else if (Short.TYPE.equals(componentType)) {
                aVar = a.INT16;
            } else if (Byte.TYPE.equals(componentType)) {
                a aVar2 = this.f10908b;
                aVar = a.STRING;
                if (aVar2 != aVar) {
                    aVar = a.UINT8;
                }
            } else if (Long.TYPE.equals(componentType)) {
                aVar = a.INT64;
            } else if (Boolean.TYPE.equals(componentType)) {
                aVar = a.BOOL;
            }
        } else if (Float.class.equals(componentType) || (obj instanceof FloatBuffer)) {
            aVar = a.FLOAT32;
        } else if (Integer.class.equals(componentType) || (obj instanceof IntBuffer)) {
            aVar = a.INT32;
        } else if (Short.class.equals(componentType) || (obj instanceof ShortBuffer)) {
            aVar = a.INT16;
        } else if (Byte.class.equals(componentType)) {
            aVar = a.UINT8;
        } else if (Long.class.equals(componentType) || (obj instanceof LongBuffer)) {
            aVar = a.INT64;
        } else if (Boolean.class.equals(componentType)) {
            aVar = a.BOOL;
        }
        if (aVar != this.f10908b && !c.d.b.b.a.B(aVar).equals(c.d.b.b.a.B(this.f10908b))) {
            throw new IllegalArgumentException(String.format("Cannot convert between a TensorFlowLite tensor with type %s and a Java object of type %s (which is compatible with the TensorFlowLite type %s).", this.f10908b, obj.getClass().getName(), aVar));
        }
    }
}
