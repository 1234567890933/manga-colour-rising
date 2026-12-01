.class public final synthetic Lc/d/b/a/a/z/a/g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/a/z/a/r;

.field public final b:Landroid/net/Uri;

.field public final c:Lc/d/b/a/c/a;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/z/a/r;Landroid/net/Uri;Lc/d/b/a/c/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/z/a/g;->a:Lc/d/b/a/a/z/a/r;

    iput-object p2, p0, Lc/d/b/a/a/z/a/g;->b:Landroid/net/Uri;

    iput-object p3, p0, Lc/d/b/a/a/z/a/g;->c:Lc/d/b/a/c/a;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/a/z/a/g;->a:Lc/d/b/a/a/z/a/r;

    iget-object v1, p0, Lc/d/b/a/a/z/a/g;->b:Landroid/net/Uri;

    iget-object v2, p0, Lc/d/b/a/a/z/a/g;->c:Lc/d/b/a/c/a;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    iget-object v3, v0, Lc/d/b/a/a/z/a/r;->e:Lc/d/b/a/e/a/ga2;

    iget-object v0, v0, Lc/d/b/a/a/z/a/r;->d:Landroid/content/Context;

    invoke-static {v2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    const/4 v4, 0x0

    invoke-virtual {v3, v1, v0, v2, v4}, Lc/d/b/a/e/a/ga2;->b(Landroid/net/Uri;Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Landroid/net/Uri;

    move-result-object v1
    :try_end_0
    .catch Lc/d/b/a/e/a/ha2; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v2, ""

    invoke-static {v2, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    const-string v0, "ms"

    invoke-virtual {v1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v1

    :cond_0
    new-instance v0, Ljava/lang/Exception;

    const-string v1, "Failed to append spam signals to click url."

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0
.end method
