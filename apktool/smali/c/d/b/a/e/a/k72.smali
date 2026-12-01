.class public final Lc/d/b/a/e/a/k72;
.super Ljava/util/AbstractList;
.source ""

# interfaces
.implements Ljava/util/RandomAccess;
.implements Lc/d/b/a/e/a/n52;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/AbstractList<",
        "Ljava/lang/String;",
        ">;",
        "Ljava/util/RandomAccess;",
        "Lc/d/b/a/e/a/n52;"
    }
.end annotation


# instance fields
.field public final b:Lc/d/b/a/e/a/n52;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/n52;)V
    .locals 0

    invoke-direct {p0}, Ljava/util/AbstractList;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/k72;->b:Lc/d/b/a/e/a/n52;

    return-void
.end method


# virtual methods
.method public final e(Lc/d/b/a/e/a/x32;)V
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final e0(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/k72;->b:Lc/d/b/a/e/a/n52;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/n52;->e0(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final f()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/k72;->b:Lc/d/b/a/e/a/n52;

    invoke-interface {v0}, Lc/d/b/a/e/a/n52;->f()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic get(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/k72;->b:Lc/d/b/a/e/a/n52;

    check-cast v0, Lc/d/b/a/e/a/m52;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/m52;->g(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final i()Lc/d/b/a/e/a/n52;
    .locals 0

    return-object p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/j72;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/j72;-><init>(Lc/d/b/a/e/a/k72;)V

    return-object v0
.end method

.method public final listIterator(I)Ljava/util/ListIterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/ListIterator<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/i72;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/e/a/i72;-><init>(Lc/d/b/a/e/a/k72;I)V

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/k72;->b:Lc/d/b/a/e/a/n52;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method
