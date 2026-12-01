.class public final Lc/d/b/a/e/a/ug1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/wf1;

.field public final b:Lc/d/b/a/e/a/zf1;

.field public final c:Lc/d/b/a/e/a/uu0;

.field public final d:Lc/d/b/a/e/a/el1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lc/d/b/a/e/a/ug1;->a:Lc/d/b/a/e/a/wf1;

    iput-object p4, p0, Lc/d/b/a/e/a/ug1;->b:Lc/d/b/a/e/a/zf1;

    iput-object p1, p0, Lc/d/b/a/e/a/ug1;->c:Lc/d/b/a/e/a/uu0;

    iput-object p2, p0, Lc/d/b/a/e/a/ug1;->d:Lc/d/b/a/e/a/el1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x2

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/e/a/ug1;->c(Ljava/lang/String;I)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final b(Ljava/util/List;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;I)V"
        }
    .end annotation

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p0, v0, p2}, Lc/d/b/a/e/a/ug1;->c(Ljava/lang/String;I)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final c(Ljava/lang/String;I)V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/ug1;->a:Lc/d/b/a/e/a/wf1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/wf1;->d0:Z

    if-nez v0, :cond_0

    iget-object p2, p0, Lc/d/b/a/e/a/ug1;->d:Lc/d/b/a/e/a/el1;

    .line 1
    iget-object v0, p2, Lc/d/b/a/e/a/el1;->a:Ljava/util/concurrent/Executor;

    new-instance v1, Lc/d/b/a/e/a/dl1;

    invoke-direct {v1, p2, p1}, Lc/d/b/a/e/a/dl1;-><init>(Lc/d/b/a/e/a/el1;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void

    .line 2
    :cond_0
    new-instance v0, Lc/d/b/a/e/a/xu0;

    .line 3
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v3

    iget-object v1, p0, Lc/d/b/a/e/a/ug1;->b:Lc/d/b/a/e/a/zf1;

    iget-object v5, v1, Lc/d/b/a/e/a/zf1;->b:Ljava/lang/String;

    move-object v2, v0

    move-object v6, p1

    move v7, p2

    invoke-direct/range {v2 .. v7}, Lc/d/b/a/e/a/xu0;-><init>(JLjava/lang/String;Ljava/lang/String;I)V

    iget-object p1, p0, Lc/d/b/a/e/a/ug1;->c:Lc/d/b/a/e/a/uu0;

    .line 5
    new-instance p2, Lc/d/b/a/e/a/su0;

    invoke-direct {p2, p1, v0}, Lc/d/b/a/e/a/su0;-><init>(Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/xu0;)V

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/uu0;->a(Lc/d/b/a/e/a/gj1;)V

    return-void
.end method
