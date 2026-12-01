.class public final Lc/d/b/a/b/i/t;
.super Lc/d/b/a/e/c/d;
.source ""


# instance fields
.field public final synthetic a:Lc/d/b/a/b/i/b;


# direct methods
.method public constructor <init>(Lc/d/b/a/b/i/b;Landroid/os/Looper;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    invoke-direct {p0, p2}, Lc/d/b/a/e/c/d;-><init>(Landroid/os/Looper;)V

    return-void
.end method

.method public static final a(Landroid/os/Message;)Z
    .locals 2

    iget p0, p0, Landroid/os/Message;->what:I

    const/4 v0, 0x1

    const/4 v1, 0x2

    if-eq p0, v1, :cond_1

    if-eq p0, v0, :cond_1

    const/4 v1, 0x7

    if-ne p0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    return v0
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    iget-object v0, v0, Lc/d/b/a/b/i/b;->u:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    iget v1, p1, Landroid/os/Message;->arg1:I

    if-eq v0, v1, :cond_1

    invoke-static {p1}, Lc/d/b/a/b/i/t;->a(Landroid/os/Message;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/b/i/u;

    invoke-virtual {p1}, Lc/d/b/a/b/i/u;->a()V

    invoke-virtual {p1}, Lc/d/b/a/b/i/u;->c()V

    :cond_0
    return-void

    .line 2
    :cond_1
    iget v0, p1, Landroid/os/Message;->what:I

    const/4 v1, 0x4

    const/4 v2, 0x1

    const/4 v3, 0x5

    if-eq v0, v2, :cond_3

    const/4 v4, 0x7

    if-eq v0, v4, :cond_3

    if-ne v0, v1, :cond_2

    iget-object v0, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    if-ne v0, v3, :cond_4

    :cond_3
    :goto_0
    iget-object v0, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    invoke-virtual {v0}, Lc/d/b/a/b/i/b;->j()Z

    move-result v0

    if-eqz v0, :cond_14

    :cond_4
    iget v0, p1, Landroid/os/Message;->what:I

    const/16 v4, 0x8

    const/4 v5, 0x3

    const/4 v6, 0x0

    if-ne v0, v1, :cond_8

    iget-object v0, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    new-instance v1, Lc/d/b/a/b/b;

    iget p1, p1, Landroid/os/Message;->arg2:I

    invoke-direct {v1, p1}, Lc/d/b/a/b/b;-><init>(I)V

    .line 3
    iput-object v1, v0, Lc/d/b/a/b/i/b;->r:Lc/d/b/a/b/b;

    .line 4
    invoke-static {v0}, Lc/d/b/a/b/i/b;->m(Lc/d/b/a/b/i/b;)Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    .line 5
    iget-boolean v0, p1, Lc/d/b/a/b/i/b;->s:Z

    if-eqz v0, :cond_5

    goto :goto_1

    .line 6
    :cond_5
    invoke-virtual {p1, v5, v6}, Lc/d/b/a/b/i/b;->o(ILandroid/os/IInterface;)V

    return-void

    .line 7
    :cond_6
    :goto_1
    iget-object p1, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    .line 8
    iget-object v0, p1, Lc/d/b/a/b/i/b;->r:Lc/d/b/a/b/b;

    if-eqz v0, :cond_7

    goto :goto_2

    .line 9
    :cond_7
    new-instance v0, Lc/d/b/a/b/b;

    invoke-direct {v0, v4}, Lc/d/b/a/b/b;-><init>(I)V

    :goto_2
    iget-object p1, p1, Lc/d/b/a/b/i/b;->i:Lc/d/b/a/b/i/b$c;

    check-cast p1, Lc/d/b/a/b/i/b$d;

    invoke-virtual {p1, v0}, Lc/d/b/a/b/i/b$d;->a(Lc/d/b/a/b/b;)V

    iget-object p1, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    .line 10
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    return-void

    :cond_8
    if-ne v0, v3, :cond_a

    .line 11
    iget-object p1, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    .line 12
    iget-object v0, p1, Lc/d/b/a/b/i/b;->r:Lc/d/b/a/b/b;

    if-eqz v0, :cond_9

    goto :goto_3

    .line 13
    :cond_9
    new-instance v0, Lc/d/b/a/b/b;

    invoke-direct {v0, v4}, Lc/d/b/a/b/b;-><init>(I)V

    :goto_3
    iget-object p1, p1, Lc/d/b/a/b/i/b;->i:Lc/d/b/a/b/i/b$c;

    check-cast p1, Lc/d/b/a/b/i/b$d;

    invoke-virtual {p1, v0}, Lc/d/b/a/b/i/b$d;->a(Lc/d/b/a/b/b;)V

    iget-object p1, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    .line 14
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    return-void

    :cond_a
    if-ne v0, v5, :cond_c

    .line 15
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    instance-of v1, v0, Landroid/app/PendingIntent;

    if-eqz v1, :cond_b

    move-object v6, v0

    check-cast v6, Landroid/app/PendingIntent;

    :cond_b
    new-instance v0, Lc/d/b/a/b/b;

    iget p1, p1, Landroid/os/Message;->arg2:I

    invoke-direct {v0, p1, v6}, Lc/d/b/a/b/b;-><init>(ILandroid/app/PendingIntent;)V

    iget-object p1, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    iget-object p1, p1, Lc/d/b/a/b/i/b;->i:Lc/d/b/a/b/i/b$c;

    check-cast p1, Lc/d/b/a/b/i/b$d;

    invoke-virtual {p1, v0}, Lc/d/b/a/b/i/b$d;->a(Lc/d/b/a/b/b;)V

    iget-object p1, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    .line 16
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    return-void

    :cond_c
    const/4 v1, 0x6

    if-ne v0, v1, :cond_e

    .line 17
    iget-object v0, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    .line 18
    invoke-virtual {v0, v3, v6}, Lc/d/b/a/b/i/b;->o(ILandroid/os/IInterface;)V

    .line 19
    iget-object v0, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    .line 20
    iget-object v0, v0, Lc/d/b/a/b/i/b;->n:Lc/d/b/a/b/i/b$a;

    if-eqz v0, :cond_d

    .line 21
    iget p1, p1, Landroid/os/Message;->arg2:I

    invoke-interface {v0, p1}, Lc/d/b/a/b/i/b$a;->a(I)V

    :cond_d
    iget-object p1, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    .line 22
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    iget-object p1, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    invoke-static {p1, v3, v2, v6}, Lc/d/b/a/b/i/b;->n(Lc/d/b/a/b/i/b;IILandroid/os/IInterface;)Z

    return-void

    :cond_e
    const/4 v1, 0x2

    if-ne v0, v1, :cond_10

    iget-object v0, p0, Lc/d/b/a/b/i/t;->a:Lc/d/b/a/b/i/b;

    invoke-virtual {v0}, Lc/d/b/a/b/i/b;->i()Z

    move-result v0

    if-eqz v0, :cond_f

    goto :goto_4

    .line 24
    :cond_f
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/b/i/u;

    invoke-virtual {p1}, Lc/d/b/a/b/i/u;->a()V

    invoke-virtual {p1}, Lc/d/b/a/b/i/u;->c()V

    return-void

    .line 25
    :cond_10
    :goto_4
    invoke-static {p1}, Lc/d/b/a/b/i/t;->a(Landroid/os/Message;)Z

    move-result v0

    if-eqz v0, :cond_13

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lc/d/b/a/b/i/u;

    .line 26
    monitor-enter v0

    :try_start_0
    iget-object p1, v0, Lc/d/b/a/b/i/u;->a:Ljava/lang/Object;

    iget-boolean v1, v0, Lc/d/b/a/b/i/u;->b:Z

    if-eqz v1, :cond_11

    const-string v1, "GmsClient"

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    add-int/lit8 v4, v4, 0x2f

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v4, "Callback proxy "

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " being reused. This is not safe."

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_11
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz p1, :cond_12

    :try_start_1
    invoke-virtual {v0, p1}, Lc/d/b/a/b/i/u;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_5

    :catch_0
    move-exception p1

    throw p1

    :cond_12
    :goto_5
    monitor-enter v0

    :try_start_2
    iput-boolean v2, v0, Lc/d/b/a/b/i/u;->b:Z

    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v0}, Lc/d/b/a/b/i/u;->c()V

    return-void

    :catchall_0
    move-exception p1

    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1

    :catchall_1
    move-exception p1

    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw p1

    .line 27
    :cond_13
    iget p1, p1, Landroid/os/Message;->what:I

    const/16 v0, 0x2d

    const-string v1, "Don\'t know how to handle message: "

    invoke-static {v0, v1, p1}, Lc/a/a/a/a;->o(ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    const-string v1, "GmsClient"

    invoke-static {v1, p1, v0}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void

    .line 28
    :cond_14
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/b/i/u;

    invoke-virtual {p1}, Lc/d/b/a/b/i/u;->a()V

    invoke-virtual {p1}, Lc/d/b/a/b/i/u;->c()V

    return-void
.end method
