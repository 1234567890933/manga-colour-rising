.class public final Lc/d/b/a/a/s/a;
.super Lc/d/b/a/a/j;
.source ""


# virtual methods
.method public getAdSizes()[Lc/d/b/a/a/f;
    .locals 1
    .annotation build Landroidx/annotation/RecentlyNullable;
    .end annotation

    iget-object v0, p0, Lc/d/b/a/a/j;->b:Lc/d/b/a/e/a/j1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/j1;->g:[Lc/d/b/a/a/f;

    return-object v0
.end method

.method public getAppEventListener()Lc/d/b/a/a/s/c;
    .locals 1
    .annotation build Landroidx/annotation/RecentlyNullable;
    .end annotation

    iget-object v0, p0, Lc/d/b/a/a/j;->b:Lc/d/b/a/e/a/j1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/j1;->h:Lc/d/b/a/a/s/c;

    return-object v0
.end method

.method public getVideoController()Lc/d/b/a/a/q;
    .locals 1
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    iget-object v0, p0, Lc/d/b/a/a/j;->b:Lc/d/b/a/e/a/j1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/j1;->c:Lc/d/b/a/a/q;

    return-object v0
.end method

.method public getVideoOptions()Lc/d/b/a/a/r;
    .locals 1
    .annotation build Landroidx/annotation/RecentlyNullable;
    .end annotation

    iget-object v0, p0, Lc/d/b/a/a/j;->b:Lc/d/b/a/e/a/j1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/j1;->j:Lc/d/b/a/a/r;

    return-object v0
.end method

.method public varargs setAdSizes([Lc/d/b/a/a/f;)V
    .locals 1
    .param p1    # [Lc/d/b/a/a/f;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    if-eqz p1, :cond_0

    array-length v0, p1

    if-lez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/a/j;->b:Lc/d/b/a/e/a/j1;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/j1;->e([Lc/d/b/a/a/f;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "The supported ad sizes must contain at least one valid ad size."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setAppEventListener(Lc/d/b/a/a/s/c;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/a/j;->b:Lc/d/b/a/e/a/j1;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/j1;->f(Lc/d/b/a/a/s/c;)V

    return-void
.end method

.method public setManualImpressionsEnabled(Z)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/a/j;->b:Lc/d/b/a/e/a/j1;

    .line 1
    iput-boolean p1, v0, Lc/d/b/a/e/a/j1;->n:Z

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/j1;->i:Lc/d/b/a/e/a/t;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/t;->f1(Z)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v0, "#007 Could not call remote method."

    invoke-static {v0, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    return-void
.end method

.method public setVideoOptions(Lc/d/b/a/a/r;)V
    .locals 2
    .param p1    # Lc/d/b/a/a/r;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    iget-object v0, p0, Lc/d/b/a/a/j;->b:Lc/d/b/a/e/a/j1;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/j1;->j:Lc/d/b/a/a/r;

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/j1;->i:Lc/d/b/a/e/a/t;

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance v1, Lc/d/b/a/e/a/d2;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/d2;-><init>(Lc/d/b/a/a/r;)V

    move-object p1, v1

    :goto_0
    invoke-interface {v0, p1}, Lc/d/b/a/e/a/t;->T0(Lc/d/b/a/e/a/d2;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    const-string v0, "#007 Could not call remote method."

    invoke-static {v0, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_1
    return-void
.end method
