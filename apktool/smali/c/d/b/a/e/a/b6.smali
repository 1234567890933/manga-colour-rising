.class public final Lc/d/b/a/e/a/b6;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/a/t/e;


# instance fields
.field public final a:Lc/d/b/a/e/a/z5;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/z5;)V
    .locals 3

    const-string v0, ""

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/b6;->a:Lc/d/b/a/e/a/z5;

    :try_start_0
    invoke-interface {p1}, Lc/d/b/a/e/a/z5;->m()Lc/d/b/a/c/a;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    :goto_0
    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    :goto_1
    if-eqz p1, :cond_0

    new-instance v1, Lc/d/b/a/a/t/b;

    invoke-direct {v1, p1}, Lc/d/b/a/a/t/b;-><init>(Landroid/content/Context;)V

    :try_start_1
    iget-object p1, p0, Lc/d/b/a/e/a/b6;->a:Lc/d/b/a/e/a/z5;

    .line 1
    new-instance v2, Lc/d/b/a/c/b;

    invoke-direct {v2, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    invoke-interface {p1, v2}, Lc/d/b/a/e/a/z5;->H(Lc/d/b/a/c/a;)Z

    move-result p1
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_2

    const/4 v0, 0x1

    goto :goto_2

    :catch_2
    move-exception p1

    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    :goto_2
    return-void
.end method
