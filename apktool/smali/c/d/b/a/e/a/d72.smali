.class public final Lc/d/b/a/e/a/d72;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final c:Landroid/os/ConditionVariable;

.field public static volatile d:Lc/d/b/a/e/a/co2;

.field public static volatile e:Ljava/util/Random;


# instance fields
.field public final a:Lc/d/b/a/e/a/eb2;

.field public volatile b:Ljava/lang/Boolean;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroid/os/ConditionVariable;

    invoke-direct {v0}, Landroid/os/ConditionVariable;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/d72;->c:Landroid/os/ConditionVariable;

    const/4 v0, 0x0

    sput-object v0, Lc/d/b/a/e/a/d72;->d:Lc/d/b/a/e/a/co2;

    sput-object v0, Lc/d/b/a/e/a/d72;->e:Ljava/util/Random;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/eb2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/d72;->a:Lc/d/b/a/e/a/eb2;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/eb2;->b:Ljava/util/concurrent/ExecutorService;

    .line 2
    new-instance v0, Lc/d/b/a/e/a/d62;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/d62;-><init>(Lc/d/b/a/e/a/d72;)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static b()Ljava/util/Random;
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/d72;->e:Ljava/util/Random;

    if-nez v0, :cond_1

    const-class v0, Lc/d/b/a/e/a/d72;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lc/d/b/a/e/a/d72;->e:Ljava/util/Random;

    if-nez v1, :cond_0

    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    sput-object v1, Lc/d/b/a/e/a/d72;->e:Ljava/util/Random;

    :cond_0
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    :goto_0
    sget-object v0, Lc/d/b/a/e/a/d72;->e:Ljava/util/Random;

    return-object v0
.end method


# virtual methods
.method public final a(IIJLjava/lang/String;Ljava/lang/Exception;)V
    .locals 4

    :try_start_0
    sget-object v0, Lc/d/b/a/e/a/d72;->c:Landroid/os/ConditionVariable;

    invoke-virtual {v0}, Landroid/os/ConditionVariable;->block()V

    iget-object v0, p0, Lc/d/b/a/e/a/d72;->b:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_9

    sget-object v0, Lc/d/b/a/e/a/d72;->d:Lc/d/b/a/e/a/co2;

    if-eqz v0, :cond_9

    invoke-static {}, Lc/d/b/a/e/a/y90;->v()Lc/d/b/a/e/a/v40;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/d72;->a:Lc/d/b/a/e/a/eb2;

    iget-object v1, v1, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 1
    iget-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v2, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/y90;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/y90;->x(Lc/d/b/a/e/a/y90;Ljava/lang/String;)V

    .line 2
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/y90;

    invoke-static {v1, p3, p4}, Lc/d/b/a/e/a/y90;->y(Lc/d/b/a/e/a/y90;J)V

    if-eqz p5, :cond_3

    .line 3
    iget-boolean p3, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p3, :cond_2

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object p3, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p3, Lc/d/b/a/e/a/y90;

    invoke-static {p3, p5}, Lc/d/b/a/e/a/y90;->B(Lc/d/b/a/e/a/y90;Ljava/lang/String;)V

    :cond_3
    if-eqz p6, :cond_6

    .line 4
    new-instance p3, Ljava/io/StringWriter;

    invoke-direct {p3}, Ljava/io/StringWriter;-><init>()V

    new-instance p4, Ljava/io/PrintWriter;

    invoke-direct {p4, p3}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 5
    sget-object p5, Lc/d/b/a/e/a/e32;->a:Lc/d/b/a/e/a/y22;

    invoke-virtual {p5, p6, p4}, Lc/d/b/a/e/a/y22;->c(Ljava/lang/Throwable;Ljava/io/PrintWriter;)V

    .line 6
    invoke-virtual {p3}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p3

    .line 7
    iget-boolean p4, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p4, :cond_4

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_4
    iget-object p4, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p4, Lc/d/b/a/e/a/y90;

    invoke-static {p4, p3}, Lc/d/b/a/e/a/y90;->z(Lc/d/b/a/e/a/y90;Ljava/lang/String;)V

    .line 8
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p3

    .line 9
    iget-boolean p4, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p4, :cond_5

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_5
    iget-object p4, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p4, Lc/d/b/a/e/a/y90;

    invoke-static {p4, p3}, Lc/d/b/a/e/a/y90;->A(Lc/d/b/a/e/a/y90;Ljava/lang/String;)V

    .line 10
    :cond_6
    sget-object p3, Lc/d/b/a/e/a/d72;->d:Lc/d/b/a/e/a/co2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p4

    check-cast p4, Lc/d/b/a/e/a/y90;

    invoke-virtual {p4}, Lc/d/b/a/e/a/h32;->E()[B

    move-result-object p4

    .line 11
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    const/4 p5, -0x1

    if-eq p2, p5, :cond_7

    goto :goto_0

    :cond_7
    move p2, v3

    .line 12
    :goto_0
    :try_start_1
    iget-boolean p5, p3, Lc/d/b/a/e/a/co2;->b:Z

    if-eqz p5, :cond_8

    iget-object p5, p3, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    invoke-interface {p5, p4}, Lc/d/b/a/e/a/yc2;->o1([B)V

    iget-object p4, p3, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    invoke-interface {p4, p2}, Lc/d/b/a/e/a/yc2;->M0(I)V

    iget-object p2, p3, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    invoke-interface {p2, p1}, Lc/d/b/a/e/a/yc2;->F1(I)V

    iget-object p1, p3, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    const/4 p2, 0x0

    invoke-interface {p1, p2}, Lc/d/b/a/e/a/yc2;->z0([I)V

    iget-object p1, p3, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    invoke-interface {p1}, Lc/d/b/a/e/a/yc2;->d()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    move-exception p1

    :try_start_2
    const-string p2, "Clearcut log failed"

    invoke-static {p2, p1}, Lb/v/c;->k1(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_8
    :goto_1
    return-void

    :goto_2
    :try_start_3
    throw p1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    :catch_1
    :cond_9
    return-void
.end method
