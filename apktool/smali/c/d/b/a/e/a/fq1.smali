.class public abstract Lc/d/b/a/e/a/fq1;
.super Lc/d/b/a/e/a/cr1;
.source ""

# interfaces
.implements Ljava/util/ListIterator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/fq1<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final b:I

.field public c:I


# direct methods
.method public constructor <init>(II)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lc/d/b/a/e/a/cr1;-><init>()V

    const-string v0, "index"

    .line 2
    invoke-static {p2, p1, v0}, Lc/d/b/a/e/a/wh1;->k1(IILjava/lang/String;)I

    iput p1, p0, Lc/d/b/a/e/a/fq1;->b:I

    iput p2, p0, Lc/d/b/a/e/a/fq1;->c:I

    return-void
.end method


# virtual methods
.method public final add(Ljava/lang/Object;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final hasNext()Z
    .locals 2

    iget v0, p0, Lc/d/b/a/e/a/fq1;->c:I

    iget v1, p0, Lc/d/b/a/e/a/fq1;->b:I

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final hasPrevious()Z
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/fq1;->c:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    invoke-virtual {p0}, Lc/d/b/a/e/a/fq1;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lc/d/b/a/e/a/fq1;->c:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Lc/d/b/a/e/a/fq1;->c:I

    move-object v1, p0

    check-cast v1, Lc/d/b/a/e/a/iq1;

    .line 1
    iget-object v1, v1, Lc/d/b/a/e/a/iq1;->d:Lc/d/b/a/e/a/kq1;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    .line 2
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final nextIndex()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/fq1;->c:I

    return v0
.end method

.method public final previous()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    invoke-virtual {p0}, Lc/d/b/a/e/a/fq1;->hasPrevious()Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lc/d/b/a/e/a/fq1;->c:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lc/d/b/a/e/a/fq1;->c:I

    move-object v1, p0

    check-cast v1, Lc/d/b/a/e/a/iq1;

    .line 1
    iget-object v1, v1, Lc/d/b/a/e/a/iq1;->d:Lc/d/b/a/e/a/kq1;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    .line 2
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final previousIndex()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/fq1;->c:I

    add-int/lit8 v0, v0, -0x1

    return v0
.end method

.method public final set(Ljava/lang/Object;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method
