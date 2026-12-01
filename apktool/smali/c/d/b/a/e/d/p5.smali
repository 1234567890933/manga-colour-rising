.class public final Lc/d/b/a/e/d/p5;
.super Lc/d/b/a/e/d/o5;
.source ""


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/n5;)V
    .locals 0

    const/4 p1, 0x0

    .line 1
    invoke-direct {p0, p1}, Lc/d/b/a/e/d/o5;-><init>(Lc/d/b/a/e/d/n5;)V

    return-void
.end method

.method public static c(Ljava/lang/Object;J)Lc/d/b/a/e/d/b5;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "J)",
            "Lc/d/b/a/e/d/b5<",
            "TE;>;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, Lc/d/b/a/e/d/l7;->r(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lc/d/b/a/e/d/b5;

    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;J)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "J)V"
        }
    .end annotation

    invoke-static {p1, p3, p4}, Lc/d/b/a/e/d/p5;->c(Ljava/lang/Object;J)Lc/d/b/a/e/d/b5;

    move-result-object v0

    invoke-static {p2, p3, p4}, Lc/d/b/a/e/d/p5;->c(Ljava/lang/Object;J)Lc/d/b/a/e/d/b5;

    move-result-object p2

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    if-lez v1, :cond_1

    if-lez v2, :cond_1

    invoke-interface {v0}, Lc/d/b/a/e/d/b5;->zza()Z

    move-result v3

    if-nez v3, :cond_0

    add-int/2addr v2, v1

    invoke-interface {v0, v2}, Lc/d/b/a/e/d/b5;->b(I)Lc/d/b/a/e/d/b5;

    move-result-object v0

    :cond_0
    invoke-interface {v0, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
    if-lez v1, :cond_2

    move-object p2, v0

    :cond_2
    invoke-static {p1, p3, p4, p2}, Lc/d/b/a/e/d/l7;->f(Ljava/lang/Object;JLjava/lang/Object;)V

    return-void
.end method

.method public final b(Ljava/lang/Object;J)V
    .locals 0

    invoke-static {p1, p2, p3}, Lc/d/b/a/e/d/p5;->c(Ljava/lang/Object;J)Lc/d/b/a/e/d/b5;

    move-result-object p1

    invoke-interface {p1}, Lc/d/b/a/e/d/b5;->q()V

    return-void
.end method
