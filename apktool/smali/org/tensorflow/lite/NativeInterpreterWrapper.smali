.class public Lorg/tensorflow/lite/NativeInterpreterWrapper;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public b:J

.field public c:J

.field public d:J

.field public e:Ljava/nio/ByteBuffer;

.field public f:[Lorg/tensorflow/lite/TensorImpl;

.field public g:[Lorg/tensorflow/lite/TensorImpl;

.field public h:Z

.field public i:Z

.field private inferenceDurationNanoseconds:J
    .annotation build Lorg/tensorflow/lite/annotations/UsedByReflection;
    .end annotation
.end field

.field public final j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ld/a/a/b;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ld/a/a/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/nio/ByteBuffer;Ld/a/a/f$a;)V
    .locals 13

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->inferenceDurationNanoseconds:J

    const/4 v0, 0x0

    iput-boolean v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->h:Z

    iput-boolean v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->i:Z

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->j:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->k:Ljava/util/List;

    invoke-static {}, Lorg/tensorflow/lite/TensorFlowLite;->a()V

    if-eqz p1, :cond_b

    instance-of v1, p1, Ljava/nio/MappedByteBuffer;

    if-nez v1, :cond_0

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->isDirect()Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    move-result-object v1

    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    move-result-object v2

    if-ne v1, v2, :cond_b

    :cond_0
    iput-object p1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->e:Ljava/nio/ByteBuffer;

    const/16 p1, 0x200

    invoke-static {p1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->createErrorReporter(I)J

    move-result-wide v8

    iget-object p1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->e:Ljava/nio/ByteBuffer;

    invoke-static {p1, v8, v9}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->createModelWithBuffer(Ljava/nio/ByteBuffer;J)J

    move-result-wide v10

    if-nez p2, :cond_1

    .line 1
    new-instance p2, Ld/a/a/f$a;

    invoke-direct {p2}, Ld/a/a/f$a;-><init>()V

    :cond_1
    iput-wide v8, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->b:J

    iput-wide v10, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->d:J

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    const/4 v5, -0x1

    const/4 v6, 0x1

    move-wide v1, v10

    move-wide v3, v8

    move-object v7, p1

    invoke-static/range {v1 .. v7}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->createInterpreter(JJIZLjava/util/List;)J

    move-result-wide v1

    iput-wide v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    invoke-static {v1, v2}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->hasUnresolvedFlexOp(J)Z

    move-result v1

    iput-boolean v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->i:Z

    if-eqz v1, :cond_4

    .line 2
    iget-object v1, p2, Ld/a/a/e$a;->a:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "org.tensorflow.lite.flex.FlexDelegate"

    .line 3
    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ld/a/a/b;

    invoke-virtual {v3, v4}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_0

    :cond_3
    new-array v1, v0, [Ljava/lang/Class;

    invoke-virtual {v3, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v1

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {v1, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld/a/a/b;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v2, v0

    :catch_0
    :goto_0
    if-eqz v2, :cond_4

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->k:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->j:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    :cond_4
    iget-object v0, p2, Ld/a/a/e$a;->a:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    .line 6
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld/a/a/b;

    iget-object v2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->j:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 7
    :cond_5
    iget-object p2, p2, Ld/a/a/e$a;->b:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    .line 8
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld/a/a/c;

    sget-object v1, Ld/a/a/g;->b:Ld/a/a/g;

    invoke-interface {v0, v1}, Ld/a/a/c;->a(Ld/a/a/g;)Ld/a/a/b;

    move-result-object v0

    iget-object v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->k:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->j:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 9
    :cond_6
    new-instance p2, Lorg/tensorflow/lite/InterpreterFactoryImpl;

    invoke-direct {p2}, Lorg/tensorflow/lite/InterpreterFactoryImpl;-><init>()V

    iget-object p2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->j:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_7
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v12, 0x1

    if-eqz v0, :cond_8

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld/a/a/b;

    instance-of v1, v0, Ld/a/a/i/a;

    if-eqz v1, :cond_7

    check-cast v0, Ld/a/a/i/a;

    .line 10
    iget-object v1, v0, Ld/a/a/i/a;->b:Ld/a/a/i/a$a;

    .line 11
    new-instance v2, Lorg/tensorflow/lite/nnapi/NnApiDelegateImpl;

    invoke-direct {v2, v1}, Lorg/tensorflow/lite/nnapi/NnApiDelegateImpl;-><init>(Ld/a/a/i/a$a;)V

    .line 12
    iput-object v2, v0, Ld/a/a/i/a;->c:Ld/a/a/i/a$b;

    iput-boolean v12, v0, Ld/a/a/i/a;->d:Z

    goto :goto_3

    .line 13
    :cond_8
    iget-object p2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->j:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->ensureCapacity(I)V

    iget-object p2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->j:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld/a/a/b;

    invoke-interface {v0}, Ld/a/a/b;->b()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_9
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_a

    const-wide/16 v0, 0x0

    const-wide/16 v2, 0x0

    iget-wide v4, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    invoke-static/range {v0 .. v5}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->delete(JJJ)V

    const/4 v5, -0x1

    const/4 v6, 0x1

    move-wide v1, v10

    move-wide v3, v8

    move-object v7, p1

    invoke-static/range {v1 .. v7}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->createInterpreter(JJIZLjava/util/List;)J

    move-result-wide p1

    iput-wide p1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    :cond_a
    iget-wide p1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    invoke-static {p1, p2}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->getInputCount(J)I

    move-result p1

    new-array p1, p1, [Lorg/tensorflow/lite/TensorImpl;

    iput-object p1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->f:[Lorg/tensorflow/lite/TensorImpl;

    iget-wide p1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    invoke-static {p1, p2}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->getOutputCount(J)I

    move-result p1

    new-array p1, p1, [Lorg/tensorflow/lite/TensorImpl;

    iput-object p1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->g:[Lorg/tensorflow/lite/TensorImpl;

    iget-wide p1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    invoke-static {p1, p2, v8, v9}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->allocateTensors(JJ)J

    iput-boolean v12, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->h:Z

    return-void

    .line 14
    :cond_b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Model ByteBuffer should be either a MappedByteBuffer of the model file, or a direct ByteBuffer using ByteOrder.nativeOrder() which contains bytes of model content."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static native allocateTensors(JJ)J
.end method

.method public static native createErrorReporter(I)J
.end method

.method public static native createInterpreter(JJIZLjava/util/List;)J
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJIZ",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)J"
        }
    .end annotation
.end method

.method public static native createModelWithBuffer(Ljava/nio/ByteBuffer;J)J
.end method

.method public static native delete(JJJ)V
.end method

.method public static native deleteCancellationFlag(J)J
.end method

.method public static native getInputCount(J)I
.end method

.method public static native getInputTensorIndex(JI)I
.end method

.method public static native getOutputCount(J)I
.end method

.method public static native getOutputTensorIndex(JI)I
.end method

.method public static native getSignatureKeys(J)[Ljava/lang/String;
.end method

.method public static native hasUnresolvedFlexOp(J)Z
.end method

.method public static native resizeInput(JJI[IZ)Z
.end method

.method public static native run(JJ)V
.end method


# virtual methods
.method public a(I)Lorg/tensorflow/lite/TensorImpl;
    .locals 6

    if-ltz p1, :cond_1

    iget-object v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->f:[Lorg/tensorflow/lite/TensorImpl;

    array-length v1, v0

    if-ge p1, v1, :cond_1

    aget-object v1, v0, p1

    if-nez v1, :cond_0

    iget-wide v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    invoke-static {v1, v2, p1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->getInputTensorIndex(JI)I

    move-result v3

    .line 1
    new-instance v4, Lorg/tensorflow/lite/TensorImpl;

    const/4 v5, 0x0

    invoke-static {v1, v2, v3, v5}, Lorg/tensorflow/lite/TensorImpl;->create(JII)J

    move-result-wide v1

    invoke-direct {v4, v1, v2}, Lorg/tensorflow/lite/TensorImpl;-><init>(J)V

    .line 2
    aput-object v4, v0, p1

    move-object v1, v4

    :cond_0
    return-object v1

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Invalid input Tensor index: "

    invoke-static {v1, p1}, Lc/a/a/a/a;->r(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public c(I)Lorg/tensorflow/lite/TensorImpl;
    .locals 6

    if-ltz p1, :cond_1

    iget-object v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->g:[Lorg/tensorflow/lite/TensorImpl;

    array-length v1, v0

    if-ge p1, v1, :cond_1

    aget-object v1, v0, p1

    if-nez v1, :cond_0

    iget-wide v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    invoke-static {v1, v2, p1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->getOutputTensorIndex(JI)I

    move-result v3

    .line 1
    new-instance v4, Lorg/tensorflow/lite/TensorImpl;

    const/4 v5, 0x0

    invoke-static {v1, v2, v3, v5}, Lorg/tensorflow/lite/TensorImpl;->create(JII)J

    move-result-wide v1

    invoke-direct {v4, v1, v2}, Lorg/tensorflow/lite/TensorImpl;-><init>(J)V

    .line 2
    aput-object v4, v0, p1

    move-object v1, v4

    :cond_0
    return-object v1

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Invalid output Tensor index: "

    invoke-static {v1, p1}, Lc/a/a/a/a;->r(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public close()V
    .locals 13

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget-object v2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->f:[Lorg/tensorflow/lite/TensorImpl;

    array-length v3, v2

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    if-ge v1, v3, :cond_1

    aget-object v3, v2, v1

    if-eqz v3, :cond_0

    aget-object v2, v2, v1

    .line 1
    iget-wide v7, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    invoke-static {v7, v8}, Lorg/tensorflow/lite/TensorImpl;->delete(J)V

    iput-wide v5, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 2
    iget-object v2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->f:[Lorg/tensorflow/lite/TensorImpl;

    aput-object v4, v2, v1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    move v1, v0

    :goto_1
    iget-object v2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->g:[Lorg/tensorflow/lite/TensorImpl;

    array-length v3, v2

    if-ge v1, v3, :cond_3

    aget-object v3, v2, v1

    if-eqz v3, :cond_2

    aget-object v2, v2, v1

    .line 3
    iget-wide v7, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    invoke-static {v7, v8}, Lorg/tensorflow/lite/TensorImpl;->delete(J)V

    iput-wide v5, v2, Lorg/tensorflow/lite/TensorImpl;->a:J

    .line 4
    iget-object v2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->g:[Lorg/tensorflow/lite/TensorImpl;

    aput-object v4, v2, v1

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_3
    iget-wide v7, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->b:J

    iget-wide v9, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->d:J

    iget-wide v11, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    invoke-static/range {v7 .. v12}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->delete(JJJ)V

    invoke-static {v5, v6}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->deleteCancellationFlag(J)J

    iput-wide v5, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->b:J

    iput-wide v5, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->d:J

    iput-wide v5, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    iput-object v4, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->e:Ljava/nio/ByteBuffer;

    iput-boolean v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->h:Z

    iget-object v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->j:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->k:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld/a/a/b;

    invoke-interface {v1}, Ld/a/a/b;->close()V

    goto :goto_2

    :cond_4
    iget-object v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->k:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    return-void
.end method

.method public d([Ljava/lang/Object;Ljava/util/Map;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Object;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->inferenceDurationNanoseconds:J

    if-eqz p1, :cond_2d

    array-length v0, p1

    if-eqz v0, :cond_2d

    if-eqz p2, :cond_2c

    const/4 v0, 0x0

    move v8, v0

    :goto_0
    array-length v1, p1

    if-ge v8, v1, :cond_4

    invoke-virtual {p0, v8}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->a(I)Lorg/tensorflow/lite/TensorImpl;

    move-result-object v1

    aget-object v2, p1, v8

    const/4 v3, 0x0

    if-nez v2, :cond_0

    :goto_1
    move-object v6, v3

    goto :goto_2

    .line 1
    :cond_0
    instance-of v4, v2, Ljava/nio/Buffer;

    if-eqz v4, :cond_1

    goto :goto_1

    .line 2
    :cond_1
    invoke-virtual {v1, v2}, Lorg/tensorflow/lite/TensorImpl;->g(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Lorg/tensorflow/lite/TensorImpl;->c(Ljava/lang/Object;)[I

    move-result-object v2

    iget-object v1, v1, Lorg/tensorflow/lite/TensorImpl;->c:[I

    invoke-static {v1, v2}, Ljava/util/Arrays;->equals([I[I)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    move-object v6, v2

    :goto_2
    if-eqz v6, :cond_3

    .line 3
    iget-wide v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    iget-wide v3, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->b:J

    const/4 v7, 0x0

    move v5, v8

    invoke-static/range {v1 .. v7}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->resizeInput(JJI[IZ)Z

    move-result v1

    if-eqz v1, :cond_3

    iput-boolean v0, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->h:Z

    iget-object v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->f:[Lorg/tensorflow/lite/TensorImpl;

    aget-object v2, v1, v8

    if-eqz v2, :cond_3

    aget-object v1, v1, v8

    invoke-virtual {v1}, Lorg/tensorflow/lite/TensorImpl;->f()V

    :cond_3
    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    .line 4
    :cond_4
    iget-boolean v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->h:Z

    const/4 v2, 0x1

    if-eqz v1, :cond_5

    move v1, v0

    goto :goto_4

    :cond_5
    iput-boolean v2, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->h:Z

    iget-wide v3, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    iget-wide v5, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->b:J

    invoke-static {v3, v4, v5, v6}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->allocateTensors(JJ)J

    iget-object v1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->g:[Lorg/tensorflow/lite/TensorImpl;

    array-length v3, v1

    move v4, v0

    :goto_3
    if-ge v4, v3, :cond_7

    aget-object v5, v1, v4

    if-eqz v5, :cond_6

    invoke-virtual {v5}, Lorg/tensorflow/lite/TensorImpl;->f()V

    :cond_6
    add-int/lit8 v4, v4, 0x1

    goto :goto_3

    :cond_7
    move v1, v2

    :goto_4
    move v3, v0

    .line 5
    :goto_5
    array-length v4, p1

    const/4 v5, 0x3

    const/4 v6, 0x2

    if-ge v3, v4, :cond_1b

    invoke-virtual {p0, v3}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->a(I)Lorg/tensorflow/lite/TensorImpl;

    move-result-object v4

    aget-object v7, p1, v3

    if-nez v7, :cond_9

    .line 6
    iget-wide v4, v4, Lorg/tensorflow/lite/TensorImpl;->a:J

    invoke-static {v4, v5}, Lorg/tensorflow/lite/TensorImpl;->hasDelegateBufferHandle(J)Z

    move-result v4

    if-eqz v4, :cond_8

    goto/16 :goto_a

    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Null inputs are allowed only if the Tensor is bound to a buffer handle."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_9
    invoke-virtual {v4, v7}, Lorg/tensorflow/lite/TensorImpl;->g(Ljava/lang/Object;)V

    .line 7
    instance-of v8, v7, Ljava/nio/Buffer;

    if-eqz v8, :cond_c

    .line 8
    move-object v9, v7

    check-cast v9, Ljava/nio/Buffer;

    .line 9
    iget-wide v10, v4, Lorg/tensorflow/lite/TensorImpl;->a:J

    invoke-static {v10, v11}, Lorg/tensorflow/lite/TensorImpl;->numBytes(J)I

    move-result v10

    .line 10
    instance-of v11, v7, Ljava/nio/ByteBuffer;

    if-eqz v11, :cond_a

    .line 11
    invoke-virtual {v9}, Ljava/nio/Buffer;->capacity()I

    move-result v9

    goto :goto_6

    :cond_a
    invoke-virtual {v9}, Ljava/nio/Buffer;->capacity()I

    move-result v9

    iget-object v11, v4, Lorg/tensorflow/lite/TensorImpl;->b:Ld/a/a/a;

    invoke-virtual {v11}, Ld/a/a/a;->d()I

    move-result v11

    mul-int/2addr v9, v11

    :goto_6
    if-ne v10, v9, :cond_b

    goto :goto_7

    :cond_b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-array p2, v5, [Ljava/lang/Object;

    invoke-virtual {v4}, Lorg/tensorflow/lite/TensorImpl;->e()Ljava/lang/String;

    move-result-object v1

    aput-object v1, p2, v0

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    aput-object v0, p2, v2

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    aput-object v0, p2, v6

    const-string v0, "Cannot copy to a TensorFlowLite tensor (%s) with %d bytes from a Java Buffer with %d bytes."

    invoke-static {v0, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    invoke-virtual {v4, v7}, Lorg/tensorflow/lite/TensorImpl;->c(Ljava/lang/Object;)[I

    move-result-object v9

    iget-object v10, v4, Lorg/tensorflow/lite/TensorImpl;->c:[I

    invoke-static {v9, v10}, Ljava/util/Arrays;->equals([I[I)Z

    move-result v10

    if-eqz v10, :cond_1a

    :goto_7
    if-eqz v8, :cond_17

    .line 12
    check-cast v7, Ljava/nio/Buffer;

    .line 13
    instance-of v5, v7, Ljava/nio/ByteBuffer;

    if-eqz v5, :cond_e

    move-object v5, v7

    check-cast v5, Ljava/nio/ByteBuffer;

    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->isDirect()Z

    move-result v6

    if-eqz v6, :cond_d

    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    move-result-object v6

    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    move-result-object v8

    if-ne v6, v8, :cond_d

    goto/16 :goto_8

    :cond_d
    invoke-virtual {v4}, Lorg/tensorflow/lite/TensorImpl;->a()Ljava/nio/ByteBuffer;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    goto/16 :goto_a

    :cond_e
    instance-of v5, v7, Ljava/nio/LongBuffer;

    if-eqz v5, :cond_10

    move-object v5, v7

    check-cast v5, Ljava/nio/LongBuffer;

    invoke-virtual {v5}, Ljava/nio/LongBuffer;->isDirect()Z

    move-result v6

    if-eqz v6, :cond_f

    invoke-virtual {v5}, Ljava/nio/LongBuffer;->order()Ljava/nio/ByteOrder;

    move-result-object v6

    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    move-result-object v8

    if-ne v6, v8, :cond_f

    goto/16 :goto_8

    :cond_f
    invoke-virtual {v4}, Lorg/tensorflow/lite/TensorImpl;->a()Ljava/nio/ByteBuffer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->asLongBuffer()Ljava/nio/LongBuffer;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/nio/LongBuffer;->put(Ljava/nio/LongBuffer;)Ljava/nio/LongBuffer;

    goto/16 :goto_a

    :cond_10
    instance-of v5, v7, Ljava/nio/FloatBuffer;

    if-eqz v5, :cond_12

    move-object v5, v7

    check-cast v5, Ljava/nio/FloatBuffer;

    invoke-virtual {v5}, Ljava/nio/FloatBuffer;->isDirect()Z

    move-result v6

    if-eqz v6, :cond_11

    invoke-virtual {v5}, Ljava/nio/FloatBuffer;->order()Ljava/nio/ByteOrder;

    move-result-object v6

    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    move-result-object v8

    if-ne v6, v8, :cond_11

    goto :goto_8

    :cond_11
    invoke-virtual {v4}, Lorg/tensorflow/lite/TensorImpl;->a()Ljava/nio/ByteBuffer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/nio/FloatBuffer;->put(Ljava/nio/FloatBuffer;)Ljava/nio/FloatBuffer;

    goto/16 :goto_a

    :cond_12
    instance-of v5, v7, Ljava/nio/IntBuffer;

    if-eqz v5, :cond_14

    move-object v5, v7

    check-cast v5, Ljava/nio/IntBuffer;

    invoke-virtual {v5}, Ljava/nio/IntBuffer;->isDirect()Z

    move-result v6

    if-eqz v6, :cond_13

    invoke-virtual {v5}, Ljava/nio/IntBuffer;->order()Ljava/nio/ByteOrder;

    move-result-object v6

    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    move-result-object v8

    if-ne v6, v8, :cond_13

    goto :goto_8

    :cond_13
    invoke-virtual {v4}, Lorg/tensorflow/lite/TensorImpl;->a()Ljava/nio/ByteBuffer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->asIntBuffer()Ljava/nio/IntBuffer;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/nio/IntBuffer;->put(Ljava/nio/IntBuffer;)Ljava/nio/IntBuffer;

    goto :goto_a

    :cond_14
    instance-of v5, v7, Ljava/nio/ShortBuffer;

    if-eqz v5, :cond_16

    move-object v5, v7

    check-cast v5, Ljava/nio/ShortBuffer;

    invoke-virtual {v5}, Ljava/nio/ShortBuffer;->isDirect()Z

    move-result v6

    if-eqz v6, :cond_15

    invoke-virtual {v5}, Ljava/nio/ShortBuffer;->order()Ljava/nio/ByteOrder;

    move-result-object v6

    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    move-result-object v8

    if-ne v6, v8, :cond_15

    :goto_8
    iget-wide v4, v4, Lorg/tensorflow/lite/TensorImpl;->a:J

    invoke-static {v4, v5, v7}, Lorg/tensorflow/lite/TensorImpl;->writeDirectBuffer(JLjava/nio/Buffer;)V

    goto :goto_a

    :cond_15
    invoke-virtual {v4}, Lorg/tensorflow/lite/TensorImpl;->a()Ljava/nio/ByteBuffer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->asShortBuffer()Ljava/nio/ShortBuffer;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/nio/ShortBuffer;->put(Ljava/nio/ShortBuffer;)Ljava/nio/ShortBuffer;

    goto :goto_a

    :cond_16
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Unexpected input buffer type: "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 14
    :cond_17
    iget-object v5, v4, Lorg/tensorflow/lite/TensorImpl;->b:Ld/a/a/a;

    sget-object v6, Ld/a/a/a;->f:Ld/a/a/a;

    if-ne v5, v6, :cond_18

    iget-object v5, v4, Lorg/tensorflow/lite/TensorImpl;->c:[I

    array-length v5, v5

    if-nez v5, :cond_18

    goto :goto_9

    :cond_18
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Class;->isArray()Z

    move-result v5

    if-eqz v5, :cond_19

    iget-wide v4, v4, Lorg/tensorflow/lite/TensorImpl;->a:J

    invoke-static {v4, v5, v7}, Lorg/tensorflow/lite/TensorImpl;->writeMultiDimensionalArray(JLjava/lang/Object;)V

    goto :goto_a

    :cond_19
    :goto_9
    iget-wide v4, v4, Lorg/tensorflow/lite/TensorImpl;->a:J

    invoke-static {v4, v5, v7}, Lorg/tensorflow/lite/TensorImpl;->writeScalar(JLjava/lang/Object;)V

    :goto_a
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_5

    .line 15
    :cond_1a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-array p2, v5, [Ljava/lang/Object;

    invoke-virtual {v4}, Lorg/tensorflow/lite/TensorImpl;->e()Ljava/lang/String;

    move-result-object v1

    aput-object v1, p2, v0

    iget-object v0, v4, Lorg/tensorflow/lite/TensorImpl;->c:[I

    invoke-static {v0}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    move-result-object v0

    aput-object v0, p2, v2

    invoke-static {v9}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    move-result-object v0

    aput-object v0, p2, v6

    const-string v0, "Cannot copy to a TensorFlowLite tensor (%s) with shape %s from a Java object with shape %s."

    invoke-static {v0, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 16
    :cond_1b
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v3

    iget-wide v7, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    iget-wide v9, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->b:J

    invoke-static {v7, v8, v9, v10}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->run(JJ)V

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v7

    sub-long/2addr v7, v3

    if-eqz v1, :cond_1d

    iget-object p1, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->g:[Lorg/tensorflow/lite/TensorImpl;

    array-length v1, p1

    move v3, v0

    :goto_b
    if-ge v3, v1, :cond_1d

    aget-object v4, p1, v3

    if-eqz v4, :cond_1c

    invoke-virtual {v4}, Lorg/tensorflow/lite/TensorImpl;->f()V

    :cond_1c
    add-int/lit8 v3, v3, 0x1

    goto :goto_b

    :cond_1d
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1e
    :goto_c
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_2b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Map$Entry;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_1e

    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p0, v1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c(I)Lorg/tensorflow/lite/TensorImpl;

    move-result-object v1

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_20

    .line 17
    iget-wide v3, v1, Lorg/tensorflow/lite/TensorImpl;->a:J

    invoke-static {v3, v4}, Lorg/tensorflow/lite/TensorImpl;->hasDelegateBufferHandle(J)Z

    move-result p2

    if-eqz p2, :cond_1f

    goto :goto_c

    :cond_1f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Null outputs are allowed only if the Tensor is bound to a buffer handle."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_20
    invoke-virtual {v1, p2}, Lorg/tensorflow/lite/TensorImpl;->g(Ljava/lang/Object;)V

    .line 18
    instance-of v3, p2, Ljava/nio/Buffer;

    if-eqz v3, :cond_23

    .line 19
    move-object v4, p2

    check-cast v4, Ljava/nio/Buffer;

    .line 20
    iget-wide v9, v1, Lorg/tensorflow/lite/TensorImpl;->a:J

    invoke-static {v9, v10}, Lorg/tensorflow/lite/TensorImpl;->numBytes(J)I

    move-result v9

    .line 21
    instance-of v10, p2, Ljava/nio/ByteBuffer;

    if-eqz v10, :cond_21

    .line 22
    invoke-virtual {v4}, Ljava/nio/Buffer;->capacity()I

    move-result v4

    goto :goto_d

    :cond_21
    invoke-virtual {v4}, Ljava/nio/Buffer;->capacity()I

    move-result v4

    iget-object v10, v1, Lorg/tensorflow/lite/TensorImpl;->b:Ld/a/a/a;

    invoke-virtual {v10}, Ld/a/a/a;->d()I

    move-result v10

    mul-int/2addr v4, v10

    :goto_d
    if-gt v9, v4, :cond_22

    goto :goto_e

    :cond_22
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-array p2, v5, [Ljava/lang/Object;

    invoke-virtual {v1}, Lorg/tensorflow/lite/TensorImpl;->e()Ljava/lang/String;

    move-result-object v1

    aput-object v1, p2, v0

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    aput-object v0, p2, v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    aput-object v0, p2, v6

    const-string v0, "Cannot copy from a TensorFlowLite tensor (%s) with %d bytes to a Java Buffer with %d bytes."

    invoke-static {v0, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_23
    invoke-virtual {v1, p2}, Lorg/tensorflow/lite/TensorImpl;->c(Ljava/lang/Object;)[I

    move-result-object v4

    iget-object v9, v1, Lorg/tensorflow/lite/TensorImpl;->c:[I

    invoke-static {v4, v9}, Ljava/util/Arrays;->equals([I[I)Z

    move-result v9

    if-eqz v9, :cond_2a

    :goto_e
    if-eqz v3, :cond_29

    .line 23
    check-cast p2, Ljava/nio/Buffer;

    .line 24
    instance-of v3, p2, Ljava/nio/ByteBuffer;

    if-eqz v3, :cond_24

    check-cast p2, Ljava/nio/ByteBuffer;

    invoke-virtual {v1}, Lorg/tensorflow/lite/TensorImpl;->a()Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    goto/16 :goto_c

    :cond_24
    instance-of v3, p2, Ljava/nio/FloatBuffer;

    if-eqz v3, :cond_25

    check-cast p2, Ljava/nio/FloatBuffer;

    invoke-virtual {v1}, Lorg/tensorflow/lite/TensorImpl;->a()Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/nio/FloatBuffer;->put(Ljava/nio/FloatBuffer;)Ljava/nio/FloatBuffer;

    goto/16 :goto_c

    :cond_25
    instance-of v3, p2, Ljava/nio/LongBuffer;

    if-eqz v3, :cond_26

    check-cast p2, Ljava/nio/LongBuffer;

    invoke-virtual {v1}, Lorg/tensorflow/lite/TensorImpl;->a()Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->asLongBuffer()Ljava/nio/LongBuffer;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/nio/LongBuffer;->put(Ljava/nio/LongBuffer;)Ljava/nio/LongBuffer;

    goto/16 :goto_c

    :cond_26
    instance-of v3, p2, Ljava/nio/IntBuffer;

    if-eqz v3, :cond_27

    check-cast p2, Ljava/nio/IntBuffer;

    invoke-virtual {v1}, Lorg/tensorflow/lite/TensorImpl;->a()Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->asIntBuffer()Ljava/nio/IntBuffer;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/nio/IntBuffer;->put(Ljava/nio/IntBuffer;)Ljava/nio/IntBuffer;

    goto/16 :goto_c

    :cond_27
    instance-of v3, p2, Ljava/nio/ShortBuffer;

    if-eqz v3, :cond_28

    check-cast p2, Ljava/nio/ShortBuffer;

    invoke-virtual {v1}, Lorg/tensorflow/lite/TensorImpl;->a()Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->asShortBuffer()Ljava/nio/ShortBuffer;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/nio/ShortBuffer;->put(Ljava/nio/ShortBuffer;)Ljava/nio/ShortBuffer;

    goto/16 :goto_c

    :cond_28
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unexpected output buffer type: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 25
    :cond_29
    iget-wide v3, v1, Lorg/tensorflow/lite/TensorImpl;->a:J

    invoke-static {v3, v4, p2}, Lorg/tensorflow/lite/TensorImpl;->readMultiDimensionalArray(JLjava/lang/Object;)V

    goto/16 :goto_c

    .line 26
    :cond_2a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-array p2, v5, [Ljava/lang/Object;

    invoke-virtual {v1}, Lorg/tensorflow/lite/TensorImpl;->e()Ljava/lang/String;

    move-result-object v3

    aput-object v3, p2, v0

    iget-object v0, v1, Lorg/tensorflow/lite/TensorImpl;->c:[I

    invoke-static {v0}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    move-result-object v0

    aput-object v0, p2, v2

    invoke-static {v4}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    move-result-object v0

    aput-object v0, p2, v6

    const-string v0, "Cannot copy from a TensorFlowLite tensor (%s) with shape %s to a Java object with shape %s."

    invoke-static {v0, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 27
    :cond_2b
    iput-wide v7, p0, Lorg/tensorflow/lite/NativeInterpreterWrapper;->inferenceDurationNanoseconds:J

    return-void

    :cond_2c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Input error: Outputs should not be null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2d
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Input error: Inputs should not be null or empty."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
