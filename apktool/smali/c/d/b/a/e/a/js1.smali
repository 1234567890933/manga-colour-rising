.class public final Lc/d/b/a/e/a/js1;
.super Lc/d/b/a/e/a/bs1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/js1<",
        "TV;",
        "Ljava/util/List<",
        "TV;>;>;"
    }
.end annotation


# instance fields
.field public q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/ks1<",
            "TV;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hq1;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hq1<",
            "+",
            "Lc/d/b/a/e/a/ct1<",
            "+TV;>;>;Z)V"
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, v0, v0}, Lc/d/b/a/e/a/bs1;-><init>(Lc/d/b/a/e/a/hq1;ZZ)V

    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    sget-object v0, Lc/d/b/a/e/a/kq1;->c:Lc/d/b/a/e/a/fq1;

    sget-object v0, Lc/d/b/a/e/a/sq1;->f:Lc/d/b/a/e/a/kq1;

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    const-string v1, "initialArraySize"

    .line 4
    invoke-static {v0, v1}, Lc/d/b/a/e/a/wh1;->m0(ILjava/lang/String;)I

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    move-object v0, v1

    :goto_0
    const/4 v1, 0x0

    .line 5
    :goto_1
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    iput-object v0, p0, Lc/d/b/a/e/a/js1;->q:Ljava/util/List;

    .line 6
    invoke-virtual {p0}, Lc/d/b/a/e/a/bs1;->J()V

    return-void
.end method


# virtual methods
.method public final E(I)V
    .locals 0

    const/4 p1, 0x0

    .line 1
    iput-object p1, p0, Lc/d/b/a/e/a/bs1;->m:Lc/d/b/a/e/a/hq1;

    .line 2
    iput-object p1, p0, Lc/d/b/a/e/a/js1;->q:Ljava/util/List;

    return-void
.end method

.method public final K(ILjava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/js1;->q:Ljava/util/List;

    if-eqz v0, :cond_0

    new-instance v1, Lc/d/b/a/e/a/ks1;

    invoke-direct {v1, p2}, Lc/d/b/a/e/a/ks1;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public final L()V
    .locals 3

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/js1;->q:Ljava/util/List;

    if-eqz v0, :cond_2

    .line 2
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const-string v2, "initialArraySize"

    .line 3
    invoke-static {v1, v2}, Lc/d/b/a/e/a/wh1;->m0(ILjava/lang/String;)I

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/ks1;

    if-eqz v1, :cond_0

    iget-object v1, v1, Lc/d/b/a/e/a/ks1;->a:Ljava/lang/Object;

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    :goto_1
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/ur1;->k(Ljava/lang/Object;)Z

    :cond_2
    return-void
.end method
