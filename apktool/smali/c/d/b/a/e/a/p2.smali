.class public final Lc/d/b/a/e/a/p2;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Lc/d/b/a/e/a/o2<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Lc/d/b/a/e/a/o2<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Lc/d/b/a/e/a/o2<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/p2;->a:Ljava/util/Collection;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/p2;->b:Ljava/util/Collection;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/p2;->c:Ljava/util/Collection;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/p2;->b:Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 3
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const-string v2, "gad:dynamite_module:experiment_id"

    const-string v3, ""

    invoke-static {v2, v3}, Lc/d/b/a/e/a/v3;->c(Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/e/a/v3;

    move-result-object v2

    invoke-static {v1, v2}, Lb/v/c;->Z0(Ljava/util/List;Lc/d/b/a/e/a/v3;)V

    sget-object v2, Lc/d/b/a/e/a/f4;->a:Lc/d/b/a/e/a/v3;

    invoke-static {v1, v2}, Lb/v/c;->Z0(Ljava/util/List;Lc/d/b/a/e/a/v3;)V

    sget-object v2, Lc/d/b/a/e/a/f4;->b:Lc/d/b/a/e/a/v3;

    invoke-static {v1, v2}, Lb/v/c;->Z0(Ljava/util/List;Lc/d/b/a/e/a/v3;)V

    sget-object v2, Lc/d/b/a/e/a/f4;->c:Lc/d/b/a/e/a/v3;

    invoke-static {v1, v2}, Lb/v/c;->Z0(Ljava/util/List;Lc/d/b/a/e/a/v3;)V

    sget-object v2, Lc/d/b/a/e/a/f4;->d:Lc/d/b/a/e/a/v3;

    invoke-static {v1, v2}, Lb/v/c;->Z0(Ljava/util/List;Lc/d/b/a/e/a/v3;)V

    sget-object v2, Lc/d/b/a/e/a/f4;->e:Lc/d/b/a/e/a/v3;

    invoke-static {v1, v2}, Lb/v/c;->Z0(Ljava/util/List;Lc/d/b/a/e/a/v3;)V

    sget-object v2, Lc/d/b/a/e/a/f4;->k:Lc/d/b/a/e/a/v3;

    invoke-static {v1, v2}, Lb/v/c;->Z0(Ljava/util/List;Lc/d/b/a/e/a/v3;)V

    sget-object v2, Lc/d/b/a/e/a/f4;->f:Lc/d/b/a/e/a/v3;

    invoke-static {v1, v2}, Lb/v/c;->Z0(Ljava/util/List;Lc/d/b/a/e/a/v3;)V

    sget-object v2, Lc/d/b/a/e/a/f4;->g:Lc/d/b/a/e/a/v3;

    invoke-static {v1, v2}, Lb/v/c;->Z0(Ljava/util/List;Lc/d/b/a/e/a/v3;)V

    sget-object v2, Lc/d/b/a/e/a/f4;->h:Lc/d/b/a/e/a/v3;

    invoke-static {v1, v2}, Lb/v/c;->Z0(Ljava/util/List;Lc/d/b/a/e/a/v3;)V

    sget-object v2, Lc/d/b/a/e/a/f4;->i:Lc/d/b/a/e/a/v3;

    invoke-static {v1, v2}, Lb/v/c;->Z0(Ljava/util/List;Lc/d/b/a/e/a/v3;)V

    sget-object v2, Lc/d/b/a/e/a/f4;->j:Lc/d/b/a/e/a/v3;

    invoke-static {v1, v2}, Lb/v/c;->Z0(Ljava/util/List;Lc/d/b/a/e/a/v3;)V

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    return-object v0
.end method
