.class public Ld/a/a/j/a/c;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ld/a/a/a;

.field public b:Ld/a/a/j/a/b;


# direct methods
.method public constructor <init>(Ld/a/a/a;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Ld/a/a/j/a/c;->b:Ld/a/a/j/a/b;

    sget-object v0, Ld/a/a/a;->d:Ld/a/a/a;

    if-eq p1, v0, :cond_1

    sget-object v0, Ld/a/a/a;->b:Ld/a/a/a;

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    const-string v1, "Illegal data type for TensorImage: Only FLOAT32 and UINT8 are accepted"

    invoke-static {v0, v1}, Lc/d/b/b/a;->b(ZLjava/lang/Object;)V

    iput-object p1, p0, Ld/a/a/j/a/c;->a:Ld/a/a/a;

    return-void
.end method


# virtual methods
.method public a()Ljava/nio/ByteBuffer;
    .locals 15

    .line 1
    iget-object v0, p0, Ld/a/a/j/a/c;->b:Ld/a/a/j/a/b;

    if-eqz v0, :cond_9

    iget-object v1, p0, Ld/a/a/j/a/c;->a:Ld/a/a/a;

    check-cast v0, Ld/a/a/j/a/a;

    .line 2
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    const/4 v3, 0x2

    if-eqz v2, :cond_1

    if-ne v2, v3, :cond_0

    new-instance v1, Ld/a/a/j/b/c;

    invoke-direct {v1}, Ld/a/a/j/b/c;-><init>()V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "TensorBuffer does not support data type: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :cond_1
    new-instance v1, Ld/a/a/j/b/b;

    invoke-direct {v1}, Ld/a/a/j/b/b;-><init>()V

    .line 3
    :goto_0
    iget-object v4, v0, Ld/a/a/j/a/a;->a:Landroid/graphics/Bitmap;

    .line 4
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v2

    mul-int v12, v0, v2

    new-array v13, v12, [I

    const/4 v14, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v6, 0x0

    move-object v5, v13

    move v7, v0

    move v10, v0

    move v11, v2

    invoke-virtual/range {v4 .. v11}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    const/4 v4, 0x3

    new-array v5, v4, [I

    aput v2, v5, v14

    const/4 v2, 0x1

    aput v0, v5, v2

    aput v4, v5, v3

    invoke-virtual {v1}, Ld/a/a/j/b/a;->e()Ld/a/a/a;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_7

    if-ne v0, v3, :cond_6

    mul-int/lit8 v0, v12, 0x3

    new-array v0, v0, [B

    move v3, v14

    move v4, v3

    :goto_1
    if-ge v3, v12, :cond_2

    add-int/lit8 v6, v4, 0x1

    aget v7, v13, v3

    shr-int/lit8 v7, v7, 0x10

    and-int/lit16 v7, v7, 0xff

    int-to-byte v7, v7

    aput-byte v7, v0, v4

    add-int/lit8 v4, v6, 0x1

    aget v7, v13, v3

    shr-int/lit8 v7, v7, 0x8

    and-int/lit16 v7, v7, 0xff

    int-to-byte v7, v7

    aput-byte v7, v0, v6

    add-int/lit8 v6, v4, 0x1

    aget v7, v13, v3

    and-int/lit16 v7, v7, 0xff

    int-to-byte v7, v7

    aput-byte v7, v0, v4

    add-int/lit8 v3, v3, 0x1

    move v4, v6

    goto :goto_1

    :cond_2
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    const-string v3, "Byte buffer cannot be null."

    .line 5
    invoke-static {v0, v3}, Lc/d/b/b/a;->c(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v5}, Ld/a/a/j/b/a;->h([I)Z

    move-result v3

    const-string v4, "Values in TensorBuffer shape should be non-negative."

    invoke-static {v3, v4}, Lc/d/b/b/a;->b(ZLjava/lang/Object;)V

    invoke-static {v5}, Ld/a/a/j/b/a;->b([I)I

    move-result v3

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->limit()I

    move-result v4

    invoke-virtual {v1}, Ld/a/a/j/b/a;->g()I

    move-result v6

    mul-int/2addr v6, v3

    if-ne v4, v6, :cond_3

    move v14, v2

    :cond_3
    const-string v2, "The size of byte buffer and the shape do not match. Expected: "

    invoke-static {v2}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v1}, Ld/a/a/j/b/a;->g()I

    move-result v4

    mul-int/2addr v4, v3

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, " Actual: "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->limit()I

    move-result v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v14, v2}, Lc/d/b/b/a;->b(ZLjava/lang/Object;)V

    iget-boolean v2, v1, Ld/a/a/j/b/a;->d:Z

    if-nez v2, :cond_5

    iget-object v2, v1, Ld/a/a/j/b/a;->b:[I

    invoke-static {v5, v2}, Ljava/util/Arrays;->equals([I[I)Z

    move-result v2

    if-eqz v2, :cond_4

    goto :goto_2

    .line 6
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    .line 7
    :cond_5
    :goto_2
    invoke-virtual {v5}, [I->clone()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [I

    iput-object v2, v1, Ld/a/a/j/b/a;->b:[I

    iput v3, v1, Ld/a/a/j/b/a;->c:I

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    iput-object v0, v1, Ld/a/a/j/b/a;->a:Ljava/nio/ByteBuffer;

    goto :goto_4

    .line 8
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "The type of TensorBuffer, "

    invoke-static {v2}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 9
    iget-object v1, v1, Ld/a/a/j/b/a;->a:Ljava/nio/ByteBuffer;

    .line 10
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", is unsupported."

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    mul-int/lit8 v0, v12, 0x3

    new-array v0, v0, [F

    move v2, v14

    :goto_3
    if-ge v14, v12, :cond_8

    add-int/lit8 v3, v2, 0x1

    aget v4, v13, v14

    shr-int/lit8 v4, v4, 0x10

    and-int/lit16 v4, v4, 0xff

    int-to-float v4, v4

    aput v4, v0, v2

    add-int/lit8 v2, v3, 0x1

    aget v4, v13, v14

    shr-int/lit8 v4, v4, 0x8

    and-int/lit16 v4, v4, 0xff

    int-to-float v4, v4

    aput v4, v0, v3

    add-int/lit8 v3, v2, 0x1

    aget v4, v13, v14

    and-int/lit16 v4, v4, 0xff

    int-to-float v4, v4

    aput v4, v0, v2

    add-int/lit8 v14, v14, 0x1

    move v2, v3

    goto :goto_3

    :cond_8
    invoke-virtual {v1, v0, v5}, Ld/a/a/j/b/a;->i([F[I)V

    .line 11
    :goto_4
    iget-object v0, v1, Ld/a/a/j/b/a;->a:Ljava/nio/ByteBuffer;

    return-object v0

    .line 12
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "No image has been loaded yet."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public b(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    new-instance v0, Ld/a/a/j/a/a;

    invoke-direct {v0, p1}, Ld/a/a/j/a/a;-><init>(Landroid/graphics/Bitmap;)V

    .line 2
    iput-object v0, p0, Ld/a/a/j/a/c;->b:Ld/a/a/j/a/b;

    return-void
.end method
