.class public final Lc/d/b/a/e/a/vb2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V
    .locals 7

    const-string v2, "uCErn1apJBfRh2iovPj3L9wgOqsjkPIPk0ayI74Wy9xNH9CyrbkV4lnWRd6Hc5PV"

    const-string v3, "u5rvt1ppUTOXVpFKEQThg3fX6UggEWdcGs+bsG9WDTM="

    const/16 v6, 0x4c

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

    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->a:Lc/d/b/a/e/a/eb2;

    .line 1
    iget-object v2, v2, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const/4 v2, 0x0

    .line 2
    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    if-eqz v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/za1;->d:Lc/d/b/a/e/a/za1;

    goto :goto_0

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/za1;->c:Lc/d/b/a/e/a/za1;

    .line 3
    :goto_0
    iget-boolean v2, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_1

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v1, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/w01;->f0(Lc/d/b/a/e/a/w01;Lc/d/b/a/e/a/za1;)V

    return-void
.end method
