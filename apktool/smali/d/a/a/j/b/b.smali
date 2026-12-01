.class public final Ld/a/a/j/b/b;
.super Ld/a/a/j/b/a;
.source ""


# static fields
.field public static final e:Ld/a/a/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    sget-object v0, Ld/a/a/a;->b:Ld/a/a/a;

    sput-object v0, Ld/a/a/j/b/b;->e:Ld/a/a/a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ld/a/a/j/b/a;-><init>()V

    return-void
.end method

.method public constructor <init>([I)V
    .locals 0

    invoke-direct {p0, p1}, Ld/a/a/j/b/a;-><init>([I)V

    return-void
.end method


# virtual methods
.method public e()Ld/a/a/a;
    .locals 1

    sget-object v0, Ld/a/a/j/b/b;->e:Ld/a/a/a;

    return-object v0
.end method

.method public f()[I
    .locals 4

    iget-object v0, p0, Ld/a/a/j/b/a;->a:Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    iget v0, p0, Ld/a/a/j/b/a;->c:I

    new-array v0, v0, [F

    iget-object v1, p0, Ld/a/a/j/b/a;->a:Ljava/nio/ByteBuffer;

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/nio/FloatBuffer;->get([F)Ljava/nio/FloatBuffer;

    iget v1, p0, Ld/a/a/j/b/a;->c:I

    new-array v1, v1, [I

    const/4 v2, 0x0

    :goto_0
    iget v3, p0, Ld/a/a/j/b/a;->c:I

    if-ge v2, v3, :cond_0

    aget v3, v0, v2

    float-to-int v3, v3

    aput v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method public g()I
    .locals 1

    sget-object v0, Ld/a/a/j/b/b;->e:Ld/a/a/a;

    invoke-virtual {v0}, Ld/a/a/a;->d()I

    move-result v0

    return v0
.end method

.method public i([F[I)V
    .locals 2

    const-string v0, "The array to be loaded cannot be null."

    invoke-static {p1, v0}, Lc/d/b/b/a;->c(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    array-length v0, p1

    invoke-static {p2}, Ld/a/a/j/b/a;->b([I)I

    move-result v1

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "The size of the array to be loaded does not match the specified shape."

    invoke-static {v0, v1}, Lc/d/b/b/a;->b(ZLjava/lang/Object;)V

    invoke-virtual {p0}, Ld/a/a/j/b/a;->c()V

    invoke-virtual {p0, p2}, Ld/a/a/j/b/a;->j([I)V

    iget-object p2, p0, Ld/a/a/j/b/a;->a:Ljava/nio/ByteBuffer;

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    iget-object p2, p0, Ld/a/a/j/b/a;->a:Ljava/nio/ByteBuffer;

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/nio/FloatBuffer;->put([F)Ljava/nio/FloatBuffer;

    return-void
.end method
