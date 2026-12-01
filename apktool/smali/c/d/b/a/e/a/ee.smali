.class public final Lc/d/b/a/e/a/ee;
.super Lc/d/b/a/e/a/ld;
.source ""


# instance fields
.field public final b:Lc/d/a/d/h;


# direct methods
.method public constructor <init>(Lc/d/a/d/h;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/ld;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    return-void
.end method


# virtual methods
.method public final C()F
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    return v0
.end method

.method public final Q()F
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    return v0
.end method

.method public final R(Lc/d/b/a/c/a;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-object v0, v0, Lc/d/a/d/h;->a:Ljava/lang/String;

    return-object v0
.end method

.method public final d()Ljava/util/List;
    .locals 11

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-object v0, v0, Lc/d/a/d/h;->b:Ljava/util/List;

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/a/t/c;

    new-instance v10, Lc/d/b/a/e/a/y4;

    invoke-virtual {v2}, Lc/d/b/a/a/t/c;->a()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    invoke-virtual {v2}, Lc/d/b/a/a/t/c;->c()Landroid/net/Uri;

    move-result-object v5

    invoke-virtual {v2}, Lc/d/b/a/a/t/c;->b()D

    move-result-wide v6

    invoke-virtual {v2}, Lc/d/b/a/a/t/c;->d()I

    move-result v8

    invoke-virtual {v2}, Lc/d/b/a/a/t/c;->e()I

    move-result v9

    move-object v3, v10

    invoke-direct/range {v3 .. v9}, Lc/d/b/a/e/a/y4;-><init>(Landroid/graphics/drawable/Drawable;Landroid/net/Uri;DII)V

    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    :goto_1
    return-object v1
.end method

.method public final f()Lc/d/b/a/e/a/l5;
    .locals 9

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-object v0, v0, Lc/d/a/d/h;->d:Lc/d/b/a/a/t/c;

    if-eqz v0, :cond_0

    .line 2
    new-instance v8, Lc/d/b/a/e/a/y4;

    invoke-virtual {v0}, Lc/d/b/a/a/t/c;->a()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v0}, Lc/d/b/a/a/t/c;->c()Landroid/net/Uri;

    move-result-object v3

    invoke-virtual {v0}, Lc/d/b/a/a/t/c;->b()D

    move-result-wide v4

    invoke-virtual {v0}, Lc/d/b/a/a/t/c;->d()I

    move-result v6

    invoke-virtual {v0}, Lc/d/b/a/a/t/c;->e()I

    move-result v7

    move-object v1, v8

    invoke-direct/range {v1 .. v7}, Lc/d/b/a/e/a/y4;-><init>(Landroid/graphics/drawable/Drawable;Landroid/net/Uri;DII)V

    return-object v8

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-object v0, v0, Lc/d/a/d/h;->c:Ljava/lang/String;

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-object v0, v0, Lc/d/a/d/h;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-object v0, v0, Lc/d/a/d/h;->e:Ljava/lang/String;

    return-object v0
.end method

.method public final j()D
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-object v0, v0, Lc/d/a/d/h;->g:Ljava/lang/Double;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    return-wide v0

    :cond_0
    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    return-wide v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-object v0, v0, Lc/d/a/d/h;->h:Ljava/lang/String;

    return-object v0
.end method

.method public final l()Lc/d/b/a/c/a;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    return-object v0
.end method

.method public final l1(Lc/d/b/a/c/a;Lc/d/b/a/c/a;Lc/d/b/a/c/a;)V
    .locals 0

    invoke-static {p2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/HashMap;

    invoke-static {p3}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/HashMap;

    iget-object p2, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    instance-of p2, p1, Lc/d/b/a/a/t/l;

    const/4 p3, 0x0

    if-nez p2, :cond_1

    sget-object p2, Lc/d/b/a/a/t/j;->a:Ljava/util/WeakHashMap;

    invoke-virtual {p2, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/a/t/j;

    if-nez p1, :cond_0

    return-void

    :cond_0
    throw p3

    :cond_1
    check-cast p1, Lc/d/b/a/a/t/l;

    throw p3
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-object v0, v0, Lc/d/a/d/h;->i:Ljava/lang/String;

    return-object v0
.end method

.method public final n()Lc/d/b/a/c/a;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    return-object v0
.end method

.method public final o()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-boolean v0, v0, Lc/d/a/d/h;->m:Z

    return v0
.end method

.method public final o2(Lc/d/b/a/c/a;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final p()Lc/d/b/a/e/a/a1;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-object v0, v0, Lc/d/a/d/h;->j:Lc/d/b/a/a/q;

    if-eqz v0, :cond_0

    .line 2
    iget-object v1, v0, Lc/d/b/a/a/q;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/a/q;->b:Lc/d/b/a/e/a/a1;

    monitor-exit v1

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final q()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-boolean v0, v0, Lc/d/a/d/h;->n:Z

    return v0
.end method

.method public final r()Landroid/os/Bundle;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-object v0, v0, Lc/d/a/d/h;->l:Landroid/os/Bundle;

    return-object v0
.end method

.method public final u()Lc/d/b/a/e/a/f5;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final v()F
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    return v0
.end method

.method public final y()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final z()Lc/d/b/a/c/a;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 1
    iget-object v0, v0, Lc/d/a/d/h;->k:Ljava/lang/Object;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    .line 2
    :cond_0
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    return-object v1
.end method
