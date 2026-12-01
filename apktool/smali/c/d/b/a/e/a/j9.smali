.class public final Lc/d/b/a/e/a/j9;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/b/i/b$a;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/dn;

.field public final synthetic b:Lc/d/b/a/e/a/l9;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/l9;Lc/d/b/a/e/a/dn;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/j9;->b:Lc/d/b/a/e/a/l9;

    iput-object p2, p0, Lc/d/b/a/e/a/j9;->a:Lc/d/b/a/e/a/dn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/j9;->a:Lc/d/b/a/e/a/dn;

    new-instance v1, Ljava/lang/RuntimeException;

    const/16 v2, 0x22

    const-string v3, "onConnectionSuspended: "

    invoke-static {v2, v3, p1}, Lc/a/a/a/a;->o(ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    return-void
.end method

.method public final c(Landroid/os/Bundle;)V
    .locals 1

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/j9;->a:Lc/d/b/a/e/a/dn;

    iget-object v0, p0, Lc/d/b/a/e/a/j9;->b:Lc/d/b/a/e/a/l9;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/l9;->a:Lc/d/b/a/e/a/y8;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/b/i/b;->f()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/e9;

    .line 3
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    iget-object v0, p0, Lc/d/b/a/e/a/j9;->a:Lc/d/b/a/e/a/dn;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    return-void
.end method
