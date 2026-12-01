.class public final Lc/d/b/a/e/a/mb2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V
    .locals 7

    const-string v2, "bgzWc4NkWh5l+3z+Scn9JRf8tvZKELWsFHxNuoBpVWWDFXQul5MgQvQGjs6ontwq"

    const-string v3, "9PvGi1I6oPT6py3nE4wN7vzKxRflPFCaGOQk2QIolFM="

    const/16 v6, 0x31

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    move v5, p3

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/lc2;-><init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xl0;II)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    sget-object v1, Lc/d/b/a/e/a/za1;->e:Lc/d/b/a/e/a/za1;

    .line 1
    iget-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v0, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/w01;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/w01;->O(Lc/d/b/a/e/a/w01;Lc/d/b/a/e/a/za1;)V

    .line 2
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->a:Lc/d/b/a/e/a/eb2;

    .line 3
    iget-object v2, v2, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    aput-object v2, v1, v3

    const/4 v2, 0x0

    .line 4
    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    if-eqz v0, :cond_1

    sget-object v0, Lc/d/b/a/e/a/za1;->d:Lc/d/b/a/e/a/za1;

    goto :goto_0

    :cond_1
    sget-object v0, Lc/d/b/a/e/a/za1;->c:Lc/d/b/a/e/a/za1;

    .line 5
    :goto_0
    iget-boolean v2, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_2

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v1, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/w01;->O(Lc/d/b/a/e/a/w01;Lc/d/b/a/e/a/za1;)V
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    .line 6
    invoke-virtual {v0}, Ljava/lang/reflect/InvocationTargetException;->getTargetException()Ljava/lang/Throwable;

    move-result-object v1

    instance-of v1, v1, Landroid/provider/Settings$SettingNotFoundException;

    if-eqz v1, :cond_3

    return-void

    :cond_3
    throw v0
.end method
