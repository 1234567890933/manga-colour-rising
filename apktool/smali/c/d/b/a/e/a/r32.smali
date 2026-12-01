.class public final Lc/d/b/a/e/a/r32;
.super Lc/d/b/a/e/a/u32;
.source ""


# instance fields
.field public final f:I

.field public final g:I


# direct methods
.method public constructor <init>([BII)V
    .locals 1

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/u32;-><init>([B)V

    add-int v0, p2, p3

    array-length p1, p1

    invoke-static {p2, v0, p1}, Lc/d/b/a/e/a/x32;->g(III)I

    iput p2, p0, Lc/d/b/a/e/a/r32;->f:I

    iput p3, p0, Lc/d/b/a/e/a/r32;->g:I

    return-void
.end method


# virtual methods
.method public final J()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/r32;->f:I

    return v0
.end method

.method public final j(I)B
    .locals 2

    iget v0, p0, Lc/d/b/a/e/a/r32;->g:I

    invoke-static {p1, v0}, Lc/d/b/a/e/a/x32;->d(II)V

    iget-object v0, p0, Lc/d/b/a/e/a/u32;->e:[B

    iget v1, p0, Lc/d/b/a/e/a/r32;->f:I

    add-int/2addr v1, p1

    aget-byte p1, v0, v1

    return p1
.end method

.method public final k(I)B
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/u32;->e:[B

    iget v1, p0, Lc/d/b/a/e/a/r32;->f:I

    add-int/2addr v1, p1

    aget-byte p1, v0, v1

    return p1
.end method

.method public final m()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/r32;->g:I

    return v0
.end method

.method public final p([BIII)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/u32;->e:[B

    iget v1, p0, Lc/d/b/a/e/a/r32;->f:I

    add-int/2addr v1, p2

    invoke-static {v0, v1, p1, p3, p4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-void
.end method
