.class public final Lc/d/b/a/e/a/k62;
.super Lc/d/b/a/e/a/i32;
.source ""

# interfaces
.implements Ljava/util/RandomAccess;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/i32<",
        "TE;>;",
        "Ljava/util/RandomAccess;"
    }
.end annotation


# static fields
.field public static final e:Lc/d/b/a/e/a/k62;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/k62<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public c:[Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[TE;"
        }
    .end annotation
.end field

.field public d:I


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    new-instance v0, Lc/d/b/a/e/a/k62;

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    invoke-direct {v0, v2, v1}, Lc/d/b/a/e/a/k62;-><init>([Ljava/lang/Object;I)V

    sput-object v0, Lc/d/b/a/e/a/k62;->e:Lc/d/b/a/e/a/k62;

    .line 1
    iput-boolean v1, v0, Lc/d/b/a/e/a/i32;->b:Z

    return-void
.end method

.method public constructor <init>([Ljava/lang/Object;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TE;I)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/a/i32;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/k62;->c:[Ljava/lang/Object;

    iput p2, p0, Lc/d/b/a/e/a/k62;->d:I

    return-void
.end method


# virtual methods
.method public final add(ILjava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)V"
        }
    .end annotation

    invoke-virtual {p0}, Lc/d/b/a/e/a/i32;->d()V

    if-ltz p1, :cond_1

    iget v0, p0, Lc/d/b/a/e/a/k62;->d:I

    if-gt p1, v0, :cond_1

    iget-object v1, p0, Lc/d/b/a/e/a/k62;->c:[Ljava/lang/Object;

    array-length v2, v1

    if-ge v0, v2, :cond_0

    add-int/lit8 v2, p1, 0x1

    sub-int/2addr v0, p1

    invoke-static {v1, p1, v1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_0

    :cond_0
    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    invoke-static {v0, v2, v3, v4}, Lc/a/a/a/a;->l(IIII)I

    move-result v0

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-static {v1, v2, v0, v2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v1, p0, Lc/d/b/a/e/a/k62;->c:[Ljava/lang/Object;

    add-int/lit8 v2, p1, 0x1

    iget v3, p0, Lc/d/b/a/e/a/k62;->d:I

    sub-int/2addr v3, p1

    invoke-static {v1, p1, v0, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput-object v0, p0, Lc/d/b/a/e/a/k62;->c:[Ljava/lang/Object;

    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/k62;->c:[Ljava/lang/Object;

    aput-object p2, v0, p1

    iget p1, p0, Lc/d/b/a/e/a/k62;->d:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lc/d/b/a/e/a/k62;->d:I

    iget p1, p0, Ljava/util/AbstractList;->modCount:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Ljava/util/AbstractList;->modCount:I

    return-void

    :cond_1
    new-instance p2, Ljava/lang/IndexOutOfBoundsException;

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/k62;->j(I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final add(Ljava/lang/Object;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    invoke-virtual {p0}, Lc/d/b/a/e/a/i32;->d()V

    iget v0, p0, Lc/d/b/a/e/a/k62;->d:I

    iget-object v1, p0, Lc/d/b/a/e/a/k62;->c:[Ljava/lang/Object;

    array-length v2, v1

    const/4 v3, 0x1

    if-ne v0, v2, :cond_0

    mul-int/lit8 v0, v0, 0x3

    div-int/lit8 v0, v0, 0x2

    add-int/2addr v0, v3

    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/k62;->c:[Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/k62;->c:[Ljava/lang/Object;

    iget v1, p0, Lc/d/b/a/e/a/k62;->d:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lc/d/b/a/e/a/k62;->d:I

    aput-object p1, v0, v1

    iget p1, p0, Ljava/util/AbstractList;->modCount:I

    add-int/2addr p1, v3

    iput p1, p0, Ljava/util/AbstractList;->modCount:I

    return v3
.end method

.method public final g(I)V
    .locals 1

    if-ltz p1, :cond_0

    iget v0, p0, Lc/d/b/a/e/a/k62;->d:I

    if-ge p1, v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/k62;->j(I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/k62;->g(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/k62;->c:[Ljava/lang/Object;

    aget-object p1, v0, p1

    return-object p1
.end method

.method public final bridge synthetic h(I)Lc/d/b/a/e/a/f52;
    .locals 2

    iget v0, p0, Lc/d/b/a/e/a/k62;->d:I

    if-lt p1, v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/k62;->c:[Ljava/lang/Object;

    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    new-instance v0, Lc/d/b/a/e/a/k62;

    iget v1, p0, Lc/d/b/a/e/a/k62;->d:I

    invoke-direct {v0, p1, v1}, Lc/d/b/a/e/a/k62;-><init>([Ljava/lang/Object;I)V

    return-object v0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public final j(I)Ljava/lang/String;
    .locals 4

    iget v0, p0, Lc/d/b/a/e/a/k62;->d:I

    const/16 v1, 0x23

    const-string v2, "Index:"

    const-string v3, ", Size:"

    invoke-static {v1, v2, p1, v3, v0}, Lc/a/a/a/a;->p(ILjava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final remove(I)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    invoke-virtual {p0}, Lc/d/b/a/e/a/i32;->d()V

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/k62;->g(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/k62;->c:[Ljava/lang/Object;

    aget-object v1, v0, p1

    iget v2, p0, Lc/d/b/a/e/a/k62;->d:I

    add-int/lit8 v3, v2, -0x1

    if-ge p1, v3, :cond_0

    add-int/lit8 v3, p1, 0x1

    sub-int/2addr v2, p1

    add-int/lit8 v2, v2, -0x1

    invoke-static {v0, v3, v0, p1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_0
    iget p1, p0, Lc/d/b/a/e/a/k62;->d:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lc/d/b/a/e/a/k62;->d:I

    iget p1, p0, Ljava/util/AbstractList;->modCount:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Ljava/util/AbstractList;->modCount:I

    return-object v1
.end method

.method public final set(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)TE;"
        }
    .end annotation

    invoke-virtual {p0}, Lc/d/b/a/e/a/i32;->d()V

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/k62;->g(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/k62;->c:[Ljava/lang/Object;

    aget-object v1, v0, p1

    aput-object p2, v0, p1

    iget p1, p0, Ljava/util/AbstractList;->modCount:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Ljava/util/AbstractList;->modCount:I

    return-object v1
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/k62;->d:I

    return v0
.end method
