package org.tensorflow.lite;

import d.a.a.b;
import d.a.a.c;
import d.a.a.f;
import d.a.a.g;
import d.a.a.i.a;
import java.lang.reflect.InvocationTargetException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.MappedByteBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.tensorflow.lite.annotations.UsedByReflection;
import org.tensorflow.lite.nnapi.NnApiDelegateImpl;

/* JADX INFO: loaded from: classes.dex */
public class NativeInterpreterWrapper implements AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f10899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f10900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ByteBuffer f10901e;
    public TensorImpl[] f;
    public TensorImpl[] g;
    public boolean h;
    public boolean i;

    @UsedByReflection
    private long inferenceDurationNanoseconds = -1;
    public final List<b> j = new ArrayList();
    public final List<b> k = new ArrayList();

    public NativeInterpreterWrapper(ByteBuffer byteBuffer, f.a aVar) {
        this.h = false;
        this.i = false;
        TensorFlowLite.a();
        if (byteBuffer == null || !((byteBuffer instanceof MappedByteBuffer) || (byteBuffer.isDirect() && byteBuffer.order() == ByteOrder.nativeOrder()))) {
            throw new IllegalArgumentException("Model ByteBuffer should be either a MappedByteBuffer of the model file, or a direct ByteBuffer using ByteOrder.nativeOrder() which contains bytes of model content.");
        }
        this.f10901e = byteBuffer;
        long jCreateErrorReporter = createErrorReporter(512);
        long jCreateModelWithBuffer = createModelWithBuffer(this.f10901e, jCreateErrorReporter);
        aVar = aVar == null ? new f.a() : aVar;
        this.f10898b = jCreateErrorReporter;
        this.f10900d = jCreateModelWithBuffer;
        ArrayList arrayList = new ArrayList();
        long jCreateInterpreter = createInterpreter(jCreateModelWithBuffer, jCreateErrorReporter, -1, true, arrayList);
        this.f10899c = jCreateInterpreter;
        boolean zHasUnresolvedFlexOp = hasUnresolvedFlexOp(jCreateInterpreter);
        this.i = zHasUnresolvedFlexOp;
        if (zHasUnresolvedFlexOp) {
            List listUnmodifiableList = Collections.unmodifiableList(aVar.f10825a);
            b bVar = null;
            try {
                Class<?> cls = Class.forName("org.tensorflow.lite.flex.FlexDelegate");
                Iterator it = listUnmodifiableList.iterator();
                do {
                    if (!it.hasNext()) {
                        bVar = (b) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                        break;
                    }
                } while (!cls.isInstance((b) it.next()));
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
            }
            if (bVar != null) {
                this.k.add(bVar);
                this.j.add(bVar);
            }
        }
        Iterator it2 = Collections.unmodifiableList(aVar.f10825a).iterator();
        while (it2.hasNext()) {
            this.j.add((b) it2.next());
        }
        Iterator it3 = Collections.unmodifiableList(aVar.f10826b).iterator();
        while (it3.hasNext()) {
            b bVarA = ((c) it3.next()).a(g.APPLICATION);
            this.k.add(bVarA);
            this.j.add(bVarA);
        }
        new InterpreterFactoryImpl();
        for (b bVar2 : this.j) {
            if (bVar2 instanceof a) {
                a aVar2 = (a) bVar2;
                aVar2.f10836c = new NnApiDelegateImpl(aVar2.f10835b);
                aVar2.f10837d = true;
            }
        }
        arrayList.ensureCapacity(this.j.size());
        Iterator<b> it4 = this.j.iterator();
        while (it4.hasNext()) {
            arrayList.add(Long.valueOf(it4.next().b()));
        }
        if (!arrayList.isEmpty()) {
            delete(0L, 0L, this.f10899c);
            this.f10899c = createInterpreter(jCreateModelWithBuffer, jCreateErrorReporter, -1, true, arrayList);
        }
        this.f = new TensorImpl[getInputCount(this.f10899c)];
        this.g = new TensorImpl[getOutputCount(this.f10899c)];
        allocateTensors(this.f10899c, jCreateErrorReporter);
        this.h = true;
    }

    public static native long allocateTensors(long j, long j2);

    public static native long createErrorReporter(int i);

    public static native long createInterpreter(long j, long j2, int i, boolean z, List<Long> list);

    public static native long createModelWithBuffer(ByteBuffer byteBuffer, long j);

    public static native void delete(long j, long j2, long j3);

    public static native long deleteCancellationFlag(long j);

    public static native int getInputCount(long j);

    public static native int getInputTensorIndex(long j, int i);

    public static native int getOutputCount(long j);

    public static native int getOutputTensorIndex(long j, int i);

    public static native String[] getSignatureKeys(long j);

    public static native boolean hasUnresolvedFlexOp(long j);

    public static native boolean resizeInput(long j, long j2, int i, int[] iArr, boolean z);

    public static native void run(long j, long j2);

    public TensorImpl a(int i) {
        if (i >= 0) {
            TensorImpl[] tensorImplArr = this.f;
            if (i < tensorImplArr.length) {
                TensorImpl tensorImpl = tensorImplArr[i];
                if (tensorImpl != null) {
                    return tensorImpl;
                }
                long j = this.f10899c;
                TensorImpl tensorImpl2 = new TensorImpl(TensorImpl.create(j, getInputTensorIndex(j, i), 0));
                tensorImplArr[i] = tensorImpl2;
                return tensorImpl2;
            }
        }
        throw new IllegalArgumentException(c.a.a.a.a.r("Invalid input Tensor index: ", i));
    }

    public TensorImpl c(int i) {
        if (i >= 0) {
            TensorImpl[] tensorImplArr = this.g;
            if (i < tensorImplArr.length) {
                TensorImpl tensorImpl = tensorImplArr[i];
                if (tensorImpl != null) {
                    return tensorImpl;
                }
                long j = this.f10899c;
                TensorImpl tensorImpl2 = new TensorImpl(TensorImpl.create(j, getOutputTensorIndex(j, i), 0));
                tensorImplArr[i] = tensorImpl2;
                return tensorImpl2;
            }
        }
        throw new IllegalArgumentException(c.a.a.a.a.r("Invalid output Tensor index: ", i));
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        int i = 0;
        while (true) {
            TensorImpl[] tensorImplArr = this.f;
            if (i >= tensorImplArr.length) {
                break;
            }
            if (tensorImplArr[i] != null) {
                TensorImpl tensorImpl = tensorImplArr[i];
                TensorImpl.delete(tensorImpl.f10907a);
                tensorImpl.f10907a = 0L;
                this.f[i] = null;
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            TensorImpl[] tensorImplArr2 = this.g;
            if (i2 >= tensorImplArr2.length) {
                break;
            }
            if (tensorImplArr2[i2] != null) {
                TensorImpl tensorImpl2 = tensorImplArr2[i2];
                TensorImpl.delete(tensorImpl2.f10907a);
                tensorImpl2.f10907a = 0L;
                this.g[i2] = null;
            }
            i2++;
        }
        delete(this.f10898b, this.f10900d, this.f10899c);
        deleteCancellationFlag(0L);
        this.f10898b = 0L;
        this.f10900d = 0L;
        this.f10899c = 0L;
        this.f10901e = null;
        this.h = false;
        this.j.clear();
        Iterator<b> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
        this.k.clear();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0019  */
    /* JADX WARN: Code duplicated, block: B:98:0x018f  */
    public void d(Object[] objArr, Map<Integer, Object> map) {
        boolean z;
        int[] iArr;
        this.inferenceDurationNanoseconds = -1L;
        if (objArr == null || objArr.length == 0) {
            throw new IllegalArgumentException("Input error: Inputs should not be null or empty.");
        }
        if (map == null) {
            throw new IllegalArgumentException("Input error: Outputs should not be null.");
        }
        for (int i = 0; i < objArr.length; i++) {
            TensorImpl tensorImplA = a(i);
            Object obj = objArr[i];
            if (obj == null || (obj instanceof Buffer)) {
                iArr = null;
            } else {
                tensorImplA.g(obj);
                int[] iArrC = tensorImplA.c(obj);
                if (Arrays.equals(tensorImplA.f10909c, iArrC)) {
                    iArr = null;
                } else {
                    iArr = iArrC;
                }
            }
            if (iArr != null && resizeInput(this.f10899c, this.f10898b, i, iArr, false)) {
                this.h = false;
                TensorImpl[] tensorImplArr = this.f;
                if (tensorImplArr[i] != null) {
                    tensorImplArr[i].f();
                }
            }
        }
        if (this.h) {
            z = false;
        } else {
            this.h = true;
            allocateTensors(this.f10899c, this.f10898b);
            for (TensorImpl tensorImpl : this.g) {
                if (tensorImpl != null) {
                    tensorImpl.f();
                }
            }
            z = true;
        }
        for (int i2 = 0; i2 < objArr.length; i2++) {
            TensorImpl tensorImplA2 = a(i2);
            Object obj2 = objArr[i2];
            if (obj2 != null) {
                tensorImplA2.g(obj2);
                boolean z2 = obj2 instanceof Buffer;
                if (z2) {
                    Buffer buffer = (Buffer) obj2;
                    int iNumBytes = TensorImpl.numBytes(tensorImplA2.f10907a);
                    int iCapacity = obj2 instanceof ByteBuffer ? buffer.capacity() : buffer.capacity() * tensorImplA2.f10908b.d();
                    if (iNumBytes != iCapacity) {
                        throw new IllegalArgumentException(String.format("Cannot copy to a TensorFlowLite tensor (%s) with %d bytes from a Java Buffer with %d bytes.", tensorImplA2.e(), Integer.valueOf(iNumBytes), Integer.valueOf(iCapacity)));
                    }
                } else {
                    int[] iArrC2 = tensorImplA2.c(obj2);
                    if (!Arrays.equals(iArrC2, tensorImplA2.f10909c)) {
                        throw new IllegalArgumentException(String.format("Cannot copy to a TensorFlowLite tensor (%s) with shape %s from a Java object with shape %s.", tensorImplA2.e(), Arrays.toString(tensorImplA2.f10909c), Arrays.toString(iArrC2)));
                    }
                }
                if (z2) {
                    Buffer buffer2 = (Buffer) obj2;
                    if (buffer2 instanceof ByteBuffer) {
                        ByteBuffer byteBuffer = (ByteBuffer) buffer2;
                        if (byteBuffer.isDirect() && byteBuffer.order() == ByteOrder.nativeOrder()) {
                            TensorImpl.writeDirectBuffer(tensorImplA2.f10907a, buffer2);
                        } else {
                            tensorImplA2.a().put(byteBuffer);
                        }
                    } else if (buffer2 instanceof LongBuffer) {
                        LongBuffer longBuffer = (LongBuffer) buffer2;
                        if (longBuffer.isDirect() && longBuffer.order() == ByteOrder.nativeOrder()) {
                            TensorImpl.writeDirectBuffer(tensorImplA2.f10907a, buffer2);
                        } else {
                            tensorImplA2.a().asLongBuffer().put(longBuffer);
                        }
                    } else if (buffer2 instanceof FloatBuffer) {
                        FloatBuffer floatBuffer = (FloatBuffer) buffer2;
                        if (floatBuffer.isDirect() && floatBuffer.order() == ByteOrder.nativeOrder()) {
                            TensorImpl.writeDirectBuffer(tensorImplA2.f10907a, buffer2);
                        } else {
                            tensorImplA2.a().asFloatBuffer().put(floatBuffer);
                        }
                    } else if (buffer2 instanceof IntBuffer) {
                        IntBuffer intBuffer = (IntBuffer) buffer2;
                        if (intBuffer.isDirect() && intBuffer.order() == ByteOrder.nativeOrder()) {
                            TensorImpl.writeDirectBuffer(tensorImplA2.f10907a, buffer2);
                        } else {
                            tensorImplA2.a().asIntBuffer().put(intBuffer);
                        }
                    } else {
                        if (!(buffer2 instanceof ShortBuffer)) {
                            throw new IllegalArgumentException("Unexpected input buffer type: " + buffer2);
                        }
                        ShortBuffer shortBuffer = (ShortBuffer) buffer2;
                        if (shortBuffer.isDirect() && shortBuffer.order() == ByteOrder.nativeOrder()) {
                            TensorImpl.writeDirectBuffer(tensorImplA2.f10907a, buffer2);
                        } else {
                            tensorImplA2.a().asShortBuffer().put(shortBuffer);
                        }
                    }
                } else if (!(tensorImplA2.f10908b == d.a.a.a.STRING && tensorImplA2.f10909c.length == 0) && obj2.getClass().isArray()) {
                    TensorImpl.writeMultiDimensionalArray(tensorImplA2.f10907a, obj2);
                } else {
                    TensorImpl.writeScalar(tensorImplA2.f10907a, obj2);
                }
            } else if (!TensorImpl.hasDelegateBufferHandle(tensorImplA2.f10907a)) {
                throw new IllegalArgumentException("Null inputs are allowed only if the Tensor is bound to a buffer handle.");
            }
        }
        long jNanoTime = System.nanoTime();
        run(this.f10899c, this.f10898b);
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        if (z) {
            for (TensorImpl tensorImpl2 : this.g) {
                if (tensorImpl2 != null) {
                    tensorImpl2.f();
                }
            }
        }
        for (Map.Entry<Integer, Object> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                TensorImpl tensorImplC = c(entry.getKey().intValue());
                Object value = entry.getValue();
                if (value != null) {
                    tensorImplC.g(value);
                    boolean z3 = value instanceof Buffer;
                    if (z3) {
                        Buffer buffer3 = (Buffer) value;
                        int iNumBytes2 = TensorImpl.numBytes(tensorImplC.f10907a);
                        int iCapacity2 = value instanceof ByteBuffer ? buffer3.capacity() : buffer3.capacity() * tensorImplC.f10908b.d();
                        if (iNumBytes2 > iCapacity2) {
                            throw new IllegalArgumentException(String.format("Cannot copy from a TensorFlowLite tensor (%s) with %d bytes to a Java Buffer with %d bytes.", tensorImplC.e(), Integer.valueOf(iNumBytes2), Integer.valueOf(iCapacity2)));
                        }
                    } else {
                        int[] iArrC3 = tensorImplC.c(value);
                        if (!Arrays.equals(iArrC3, tensorImplC.f10909c)) {
                            throw new IllegalArgumentException(String.format("Cannot copy from a TensorFlowLite tensor (%s) with shape %s to a Java object with shape %s.", tensorImplC.e(), Arrays.toString(tensorImplC.f10909c), Arrays.toString(iArrC3)));
                        }
                    }
                    if (z3) {
                        Buffer buffer4 = (Buffer) value;
                        if (buffer4 instanceof ByteBuffer) {
                            ((ByteBuffer) buffer4).put(tensorImplC.a());
                        } else if (buffer4 instanceof FloatBuffer) {
                            ((FloatBuffer) buffer4).put(tensorImplC.a().asFloatBuffer());
                        } else if (buffer4 instanceof LongBuffer) {
                            ((LongBuffer) buffer4).put(tensorImplC.a().asLongBuffer());
                        } else if (buffer4 instanceof IntBuffer) {
                            ((IntBuffer) buffer4).put(tensorImplC.a().asIntBuffer());
                        } else {
                            if (!(buffer4 instanceof ShortBuffer)) {
                                throw new IllegalArgumentException("Unexpected output buffer type: " + buffer4);
                            }
                            ((ShortBuffer) buffer4).put(tensorImplC.a().asShortBuffer());
                        }
                    } else {
                        TensorImpl.readMultiDimensionalArray(tensorImplC.f10907a, value);
                    }
                } else if (!TensorImpl.hasDelegateBufferHandle(tensorImplC.f10907a)) {
                    throw new IllegalArgumentException("Null outputs are allowed only if the Tensor is bound to a buffer handle.");
                }
            }
        }
        this.inferenceDurationNanoseconds = jNanoTime2;
    }
}
