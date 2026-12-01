.class public final synthetic Lc/d/b/a/e/a/x30;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/y30;

.field public final b:Lc/d/b/a/e/a/ct1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/y30;Lc/d/b/a/e/a/ct1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/x30;->a:Lc/d/b/a/e/a/y30;

    iput-object p2, p0, Lc/d/b/a/e/a/x30;->b:Lc/d/b/a/e/a/ct1;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 14

    iget-object v0, p0, Lc/d/b/a/e/a/x30;->a:Lc/d/b/a/e/a/y30;

    iget-object v1, p0, Lc/d/b/a/e/a/x30;->b:Lc/d/b/a/e/a/ct1;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v13, Lc/d/b/a/e/a/xh;

    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Landroid/os/Bundle;

    iget-object v4, v0, Lc/d/b/a/e/a/y30;->b:Lc/d/b/a/e/a/tm;

    iget-object v5, v0, Lc/d/b/a/e/a/y30;->c:Landroid/content/pm/ApplicationInfo;

    iget-object v6, v0, Lc/d/b/a/e/a/y30;->d:Ljava/lang/String;

    iget-object v7, v0, Lc/d/b/a/e/a/y30;->e:Ljava/util/List;

    iget-object v8, v0, Lc/d/b/a/e/a/y30;->f:Landroid/content/pm/PackageInfo;

    iget-object v1, v0, Lc/d/b/a/e/a/y30;->g:Lc/d/b/a/e/a/m92;

    invoke-interface {v1}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/ct1;

    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Ljava/lang/String;

    iget-object v10, v0, Lc/d/b/a/e/a/y30;->h:Ljava/lang/String;

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object v2, v13

    invoke-direct/range {v2 .. v12}, Lc/d/b/a/e/a/xh;-><init>(Landroid/os/Bundle;Lc/d/b/a/e/a/tm;Landroid/content/pm/ApplicationInfo;Ljava/lang/String;Ljava/util/List;Landroid/content/pm/PackageInfo;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xh1;Ljava/lang/String;)V

    return-object v13
.end method
