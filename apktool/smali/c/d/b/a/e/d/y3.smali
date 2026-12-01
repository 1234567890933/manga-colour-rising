.class public final Lc/d/b/a/e/d/y3;
.super Lc/d/b/a/e/d/z3;
.source ""


# instance fields
.field public final f:I

.field public final g:I


# direct methods
.method public constructor <init>([BII)V
    .locals 1

    invoke-direct {p0, p1}, Lc/d/b/a/e/d/z3;-><init>([B)V

    add-int v0, p2, p3

    array-length p1, p1

    invoke-static {p2, v0, p1}, Lc/d/b/a/e/d/t3;->s(III)I

    iput p2, p0, Lc/d/b/a/e/d/y3;->f:I

    iput p3, p0, Lc/d/b/a/e/d/y3;->g:I

    return-void
.end method


# virtual methods
.method public final d(I)B
    .locals 5

    .line 1
    iget v0, p0, Lc/d/b/a/e/d/y3;->g:I

    add-int/lit8 v1, p1, 0x1

    sub-int v1, v0, v1

    or-int/2addr v1, p1

    if-gez v1, :cond_1

    if-gez p1, :cond_0

    .line 2
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    const/16 v1, 0x16

    const-string v2, "Index < 0: "

    invoke-static {v1, v2, p1}, Lc/a/a/a/a;->o(ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_0
    new-instance v1, Ljava/lang/ArrayIndexOutOfBoundsException;

    const/16 v2, 0x28

    const-string v3, "Index > length: "

    const-string v4, ", "

    invoke-static {v2, v3, p1, v4, v0}, Lc/a/a/a/a;->p(ILjava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/d/z3;->e:[B

    iget v1, p0, Lc/d/b/a/e/d/y3;->f:I

    add-int/2addr v1, p1

    aget-byte p1, v0, v1

    return p1
.end method

.method public final g()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/d/y3;->g:I

    return v0
.end method

.method public final r(I)B
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/z3;->e:[B

    iget v1, p0, Lc/d/b/a/e/d/y3;->f:I

    add-int/2addr v1, p1

    aget-byte p1, v0, v1

    return p1
.end method

.method public final u()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/d/y3;->f:I

    return v0
.end method
