.class public final Lc/d/b/a/e/d/g7;
.super Ljava/util/AbstractList;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/l5;
.implements Ljava/util/RandomAccess;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/AbstractList<",
        "Ljava/lang/String;",
        ">;",
        "Lc/d/b/a/e/d/l5;",
        "Ljava/util/RandomAccess;"
    }
.end annotation


# instance fields
.field public final b:Lc/d/b/a/e/d/l5;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/l5;)V
    .locals 0

    invoke-direct {p0}, Ljava/util/AbstractList;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/d/g7;->b:Lc/d/b/a/e/d/l5;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/d/g7;->b:Lc/d/b/a/e/d/l5;

    invoke-interface {v0}, Lc/d/b/a/e/d/l5;->a()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final c(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/g7;->b:Lc/d/b/a/e/d/l5;

    invoke-interface {v0, p1}, Lc/d/b/a/e/d/l5;->c(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic get(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/g7;->b:Lc/d/b/a/e/d/l5;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1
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

    new-instance v0, Lc/d/b/a/e/d/i7;

    invoke-direct {v0, p0}, Lc/d/b/a/e/d/i7;-><init>(Lc/d/b/a/e/d/g7;)V

    return-object v0
.end method

.method public final l()Lc/d/b/a/e/d/l5;
    .locals 0

    return-object p0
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

    new-instance v0, Lc/d/b/a/e/d/j7;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/e/d/j7;-><init>(Lc/d/b/a/e/d/g7;I)V

    return-object v0
.end method

.method public final n(Lc/d/b/a/e/d/t3;)V
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final size()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/g7;->b:Lc/d/b/a/e/d/l5;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method
