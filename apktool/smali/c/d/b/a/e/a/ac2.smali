.class public final Lc/d/b/a/e/a/ac2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V
    .locals 7

    const-string v2, "vXDw7mi7++/werQkXoyQkiddmcKSHn4wEPU8PyTnTBKJmFSkoENA1vNHansCZXf1"

    const-string v3, "Esmj3T0OuqrkXXWgXbOxi9xelHBIVARoM2JAbDgAT8M="

    const/16 v6, 0x49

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

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    iget-object v3, p0, Lc/d/b/a/e/a/lc2;->a:Lc/d/b/a/e/a/eb2;

    .line 1
    iget-object v3, v3, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    aput-object v3, v2, v0

    const/4 v3, 0x0

    .line 2
    invoke-virtual {v1, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    if-eqz v1, :cond_0

    sget-object v1, Lc/d/b/a/e/a/za1;->d:Lc/d/b/a/e/a/za1;

    goto :goto_0

    :cond_0
    sget-object v1, Lc/d/b/a/e/a/za1;->c:Lc/d/b/a/e/a/za1;

    .line 3
    :goto_0
    iget-boolean v3, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_1

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v0, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v2, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/w01;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/w01;->e0(Lc/d/b/a/e/a/w01;Lc/d/b/a/e/a/za1;)V
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 4
    :catch_0
    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    sget-object v2, Lc/d/b/a/e/a/za1;->e:Lc/d/b/a/e/a/za1;

    .line 5
    iget-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_2

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v0, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v0, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/w01;

    invoke-static {v0, v2}, Lc/d/b/a/e/a/w01;->e0(Lc/d/b/a/e/a/w01;Lc/d/b/a/e/a/za1;)V

    return-void
.end method
