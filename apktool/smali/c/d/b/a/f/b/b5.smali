.class public final Lc/d/b/a/f/b/b5;
.super Lc/d/b/a/f/b/n3;
.source ""


# instance fields
.field public final b:Lc/d/b/a/f/b/m9;

.field public c:Ljava/lang/Boolean;

.field public d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/m9;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lc/d/b/a/f/b/n3;-><init>()V

    const-string v0, "null reference"

    .line 2
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    iput-object p1, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    const/4 p1, 0x0

    iput-object p1, p0, Lc/d/b/a/f/b/b5;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final B0(Lc/d/b/a/f/b/p;Ljava/lang/String;)[B
    .locals 9

    invoke-static {p2}, Lb/v/c;->f(Ljava/lang/String;)Ljava/lang/String;

    const-string v0, "null reference"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p2, v0}, Lc/d/b/a/f/b/b5;->P1(Ljava/lang/String;Z)V

    iget-object v1, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v1}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 3
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->m:Lc/d/b/a/f/b/u3;

    .line 4
    iget-object v2, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v2}, Lc/d/b/a/f/b/m9;->O()Lc/d/b/a/f/b/q3;

    move-result-object v2

    iget-object v3, p1, Lc/d/b/a/f/b/p;->b:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "Log and bundle. event"

    invoke-virtual {v1, v3, v2}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 5
    iget-object v1, v1, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    .line 6
    iget-object v1, v1, Lc/d/b/a/f/b/w4;->n:Lc/d/b/a/b/k/b;

    .line 7
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->d()J

    move-result-wide v1

    const-wide/32 v3, 0xf4240

    div-long/2addr v1, v3

    iget-object v5, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v5}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object v5

    new-instance v6, Lc/d/b/a/f/b/n5;

    invoke-direct {v6, p0, p1, p2}, Lc/d/b/a/f/b/n5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/p;Ljava/lang/String;)V

    .line 8
    invoke-virtual {v5}, Lc/d/b/a/f/b/t5;->j()V

    new-instance v7, Lc/d/b/a/f/b/u4;

    const-string v8, "Task exception on worker thread"

    invoke-direct {v7, v5, v6, v0, v8}, Lc/d/b/a/f/b/u4;-><init>(Lc/d/b/a/f/b/t4;Ljava/util/concurrent/Callable;ZLjava/lang/String;)V

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    iget-object v6, v5, Lc/d/b/a/f/b/t4;->c:Lc/d/b/a/f/b/x4;

    if-ne v0, v6, :cond_0

    invoke-virtual {v7}, Ljava/util/concurrent/FutureTask;->run()V

    goto :goto_0

    :cond_0
    invoke-virtual {v5, v7}, Lc/d/b/a/f/b/t4;->u(Lc/d/b/a/f/b/u4;)V

    .line 9
    :goto_0
    :try_start_0
    invoke-virtual {v7}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    if-nez v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 10
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string v5, "Log and bundle returned null. appId"

    .line 11
    invoke-static {p2}, Lc/d/b/a/f/b/s3;->s(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v0, v5, v6}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    new-array v0, v0, [B

    :cond_1
    iget-object v5, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 12
    iget-object v5, v5, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    .line 13
    iget-object v5, v5, Lc/d/b/a/f/b/w4;->n:Lc/d/b/a/b/k/b;

    .line 14
    invoke-interface {v5}, Lc/d/b/a/b/k/b;->d()J

    move-result-wide v5

    div-long/2addr v5, v3

    iget-object v3, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v3}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object v3

    .line 15
    iget-object v3, v3, Lc/d/b/a/f/b/s3;->m:Lc/d/b/a/f/b/u3;

    const-string v4, "Log and bundle processed. event, size, time_ms"

    .line 16
    iget-object v7, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v7}, Lc/d/b/a/f/b/m9;->O()Lc/d/b/a/f/b/q3;

    move-result-object v7

    iget-object v8, p1, Lc/d/b/a/f/b/p;->b:Ljava/lang/String;

    invoke-virtual {v7, v8}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    array-length v8, v0

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    sub-long/2addr v5, v1

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v3, v4, v7, v8, v1}, Lc/d/b/a/f/b/u3;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v0

    :goto_1
    iget-object v1, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v1}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 17
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    .line 18
    invoke-static {p2}, Lc/d/b/a/f/b/s3;->s(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    iget-object v2, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v2}, Lc/d/b/a/f/b/m9;->O()Lc/d/b/a/f/b/q3;

    move-result-object v2

    iget-object p1, p1, Lc/d/b/a/f/b/p;->b:Ljava/lang/String;

    invoke-virtual {v2, p1}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "Failed to log and bundle. appId, event, error"

    invoke-virtual {v1, v2, p2, p1, v0}, Lc/d/b/a/f/b/u3;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final C0(Lc/d/b/a/f/b/ba;)V
    .locals 2

    invoke-static {}, Lc/d/b/a/e/d/v8;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    .line 2
    iget-object v0, v0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 3
    sget-object v1, Lc/d/b/a/f/b/r;->J0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p1, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    invoke-static {v0}, Lb/v/c;->f(Ljava/lang/String;)Ljava/lang/String;

    iget-object v0, p1, Lc/d/b/a/f/b/ba;->x:Ljava/lang/String;

    const-string v1, "null reference"

    .line 4
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, Lc/d/b/a/f/b/m5;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/f/b/m5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;)V

    iget-object p1, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {p1}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/f/b/t4;->y()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/f/b/m5;->run()V

    return-void

    :cond_0
    iget-object p1, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {p1}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object p1

    invoke-virtual {p1, v0}, Lc/d/b/a/f/b/t4;->w(Ljava/lang/Runnable;)V

    :cond_1
    return-void
.end method

.method public final J1(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/f/b/t4;->y()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    invoke-virtual {v0, p1}, Lc/d/b/a/f/b/t4;->v(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final P1(Ljava/lang/String;Z)V
    .locals 4

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_7

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p2, :cond_3

    :try_start_0
    iget-object p2, p0, Lc/d/b/a/f/b/b5;->c:Ljava/lang/Boolean;

    if-nez p2, :cond_2

    const-string p2, "com.google.android.gms"

    iget-object v2, p0, Lc/d/b/a/f/b/b5;->d:Ljava/lang/String;

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    iget-object p2, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 1
    iget-object p2, p2, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    .line 2
    iget-object p2, p2, Lc/d/b/a/f/b/w4;->a:Landroid/content/Context;

    .line 3
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    move-result v2

    invoke-static {p2, v2}, Lb/v/c;->I(Landroid/content/Context;I)Z

    move-result p2

    if-nez p2, :cond_1

    iget-object p2, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 4
    iget-object p2, p2, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    .line 5
    iget-object p2, p2, Lc/d/b/a/f/b/w4;->a:Landroid/content/Context;

    .line 6
    invoke-static {p2}, Lc/d/b/a/b/g;->a(Landroid/content/Context;)Lc/d/b/a/b/g;

    move-result-object p2

    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    move-result v2

    invoke-virtual {p2, v2}, Lc/d/b/a/b/g;->b(I)Z

    move-result p2

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    move p2, v0

    goto :goto_1

    :cond_1
    :goto_0
    move p2, v1

    :goto_1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    iput-object p2, p0, Lc/d/b/a/f/b/b5;->c:Ljava/lang/Boolean;

    :cond_2
    iget-object p2, p0, Lc/d/b/a/f/b/b5;->c:Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_5

    :cond_3
    iget-object p2, p0, Lc/d/b/a/f/b/b5;->d:Ljava/lang/String;

    if-nez p2, :cond_4

    iget-object p2, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 7
    iget-object p2, p2, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    .line 8
    iget-object p2, p2, Lc/d/b/a/f/b/w4;->a:Landroid/content/Context;

    .line 9
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    move-result v2

    .line 10
    sget-boolean v3, Lc/d/b/a/b/f;->a:Z

    invoke-static {p2, v2, p1}, Lb/v/c;->W(Landroid/content/Context;ILjava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_4

    .line 11
    iput-object p1, p0, Lc/d/b/a/f/b/b5;->d:Ljava/lang/String;

    :cond_4
    iget-object p2, p0, Lc/d/b/a/f/b/b5;->d:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_6

    :cond_5
    return-void

    :cond_6
    new-instance p2, Ljava/lang/SecurityException;

    const-string v2, "Unknown calling package name \'%s\'."

    new-array v1, v1, [Ljava/lang/Object;

    aput-object p1, v1, v0

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception p2

    iget-object v0, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 12
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    .line 13
    invoke-static {p1}, Lc/d/b/a/f/b/s3;->s(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string v1, "Measurement Service called with invalid calling package. appId"

    invoke-virtual {v0, v1, p1}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    throw p2

    :cond_7
    iget-object p1, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {p1}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object p1

    .line 14
    iget-object p1, p1, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string p2, "Measurement Service called without app package"

    .line 15
    invoke-virtual {p1, p2}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    new-instance p1, Ljava/lang/SecurityException;

    invoke-direct {p1, p2}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final T1(Lc/d/b/a/f/b/ba;)V
    .locals 3

    const-string v0, "null reference"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v0, p1, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/f/b/b5;->P1(Ljava/lang/String;Z)V

    iget-object v0, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 3
    iget-object v0, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    invoke-virtual {v0}, Lc/d/b/a/f/b/w4;->t()Lc/d/b/a/f/b/w9;

    move-result-object v0

    .line 4
    iget-object v1, p1, Lc/d/b/a/f/b/ba;->c:Ljava/lang/String;

    iget-object v2, p1, Lc/d/b/a/f/b/ba;->s:Ljava/lang/String;

    iget-object p1, p1, Lc/d/b/a/f/b/ba;->w:Ljava/lang/String;

    invoke-virtual {v0, v1, v2, p1}, Lc/d/b/a/f/b/w9;->c0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    return-void
.end method

.method public final W2(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 8

    new-instance v7, Lc/d/b/a/f/b/r5;

    move-object v0, v7

    move-object v1, p0

    move-object v2, p4

    move-object v3, p5

    move-object v4, p3

    move-wide v5, p1

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/f/b/r5;-><init>(Lc/d/b/a/f/b/b5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    invoke-virtual {p0, v7}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final Z2(Lc/d/b/a/f/b/v9;Lc/d/b/a/f/b/ba;)V
    .locals 1

    const-string v0, "null reference"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-virtual {p0, p2}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    new-instance v0, Lc/d/b/a/f/b/q5;

    invoke-direct {v0, p0, p1, p2}, Lc/d/b/a/f/b/q5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/v9;Lc/d/b/a/f/b/ba;)V

    invoke-virtual {p0, v0}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final d3(Lc/d/b/a/f/b/ba;)V
    .locals 2

    iget-object v0, p1, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/f/b/b5;->P1(Ljava/lang/String;Z)V

    new-instance v0, Lc/d/b/a/f/b/j5;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/f/b/j5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;)V

    invoke-virtual {p0, v0}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final e3(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lc/d/b/a/f/b/na;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/f/b/b5;->P1(Ljava/lang/String;Z)V

    iget-object v0, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    new-instance v1, Lc/d/b/a/f/b/k5;

    invoke-direct {v1, p0, p1, p2, p3}, Lc/d/b/a/f/b/k5;-><init>(Lc/d/b/a/f/b/b5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/t4;->t(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    move-result-object p1

    check-cast p1, Ljava/util/concurrent/FutureTask;

    :try_start_0
    invoke-virtual {p1}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    :goto_0
    iget-object p2, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {p2}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object p2

    .line 1
    iget-object p2, p2, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string p3, "Failed to get conditional user properties as"

    .line 2
    invoke-virtual {p2, p3, p1}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final h0(Lc/d/b/a/f/b/na;)V
    .locals 2

    const-string v0, "null reference"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v1, p1, Lc/d/b/a/f/b/na;->d:Lc/d/b/a/f/b/v9;

    .line 3
    invoke-static {v1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    iget-object v0, p1, Lc/d/b/a/f/b/na;->b:Ljava/lang/String;

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/f/b/b5;->P1(Ljava/lang/String;Z)V

    new-instance v0, Lc/d/b/a/f/b/na;

    invoke-direct {v0, p1}, Lc/d/b/a/f/b/na;-><init>(Lc/d/b/a/f/b/na;)V

    new-instance p1, Lc/d/b/a/f/b/g5;

    invoke-direct {p1, p0, v0}, Lc/d/b/a/f/b/g5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/na;)V

    invoke-virtual {p0, p1}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final h3(Lc/d/b/a/f/b/na;Lc/d/b/a/f/b/ba;)V
    .locals 2

    const-string v0, "null reference"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v1, p1, Lc/d/b/a/f/b/na;->d:Lc/d/b/a/f/b/v9;

    .line 3
    invoke-static {v1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    invoke-virtual {p0, p2}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    new-instance v0, Lc/d/b/a/f/b/na;

    invoke-direct {v0, p1}, Lc/d/b/a/f/b/na;-><init>(Lc/d/b/a/f/b/na;)V

    iget-object p1, p2, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    iput-object p1, v0, Lc/d/b/a/f/b/na;->b:Ljava/lang/String;

    new-instance p1, Lc/d/b/a/f/b/d5;

    invoke-direct {p1, p0, v0, p2}, Lc/d/b/a/f/b/d5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/na;Lc/d/b/a/f/b/ba;)V

    invoke-virtual {p0, p1}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final j2(Lc/d/b/a/f/b/p;Lc/d/b/a/f/b/ba;)V
    .locals 1

    const-string v0, "null reference"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-virtual {p0, p2}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    new-instance v0, Lc/d/b/a/f/b/l5;

    invoke-direct {v0, p0, p1, p2}, Lc/d/b/a/f/b/l5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/p;Lc/d/b/a/f/b/ba;)V

    invoke-virtual {p0, v0}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final j3(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/f/b/ba;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc/d/b/a/f/b/ba;",
            ")",
            "Ljava/util/List<",
            "Lc/d/b/a/f/b/na;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0, p3}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    iget-object v0, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    new-instance v1, Lc/d/b/a/f/b/h5;

    invoke-direct {v1, p0, p3, p1, p2}, Lc/d/b/a/f/b/h5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/t4;->t(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    move-result-object p1

    check-cast p1, Ljava/util/concurrent/FutureTask;

    :try_start_0
    invoke-virtual {p1}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    :goto_0
    iget-object p2, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {p2}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object p2

    .line 1
    iget-object p2, p2, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string p3, "Failed to get conditional user properties"

    .line 2
    invoke-virtual {p2, p3, p1}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final k2(Lc/d/b/a/f/b/ba;)Ljava/lang/String;
    .locals 5

    invoke-virtual {p0, p1}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    iget-object v0, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 1
    iget-object v1, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    invoke-virtual {v1}, Lc/d/b/a/f/b/w4;->n()Lc/d/b/a/f/b/t4;

    move-result-object v1

    new-instance v2, Lc/d/b/a/f/b/q9;

    invoke-direct {v2, v0, p1}, Lc/d/b/a/f/b/q9;-><init>(Lc/d/b/a/f/b/m9;Lc/d/b/a/f/b/ba;)V

    invoke-virtual {v1, v2}, Lc/d/b/a/f/b/t4;->t(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    move-result-object v1

    const-wide/16 v2, 0x7530

    :try_start_0
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;
    :try_end_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    check-cast v1, Ljava/util/concurrent/FutureTask;

    :try_start_1
    invoke-virtual {v1, v2, v3, v4}, Ljava/util/concurrent/FutureTask;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;
    :try_end_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception v1

    goto :goto_0

    :catch_1
    move-exception v1

    goto :goto_0

    :catch_2
    move-exception v1

    :goto_0
    iget-object v0, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    invoke-virtual {v0}, Lc/d/b/a/f/b/w4;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 2
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    .line 3
    iget-object p1, p1, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    invoke-static {p1}, Lc/d/b/a/f/b/s3;->s(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string v2, "Failed to get app instance id. appId"

    invoke-virtual {v0, v2, p1, v1}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v1, 0x0

    :goto_1
    return-object v1
.end method

.method public final n0(Ljava/lang/String;Ljava/lang/String;ZLc/d/b/a/f/b/ba;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Lc/d/b/a/f/b/ba;",
            ")",
            "Ljava/util/List<",
            "Lc/d/b/a/f/b/v9;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0, p4}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    iget-object v0, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    new-instance v1, Lc/d/b/a/f/b/f5;

    invoke-direct {v1, p0, p4, p1, p2}, Lc/d/b/a/f/b/f5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/t4;->t(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    move-result-object p1

    check-cast p1, Ljava/util/concurrent/FutureTask;

    :try_start_0
    invoke-virtual {p1}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    new-instance p2, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    invoke-direct {p2, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/f/b/x9;

    if-nez p3, :cond_1

    iget-object v1, v0, Lc/d/b/a/f/b/x9;->c:Ljava/lang/String;

    invoke-static {v1}, Lc/d/b/a/f/b/w9;->r0(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    :cond_1
    new-instance v1, Lc/d/b/a/f/b/v9;

    invoke-direct {v1, v0}, Lc/d/b/a/f/b/v9;-><init>(Lc/d/b/a/f/b/x9;)V

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_2
    return-object p2

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    :goto_1
    iget-object p2, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {p2}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object p2

    .line 1
    iget-object p2, p2, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    .line 2
    iget-object p3, p4, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    invoke-static {p3}, Lc/d/b/a/f/b/s3;->s(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p3

    const-string p4, "Failed to query user properties. appId"

    invoke-virtual {p2, p4, p3, p1}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final n1(Lc/d/b/a/f/b/ba;)V
    .locals 1

    invoke-virtual {p0, p1}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    new-instance v0, Lc/d/b/a/f/b/e5;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/f/b/e5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;)V

    invoke-virtual {p0, v0}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final r0(Lc/d/b/a/f/b/ba;)V
    .locals 1

    invoke-virtual {p0, p1}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    new-instance v0, Lc/d/b/a/f/b/s5;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/f/b/s5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;)V

    invoke-virtual {p0, v0}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final r1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z)",
            "Ljava/util/List<",
            "Lc/d/b/a/f/b/v9;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/f/b/b5;->P1(Ljava/lang/String;Z)V

    iget-object v0, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    new-instance v1, Lc/d/b/a/f/b/i5;

    invoke-direct {v1, p0, p1, p2, p3}, Lc/d/b/a/f/b/i5;-><init>(Lc/d/b/a/f/b/b5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/t4;->t(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    move-result-object p2

    check-cast p2, Ljava/util/concurrent/FutureTask;

    :try_start_0
    invoke-virtual {p2}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    new-instance p3, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    invoke-direct {p3, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/f/b/x9;

    if-nez p4, :cond_1

    iget-object v1, v0, Lc/d/b/a/f/b/x9;->c:Ljava/lang/String;

    invoke-static {v1}, Lc/d/b/a/f/b/w9;->r0(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    :cond_1
    new-instance v1, Lc/d/b/a/f/b/v9;

    invoke-direct {v1, v0}, Lc/d/b/a/f/b/v9;-><init>(Lc/d/b/a/f/b/x9;)V

    invoke-virtual {p3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_2
    return-object p3

    :catch_0
    move-exception p2

    goto :goto_1

    :catch_1
    move-exception p2

    :goto_1
    iget-object p3, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {p3}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object p3

    .line 1
    iget-object p3, p3, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    .line 2
    invoke-static {p1}, Lc/d/b/a/f/b/s3;->s(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string p4, "Failed to get user properties as. appId"

    invoke-virtual {p3, p4, p1, p2}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final s2(Landroid/os/Bundle;Lc/d/b/a/f/b/ba;)V
    .locals 2

    invoke-static {}, Lc/d/b/a/e/d/ga;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    .line 2
    iget-object v0, v0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 3
    sget-object v1, Lc/d/b/a/f/b/r;->A0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p2}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    new-instance v0, Lc/d/b/a/f/b/a5;

    invoke-direct {v0, p0, p2, p1}, Lc/d/b/a/f/b/a5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;Landroid/os/Bundle;)V

    invoke-virtual {p0, v0}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method
