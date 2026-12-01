.class public final Lc/d/b/a/e/a/rb2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# instance fields
.field public final h:J


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;JI)V
    .locals 7

    const-string v2, "7SROkfIwreMoJDxcBNyShI4+omv0gpC93jAEJAB0Cp1+TJv08W9zzrlitnVlVtyE"

    const-string v3, "PA4PrzgAsNF7Ft84Q9aA2NAVB0ZSrLRUy9kIe99kZ+A="

    const/16 v6, 0x19

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    move v5, p5

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/lc2;-><init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xl0;II)V

    iput-wide p3, p0, Lc/d/b/a/e/a/rb2;->h:J

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    monitor-enter v0

    :try_start_0
    iget-object v4, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    .line 1
    iget-boolean v5, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_0

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v1, v4, Lc/d/b/a/e/a/u42;->d:Z

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v4, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/w01;

    invoke-static {v4, v2, v3}, Lc/d/b/a/e/a/w01;->j0(Lc/d/b/a/e/a/w01;J)V

    .line 2
    iget-wide v4, p0, Lc/d/b/a/e/a/rb2;->h:J

    const-wide/16 v6, 0x0

    cmp-long v6, v4, v6

    if-eqz v6, :cond_3

    iget-object v6, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    sub-long/2addr v2, v4

    .line 3
    iget-boolean v4, v6, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_1

    invoke-virtual {v6}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v1, v6, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v4, v6, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/w01;

    invoke-static {v4, v2, v3}, Lc/d/b/a/e/a/w01;->E0(Lc/d/b/a/e/a/w01;J)V

    .line 4
    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    iget-wide v3, p0, Lc/d/b/a/e/a/rb2;->h:J

    .line 5
    iget-boolean v5, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_2

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v1, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v1, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    invoke-static {v1, v3, v4}, Lc/d/b/a/e/a/w01;->H0(Lc/d/b/a/e/a/w01;J)V

    .line 6
    :cond_3
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
