.class public final Lc/d/b/a/e/a/ob2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# static fields
.field public static final i:Lc/d/b/a/e/a/mc2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/mc2<",
            "Lc/d/b/a/e/a/lm1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final h:Landroid/content/Context;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/mc2;

    invoke-direct {v0}, Lc/d/b/a/e/a/mc2;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/ob2;->i:Lc/d/b/a/e/a/mc2;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;ILandroid/content/Context;)V
    .locals 7

    const-string v2, "fM+2CHmQ9w/8Zfq//jQXibLXoZEfFKuuxfO+/CXvUvI5oWQeLhPgA4FeAXGut4Yd"

    const-string v3, "NrkBarwcVBd/q/A0vftixkZykO/w4h/WpommgyrFhAI="

    const/16 v6, 0x1b

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    move v5, p3

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/lc2;-><init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xl0;II)V

    iput-object p4, p0, Lc/d/b/a/e/a/ob2;->h:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 9

    sget-object v0, Lc/d/b/a/e/a/xh0;->e:Lc/d/b/a/e/a/xh0;

    sget-object v1, Lc/d/b/a/e/a/ob2;->i:Lc/d/b/a/e/a/mc2;

    iget-object v2, p0, Lc/d/b/a/e/a/ob2;->h:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/mc2;->a(Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReference;

    move-result-object v1

    monitor-enter v1

    :try_start_0
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/lm1;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    iget-object v4, v2, Lc/d/b/a/e/a/lm1;->b:Ljava/lang/String;

    invoke-static {v4}, Lc/d/b/a/e/a/gb2;->a(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_0

    iget-object v4, v2, Lc/d/b/a/e/a/lm1;->b:Ljava/lang/String;

    const-string v5, "E"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    iget-object v2, v2, Lc/d/b/a/e/a/lm1;->b:Ljava/lang/String;

    const-string v4, "0000000000000000000000000000000000000000000000000000000000000000"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_9

    :cond_0
    const/4 v2, 0x0

    invoke-static {v2}, Lc/d/b/a/e/a/gb2;->a(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_1

    sget-object v4, Lc/d/b/a/e/a/xh0;->g:Lc/d/b/a/e/a/xh0;

    goto :goto_0

    :cond_1
    invoke-static {v2}, Lc/d/b/a/e/a/gb2;->a(Ljava/lang/String;)Z

    move-object v4, v0

    :goto_0
    const/4 v5, 0x1

    if-ne v4, v0, :cond_2

    move v0, v5

    goto :goto_1

    :cond_2
    move v0, v3

    .line 1
    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v6, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    const/4 v7, 0x2

    new-array v7, v7, [Ljava/lang/Object;

    iget-object v8, p0, Lc/d/b/a/e/a/ob2;->h:Landroid/content/Context;

    aput-object v8, v7, v3

    aput-object v0, v7, v5

    invoke-virtual {v6, v2, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    new-instance v5, Lc/d/b/a/e/a/lm1;

    invoke-direct {v5, v0}, Lc/d/b/a/e/a/lm1;-><init>(Ljava/lang/String;)V

    iget-object v0, v5, Lc/d/b/a/e/a/lm1;->b:Ljava/lang/String;

    invoke-static {v0}, Lc/d/b/a/e/a/gb2;->a(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, v5, Lc/d/b/a/e/a/lm1;->b:Ljava/lang/String;

    const-string v6, "E"

    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    :cond_3
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v4, 0x3

    if-eq v0, v4, :cond_5

    const/4 v4, 0x4

    if-eq v0, v4, :cond_4

    goto :goto_2

    :cond_4
    throw v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :cond_5
    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->a:Lc/d/b/a/e/a/eb2;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/eb2;->k:Ljava/util/concurrent/Future;

    if-eqz v0, :cond_6

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    :cond_6
    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->a:Lc/d/b/a/e/a/eb2;

    .line 4
    iget-object v0, v0, Lc/d/b/a/e/a/eb2;->j:Lc/d/b/a/e/a/w01;

    if-eqz v0, :cond_7

    .line 5
    invoke-virtual {v0}, Lc/d/b/a/e/a/w01;->W()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-virtual {v0}, Lc/d/b/a/e/a/w01;->k0()Ljava/lang/String;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catch_0
    :cond_7
    :try_start_2
    invoke-static {v2}, Lc/d/b/a/e/a/gb2;->a(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_8

    iput-object v2, v5, Lc/d/b/a/e/a/lm1;->b:Ljava/lang/String;

    :cond_8
    :goto_2
    invoke-virtual {v1, v5}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    :cond_9
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/lm1;

    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    monitor-enter v2

    if-eqz v0, :cond_f

    :try_start_3
    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    iget-object v4, v0, Lc/d/b/a/e/a/lm1;->b:Ljava/lang/String;

    .line 6
    iget-boolean v5, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_a

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_a
    iget-object v1, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    invoke-static {v1, v4}, Lc/d/b/a/e/a/w01;->v(Lc/d/b/a/e/a/w01;Ljava/lang/String;)V

    .line 7
    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    iget-wide v4, v0, Lc/d/b/a/e/a/lm1;->c:J

    .line 8
    iget-boolean v6, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_b

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_b
    iget-object v1, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    invoke-static {v1, v4, v5}, Lc/d/b/a/e/a/w01;->B(Lc/d/b/a/e/a/w01;J)V

    .line 9
    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    iget-object v4, v0, Lc/d/b/a/e/a/lm1;->d:Ljava/lang/String;

    .line 10
    iget-boolean v5, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_c

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_c
    iget-object v1, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    invoke-static {v1, v4}, Lc/d/b/a/e/a/w01;->A(Lc/d/b/a/e/a/w01;Ljava/lang/String;)V

    .line 11
    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    iget-object v4, v0, Lc/d/b/a/e/a/lm1;->e:Ljava/lang/String;

    .line 12
    iget-boolean v5, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_d

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_d
    iget-object v1, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    invoke-static {v1, v4}, Lc/d/b/a/e/a/w01;->L(Lc/d/b/a/e/a/w01;Ljava/lang/String;)V

    .line 13
    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    iget-object v0, v0, Lc/d/b/a/e/a/lm1;->f:Ljava/lang/String;

    .line 14
    iget-boolean v4, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_e

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_e
    iget-object v1, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/w01;->M(Lc/d/b/a/e/a/w01;Ljava/lang/String;)V

    .line 15
    :cond_f
    monitor-exit v2

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0

    :catchall_1
    move-exception v0

    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw v0
.end method
