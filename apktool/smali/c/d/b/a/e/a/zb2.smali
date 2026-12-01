.class public final Lc/d/b/a/e/a/zb2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V
    .locals 7

    const-string v2, "bcFL/fJRu718mghIiNBYOTkzpNdABDIKLmy2PMpeL8rVZds+8PYBgDtD/FOkk+Qn"

    const-string v3, "KF22wbrdoujVmpgKzzFMNWv1Sgu2BtAcwHlIlcKqeoQ="

    const/4 v6, 0x3

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    move v5, p3

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/lc2;-><init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xl0;II)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    sget-object v0, Lc/d/b/a/e/a/w2;->t1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/Object;

    iget-object v3, p0, Lc/d/b/a/e/a/lc2;->a:Lc/d/b/a/e/a/eb2;

    .line 3
    iget-object v3, v3, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    const/4 v3, 0x1

    .line 4
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    aput-object v0, v2, v3

    const/4 v0, 0x0

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    new-instance v1, Lc/d/b/a/e/a/ka2;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/ka2;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    monitor-enter v0

    :try_start_0
    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    iget-wide v5, v1, Lc/d/b/a/e/a/ka2;->b:J

    .line 5
    iget-boolean v3, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_0

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v2, Lc/d/b/a/e/a/u42;->d:Z

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v2, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/w01;

    invoke-static {v2, v5, v6}, Lc/d/b/a/e/a/w01;->w0(Lc/d/b/a/e/a/w01;J)V

    .line 6
    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    iget-wide v5, v1, Lc/d/b/a/e/a/ka2;->c:J

    .line 7
    iget-boolean v1, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_1

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v1, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    invoke-static {v1, v5, v6}, Lc/d/b/a/e/a/w01;->Z(Lc/d/b/a/e/a/w01;J)V

    .line 8
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
