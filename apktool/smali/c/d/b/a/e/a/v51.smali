.class public final synthetic Lc/d/b/a/e/a/v51;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w51;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    iget-object v1, v0, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 3
    invoke-virtual {v1}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v1

    check-cast v1, Lc/d/b/a/a/v/b/y0;

    invoke-virtual {v1}, Lc/d/b/a/a/v/b/y0;->d()Lc/d/b/a/e/a/gm2;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    goto/16 :goto_7

    .line 4
    :cond_0
    iget-object v3, v0, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 5
    invoke-virtual {v3}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v3

    check-cast v3, Lc/d/b/a/a/v/b/y0;

    invoke-virtual {v3}, Lc/d/b/a/a/v/b/y0;->e()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 6
    iget-object v0, v0, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 7
    invoke-virtual {v0}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v0

    check-cast v0, Lc/d/b/a/a/v/b/y0;

    invoke-virtual {v0}, Lc/d/b/a/a/v/b/y0;->g()Z

    move-result v0

    if-eqz v0, :cond_1

    goto/16 :goto_7

    .line 8
    :cond_1
    iget-boolean v0, v1, Lc/d/b/a/e/a/gm2;->c:Z

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    .line 9
    iget-object v0, v1, Lc/d/b/a/e/a/gm2;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-boolean v3, v1, Lc/d/b/a/e/a/gm2;->c:Z

    iget-object v4, v1, Lc/d/b/a/e/a/gm2;->d:Ljava/lang/Object;

    invoke-virtual {v4}, Ljava/lang/Object;->notifyAll()V

    const-string v4, "ContentFetchThread: wakeup"

    invoke-static {v4}, Lb/v/c;->h1(Ljava/lang/String;)V

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    .line 10
    :cond_2
    :goto_0
    iget-object v0, v1, Lc/d/b/a/e/a/gm2;->e:Lc/d/b/a/e/a/wl2;

    iget-boolean v1, v1, Lc/d/b/a/e/a/gm2;->q:Z

    .line 11
    iget-object v4, v0, Lc/d/b/a/e/a/wl2;->a:Ljava/lang/Object;

    monitor-enter v4

    :try_start_1
    iget-object v5, v0, Lc/d/b/a/e/a/wl2;->c:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    if-nez v5, :cond_3

    const-string v0, "Queue empty"

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    move-object v7, v2

    goto :goto_4

    :cond_3
    iget-object v5, v0, Lc/d/b/a/e/a/wl2;->c:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    const/4 v6, 0x2

    if-lt v5, v6, :cond_8

    iget-object v1, v0, Lc/d/b/a/e/a/wl2;->c:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/high16 v5, -0x80000000

    move-object v7, v2

    move v6, v5

    move v5, v3

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lc/d/b/a/e/a/vl2;

    .line 12
    iget v9, v8, Lc/d/b/a/e/a/vl2;->n:I

    if-le v9, v6, :cond_4

    move v3, v5

    :cond_4
    if-le v9, v6, :cond_5

    move v10, v9

    goto :goto_2

    :cond_5
    move v10, v6

    :goto_2
    if-le v9, v6, :cond_6

    move-object v7, v8

    :cond_6
    add-int/lit8 v5, v5, 0x1

    move v6, v10

    goto :goto_1

    .line 13
    :cond_7
    iget-object v0, v0, Lc/d/b/a/e/a/wl2;->c:Ljava/util/List;

    :goto_3
    invoke-interface {v0, v3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_4

    :cond_8
    iget-object v5, v0, Lc/d/b/a/e/a/wl2;->c:Ljava/util/List;

    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Lc/d/b/a/e/a/vl2;

    if-eqz v1, :cond_9

    iget-object v0, v0, Lc/d/b/a/e/a/wl2;->c:Ljava/util/List;

    goto :goto_3

    .line 14
    :cond_9
    iget-object v0, v7, Lc/d/b/a/e/a/vl2;->g:Ljava/lang/Object;

    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    :try_start_2
    iget v1, v7, Lc/d/b/a/e/a/vl2;->n:I

    add-int/lit8 v1, v1, -0x64

    iput v1, v7, Lc/d/b/a/e/a/vl2;->n:I

    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 15
    :goto_4
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    if-eqz v7, :cond_b

    .line 16
    iget-object v0, v7, Lc/d/b/a/e/a/vl2;->o:Ljava/lang/String;

    .line 17
    iget-object v1, v7, Lc/d/b/a/e/a/vl2;->p:Ljava/lang/String;

    .line 18
    iget-object v3, v7, Lc/d/b/a/e/a/vl2;->q:Ljava/lang/String;

    if-eqz v0, :cond_a

    .line 19
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 20
    invoke-virtual {v4}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v4

    check-cast v4, Lc/d/b/a/a/v/b/y0;

    invoke-virtual {v4, v0}, Lc/d/b/a/a/v/b/y0;->f(Ljava/lang/String;)V

    :cond_a
    if-eqz v3, :cond_c

    .line 21
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 22
    invoke-virtual {v4}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v4

    check-cast v4, Lc/d/b/a/a/v/b/y0;

    invoke-virtual {v4, v3}, Lc/d/b/a/a/v/b/y0;->h(Ljava/lang/String;)V

    goto :goto_5

    .line 23
    :cond_b
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v0, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 24
    invoke-virtual {v1}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v1

    check-cast v1, Lc/d/b/a/a/v/b/y0;

    .line 25
    invoke-virtual {v1}, Lc/d/b/a/a/v/b/y0;->a()V

    iget-object v3, v1, Lc/d/b/a/a/v/b/y0;->a:Ljava/lang/Object;

    monitor-enter v3

    :try_start_4
    iget-object v1, v1, Lc/d/b/a/a/v/b/y0;->i:Ljava/lang/String;

    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 26
    iget-object v0, v0, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 27
    invoke-virtual {v0}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v0

    check-cast v0, Lc/d/b/a/a/v/b/y0;

    invoke-virtual {v0}, Lc/d/b/a/a/v/b/y0;->i()Ljava/lang/String;

    move-result-object v3

    move-object v0, v1

    move-object v1, v2

    :cond_c
    :goto_5
    new-instance v4, Landroid/os/Bundle;

    const/4 v5, 0x1

    invoke-direct {v4, v5}, Landroid/os/Bundle;-><init>(I)V

    .line 28
    sget-object v5, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v6, v5, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 29
    invoke-virtual {v6}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v6

    check-cast v6, Lc/d/b/a/a/v/b/y0;

    invoke-virtual {v6}, Lc/d/b/a/a/v/b/y0;->g()Z

    move-result v6

    if-nez v6, :cond_e

    if-eqz v3, :cond_d

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_d

    const-string v6, "v_fp_vertical"

    invoke-virtual {v4, v6, v3}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_6

    :cond_d
    const-string v3, "v_fp_vertical"

    const-string v6, "no_hash"

    invoke-virtual {v4, v3, v6}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_e
    :goto_6
    if-eqz v0, :cond_f

    .line 30
    iget-object v3, v5, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 31
    invoke-virtual {v3}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v3

    check-cast v3, Lc/d/b/a/a/v/b/y0;

    invoke-virtual {v3}, Lc/d/b/a/a/v/b/y0;->e()Z

    move-result v3

    if-nez v3, :cond_f

    const-string v3, "fingerprint"

    invoke-virtual {v4, v3, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    const-string v0, "v_fp"

    invoke-virtual {v4, v0, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_f
    invoke-virtual {v4}, Landroid/os/Bundle;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_10

    move-object v2, v4

    :cond_10
    :goto_7
    new-instance v0, Lc/d/b/a/e/a/x51;

    invoke-direct {v0, v2}, Lc/d/b/a/e/a/x51;-><init>(Landroid/os/Bundle;)V

    return-object v0

    :catchall_1
    move-exception v0

    .line 32
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    throw v0

    :catchall_2
    move-exception v1

    .line 33
    :try_start_6
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :try_start_7
    throw v1

    :catchall_3
    move-exception v0

    .line 34
    monitor-exit v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    throw v0
.end method
