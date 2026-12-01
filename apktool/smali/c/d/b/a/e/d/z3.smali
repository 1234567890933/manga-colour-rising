.class public Lc/d/b/a/e/d/z3;
.super Lc/d/b/a/e/d/t3;
.source ""


# instance fields
.field public final e:[B


# direct methods
.method public constructor <init>([B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lc/d/b/a/e/d/t3;-><init>()V

    .line 2
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lc/d/b/a/e/d/z3;->e:[B

    return-void
.end method


# virtual methods
.method public d(I)B
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/z3;->e:[B

    aget-byte p1, v0, p1

    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 8

    const/4 v0, 0x1

    if-ne p1, p0, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lc/d/b/a/e/d/t3;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->g()I

    move-result v1

    move-object v3, p1

    check-cast v3, Lc/d/b/a/e/d/t3;

    invoke-virtual {v3}, Lc/d/b/a/e/d/t3;->g()I

    move-result v3

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->g()I

    move-result v1

    if-nez v1, :cond_3

    return v0

    :cond_3
    instance-of v1, p1, Lc/d/b/a/e/d/z3;

    if-eqz v1, :cond_9

    check-cast p1, Lc/d/b/a/e/d/z3;

    .line 1
    iget v1, p0, Lc/d/b/a/e/d/t3;->b:I

    iget v3, p1, Lc/d/b/a/e/d/t3;->b:I

    if-eqz v1, :cond_4

    if-eqz v3, :cond_4

    if-eq v1, v3, :cond_4

    return v2

    .line 2
    :cond_4
    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->g()I

    move-result v1

    .line 3
    invoke-virtual {p1}, Lc/d/b/a/e/d/z3;->g()I

    move-result v3

    if-gt v1, v3, :cond_8

    invoke-virtual {p1}, Lc/d/b/a/e/d/z3;->g()I

    move-result v3

    if-gt v1, v3, :cond_7

    iget-object v3, p0, Lc/d/b/a/e/d/z3;->e:[B

    iget-object v4, p1, Lc/d/b/a/e/d/z3;->e:[B

    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->u()I

    move-result v5

    add-int/2addr v5, v1

    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->u()I

    move-result v1

    invoke-virtual {p1}, Lc/d/b/a/e/d/z3;->u()I

    move-result p1

    :goto_0
    if-ge v1, v5, :cond_6

    aget-byte v6, v3, v1

    aget-byte v7, v4, p1

    if-eq v6, v7, :cond_5

    move v0, v2

    goto :goto_1

    :cond_5
    add-int/lit8 v1, v1, 0x1

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_6
    :goto_1
    return v0

    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Lc/d/b/a/e/d/z3;->g()I

    move-result p1

    const/16 v2, 0x3b

    const-string v3, "Ran off end of other: 0, "

    const-string v4, ", "

    invoke-static {v2, v3, v1, v4, p1}, Lc/a/a/a/a;->p(ILjava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->g()I

    move-result v0

    const/16 v2, 0x28

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "Length too large: "

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 4
    :cond_9
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public g()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/z3;->e:[B

    array-length v0, v0

    return v0
.end method

.method public final j(III)I
    .locals 3

    iget-object p2, p0, Lc/d/b/a/e/d/z3;->e:[B

    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->u()I

    move-result v0

    .line 1
    sget-object v1, Lc/d/b/a/e/d/w4;->a:Ljava/nio/charset/Charset;

    move v1, v0

    :goto_0
    add-int v2, v0, p3

    if-ge v1, v2, :cond_0

    mul-int/lit8 p1, p1, 0x1f

    aget-byte v2, p2, v1

    add-int/2addr p1, v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return p1
.end method

.method public final k(II)Lc/d/b/a/e/d/t3;
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->g()I

    move-result p1

    const/4 v0, 0x0

    invoke-static {v0, p2, p1}, Lc/d/b/a/e/d/t3;->s(III)I

    move-result p1

    if-nez p1, :cond_0

    sget-object p1, Lc/d/b/a/e/d/t3;->c:Lc/d/b/a/e/d/t3;

    return-object p1

    :cond_0
    new-instance p2, Lc/d/b/a/e/d/y3;

    iget-object v0, p0, Lc/d/b/a/e/d/z3;->e:[B

    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->u()I

    move-result v1

    invoke-direct {p2, v0, v1, p1}, Lc/d/b/a/e/d/y3;-><init>([BII)V

    return-object p2
.end method

.method public final o(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/String;

    iget-object v1, p0, Lc/d/b/a/e/d/z3;->e:[B

    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->u()I

    move-result v2

    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->g()I

    move-result v3

    invoke-direct {v0, v1, v2, v3, p1}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    return-object v0
.end method

.method public final p(Lc/d/b/a/e/d/u3;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/d/z3;->e:[B

    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->u()I

    move-result v1

    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->g()I

    move-result v2

    check-cast p1, Lc/d/b/a/e/d/e4$b;

    .line 1
    invoke-virtual {p1, v0, v1, v2}, Lc/d/b/a/e/d/e4$b;->Z([BII)V

    return-void
.end method

.method public r(I)B
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/z3;->e:[B

    aget-byte p1, v0, p1

    return p1
.end method

.method public final t()Z
    .locals 3

    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->u()I

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/d/z3;->e:[B

    invoke-virtual {p0}, Lc/d/b/a/e/d/z3;->g()I

    move-result v2

    add-int/2addr v2, v0

    invoke-static {v1, v0, v2}, Lc/d/b/a/e/d/m7;->b([BII)Z

    move-result v0

    return v0
.end method

.method public u()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
