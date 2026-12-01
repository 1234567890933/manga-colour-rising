.class public final Lc/d/b/a/e/a/dc2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# instance fields
.field public final h:[Ljava/lang/StackTraceElement;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I[Ljava/lang/StackTraceElement;)V
    .locals 7

    const-string v2, "onh/v42MEDg+hpR8jTVSmR0U4e33Tfr/8wfuUE8r8BbW/u5tV6JhAheS3O6Nnuwo"

    const-string v3, "tz6CxNASyu594z8vikgJfY85KDDIBG4d4PGw5QUXn1I="

    const/16 v6, 0x2d

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    move v5, p3

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/lc2;-><init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xl0;II)V

    iput-object p4, p0, Lc/d/b/a/e/a/dc2;->h:[Ljava/lang/StackTraceElement;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/dc2;->h:[Ljava/lang/StackTraceElement;

    if-eqz v0, :cond_5

    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const/4 v0, 0x0

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    new-instance v1, Lc/d/b/a/e/a/va2;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/va2;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    monitor-enter v0

    :try_start_0
    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    iget-object v4, v1, Lc/d/b/a/e/a/va2;->b:Ljava/lang/Long;

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    .line 1
    iget-boolean v6, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_0

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v2, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/w01;

    invoke-static {v2, v4, v5}, Lc/d/b/a/e/a/w01;->K(Lc/d/b/a/e/a/w01;J)V

    .line 2
    iget-object v2, v1, Lc/d/b/a/e/a/va2;->c:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    iget-object v1, v1, Lc/d/b/a/e/a/va2;->d:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, Lc/d/b/a/e/a/za1;->c:Lc/d/b/a/e/a/za1;

    goto :goto_0

    :cond_1
    sget-object v1, Lc/d/b/a/e/a/za1;->d:Lc/d/b/a/e/a/za1;

    .line 3
    :goto_0
    iget-boolean v4, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_2

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v2, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/w01;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/w01;->S(Lc/d/b/a/e/a/w01;Lc/d/b/a/e/a/za1;)V

    goto :goto_1

    .line 4
    :cond_3
    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    sget-object v2, Lc/d/b/a/e/a/za1;->e:Lc/d/b/a/e/a/za1;

    .line 5
    iget-boolean v4, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_4

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_4
    iget-object v1, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    invoke-static {v1, v2}, Lc/d/b/a/e/a/w01;->S(Lc/d/b/a/e/a/w01;Lc/d/b/a/e/a/za1;)V

    .line 6
    :goto_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_5
    return-void
.end method
