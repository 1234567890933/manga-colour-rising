.class public final Lc/d/b/a/e/a/lb2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# instance fields
.field public final h:Landroid/app/Activity;

.field public final i:Landroid/view/View;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;ILandroid/view/View;Landroid/app/Activity;)V
    .locals 7

    const-string v2, "7mdpcltNaXXo8PfCdJoZshDRPEbPZzmjvlXGv7n3Rk3Lhd78nQfgxvBjm8VI5YqG"

    const-string v3, "LFWc43IQVhg6kajraXYrztUvi4AV9mJ/POEfBDCkHX4="

    const/16 v6, 0x3e

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    move v5, p3

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/lc2;-><init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xl0;II)V

    iput-object p4, p0, Lc/d/b/a/e/a/lb2;->i:Landroid/view/View;

    iput-object p5, p0, Lc/d/b/a/e/a/lb2;->h:Landroid/app/Activity;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 10

    iget-object v0, p0, Lc/d/b/a/e/a/lb2;->i:Landroid/view/View;

    if-nez v0, :cond_0

    return-void

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/w2;->r1:Lc/d/b/a/e/a/o2;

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

    const/4 v2, 0x3

    new-array v2, v2, [Ljava/lang/Object;

    iget-object v3, p0, Lc/d/b/a/e/a/lb2;->i:Landroid/view/View;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    iget-object v3, p0, Lc/d/b/a/e/a/lb2;->h:Landroid/app/Activity;

    const/4 v5, 0x1

    aput-object v3, v2, v5

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/4 v6, 0x2

    aput-object v3, v2, v6

    const/4 v3, 0x0

    invoke-virtual {v1, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/Object;

    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    monitor-enter v2

    :try_start_0
    iget-object v3, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    aget-object v7, v1, v4

    check-cast v7, Ljava/lang/Long;

    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    .line 3
    iget-boolean v9, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v9, :cond_1

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v3, Lc/d/b/a/e/a/u42;->d:Z

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v3, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/w01;

    invoke-static {v3, v7, v8}, Lc/d/b/a/e/a/w01;->b0(Lc/d/b/a/e/a/w01;J)V

    .line 4
    iget-object v3, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    aget-object v5, v1, v5

    check-cast v5, Ljava/lang/Long;

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    .line 5
    iget-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_2

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v3, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/w01;

    invoke-static {v3, v7, v8}, Lc/d/b/a/e/a/w01;->c0(Lc/d/b/a/e/a/w01;J)V

    if-eqz v0, :cond_4

    .line 6
    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    aget-object v1, v1, v6

    check-cast v1, Ljava/lang/String;

    .line 7
    iget-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_3

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3
    iget-object v0, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/w01;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/w01;->d0(Lc/d/b/a/e/a/w01;Ljava/lang/String;)V

    .line 8
    :cond_4
    monitor-exit v2

    return-void

    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
