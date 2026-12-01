.class public final synthetic Lc/d/d/k/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/d/k/c;


# direct methods
.method public constructor <init>(Lc/d/d/k/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/d/k/b;->b:Lc/d/d/k/c;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 13

    iget-object v0, p0, Lc/d/d/k/b;->b:Lc/d/d/k/c;

    .line 1
    sget-object v1, Lc/d/d/k/c;->k:Ljava/lang/Object;

    .line 2
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    sget-object v1, Lc/d/d/k/c;->k:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, Lc/d/d/k/c;->a:Lc/d/d/c;

    .line 4
    invoke-virtual {v2}, Lc/d/d/c;->a()V

    iget-object v2, v2, Lc/d/d/c;->a:Landroid/content/Context;

    const-string v3, "generatefid.lock"

    .line 5
    invoke-static {v2, v3}, Lc/d/d/k/a;->a(Landroid/content/Context;Ljava/lang/String;)Lc/d/d/k/a;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    :try_start_1
    iget-object v3, v0, Lc/d/d/k/c;->c:Lc/d/d/k/j/c;

    invoke-virtual {v3}, Lc/d/d/k/j/c;->b()Lc/d/d/k/j/d;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    if-eqz v2, :cond_0

    :try_start_2
    invoke-virtual {v2}, Lc/d/d/k/a;->b()V

    :cond_0
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 6
    :try_start_3
    invoke-virtual {v3}, Lc/d/d/k/j/d;->f()Lc/d/d/k/j/c$a;

    move-result-object v2

    sget-object v4, Lc/d/d/k/j/c$a;->f:Lc/d/d/k/j/c$a;

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-ne v2, v4, :cond_1

    move v2, v5

    goto :goto_0

    :cond_1
    move v2, v6

    :goto_0
    if-nez v2, :cond_6

    .line 7
    invoke-virtual {v3}, Lc/d/d/k/j/d;->f()Lc/d/d/k/j/c$a;

    move-result-object v2

    sget-object v7, Lc/d/d/k/j/c$a;->d:Lc/d/d/k/j/c$a;

    if-ne v2, v7, :cond_2

    move v2, v5

    goto :goto_1

    :cond_2
    move v2, v6

    :goto_1
    if-eqz v2, :cond_3

    goto :goto_4

    .line 8
    :cond_3
    iget-object v2, v0, Lc/d/d/k/c;->d:Lc/d/d/k/i;

    .line 9
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3}, Lc/d/d/k/j/d;->a()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v3}, Lc/d/d/k/j/d;->g()J

    move-result-wide v7

    invoke-virtual {v3}, Lc/d/d/k/j/d;->b()J

    move-result-wide v9

    add-long/2addr v9, v7

    invoke-virtual {v2}, Lc/d/d/k/i;->a()J

    move-result-wide v7

    sget-wide v11, Lc/d/d/k/i;->a:J

    add-long/2addr v7, v11

    cmp-long v2, v9, v7

    if-gez v2, :cond_5

    :goto_2
    move v2, v5

    goto :goto_3

    :cond_5
    move v2, v6

    :goto_3
    if-eqz v2, :cond_10

    .line 10
    invoke-virtual {v0, v3}, Lc/d/d/k/c;->a(Lc/d/d/k/j/d;)Lc/d/d/k/j/d;

    move-result-object v2

    goto :goto_5

    :cond_6
    :goto_4
    invoke-virtual {v0, v3}, Lc/d/d/k/c;->h(Lc/d/d/k/j/d;)Lc/d/d/k/j/d;

    move-result-object v2
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 11
    :goto_5
    monitor-enter v1

    :try_start_4
    iget-object v3, v0, Lc/d/d/k/c;->a:Lc/d/d/c;

    .line 12
    invoke-virtual {v3}, Lc/d/d/c;->a()V

    iget-object v3, v3, Lc/d/d/c;->a:Landroid/content/Context;

    const-string v7, "generatefid.lock"

    .line 13
    invoke-static {v3, v7}, Lc/d/d/k/a;->a(Landroid/content/Context;Ljava/lang/String;)Lc/d/d/k/a;

    move-result-object v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    iget-object v7, v0, Lc/d/d/k/c;->c:Lc/d/d/k/j/c;

    invoke-virtual {v7, v2}, Lc/d/d/k/j/c;->a(Lc/d/d/k/j/d;)Lc/d/d/k/j/d;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    if-eqz v3, :cond_7

    :try_start_6
    invoke-virtual {v3}, Lc/d/d/k/a;->b()V

    :cond_7
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 14
    invoke-virtual {v2}, Lc/d/d/k/j/d;->f()Lc/d/d/k/j/c$a;

    move-result-object v1

    sget-object v3, Lc/d/d/k/j/c$a;->e:Lc/d/d/k/j/c$a;

    if-ne v1, v3, :cond_8

    move v1, v5

    goto :goto_6

    :cond_8
    move v1, v6

    :goto_6
    if-eqz v1, :cond_9

    .line 15
    move-object v1, v2

    check-cast v1, Lc/d/d/k/j/a;

    .line 16
    iget-object v1, v1, Lc/d/d/k/j/a;->b:Ljava/lang/String;

    .line 17
    iput-object v1, v0, Lc/d/d/k/c;->i:Ljava/lang/String;

    .line 18
    :cond_9
    invoke-virtual {v2}, Lc/d/d/k/j/d;->f()Lc/d/d/k/j/c$a;

    move-result-object v1

    if-ne v1, v4, :cond_a

    goto :goto_7

    :cond_a
    move v5, v6

    :goto_7
    if-eqz v5, :cond_b

    .line 19
    new-instance v1, Lc/d/d/k/e;

    sget-object v3, Lc/d/d/k/e$a;->b:Lc/d/d/k/e$a;

    invoke-direct {v1, v3}, Lc/d/d/k/e;-><init>(Lc/d/d/k/e$a;)V

    goto :goto_8

    :cond_b
    invoke-virtual {v2}, Lc/d/d/k/j/d;->h()Z

    move-result v1

    if-eqz v1, :cond_c

    new-instance v1, Ljava/io/IOException;

    const-string v3, "cleared fid due to auth error"

    invoke-direct {v1, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    :goto_8
    invoke-virtual {v0, v2, v1}, Lc/d/d/k/c;->i(Lc/d/d/k/j/d;Ljava/lang/Exception;)V

    goto :goto_a

    .line 20
    :cond_c
    iget-object v3, v0, Lc/d/d/k/c;->g:Ljava/lang/Object;

    monitor-enter v3

    :try_start_7
    iget-object v0, v0, Lc/d/d/k/c;->j:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_d
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/d/k/h;

    invoke-interface {v1, v2}, Lc/d/d/k/h;->b(Lc/d/d/k/j/d;)Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    goto :goto_9

    :cond_e
    monitor-exit v3

    goto :goto_a

    :catchall_0
    move-exception v0

    monitor-exit v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    throw v0

    :catchall_1
    move-exception v0

    if-eqz v3, :cond_f

    .line 21
    :try_start_8
    invoke-virtual {v3}, Lc/d/d/k/a;->b()V

    :cond_f
    throw v0

    :catchall_2
    move-exception v0

    monitor-exit v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    throw v0

    :catch_0
    move-exception v1

    .line 22
    invoke-virtual {v0, v3, v1}, Lc/d/d/k/c;->i(Lc/d/d/k/j/d;Ljava/lang/Exception;)V

    :cond_10
    :goto_a
    return-void

    :catchall_3
    move-exception v0

    if-eqz v2, :cond_11

    .line 23
    :try_start_9
    invoke-virtual {v2}, Lc/d/d/k/a;->b()V

    :cond_11
    throw v0

    :catchall_4
    move-exception v0

    monitor-exit v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    throw v0
.end method
