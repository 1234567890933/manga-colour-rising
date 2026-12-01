.class public final Lc/d/b/a/f/b/p9;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/f/b/y9;


# instance fields
.field public final synthetic a:Lc/d/b/a/f/b/m9;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/m9;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/p9;->a:Lc/d/b/a/f/b/m9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p0, Lc/d/b/a/f/b/p9;->a:Lc/d/b/a/f/b/m9;

    .line 1
    iget-object p1, p1, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/f/b/w4;->l()Lc/d/b/a/f/b/s3;

    move-result-object p1

    .line 3
    iget-object p1, p1, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string p2, "AppId not known when logging error event"

    .line 4
    invoke-virtual {p1, p2}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/f/b/p9;->a:Lc/d/b/a/f/b/m9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    new-instance v1, Lc/d/b/a/f/b/r9;

    invoke-direct {v1, p0, p1, p2}, Lc/d/b/a/f/b/r9;-><init>(Lc/d/b/a/f/b/p9;Ljava/lang/String;Landroid/os/Bundle;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/t4;->v(Ljava/lang/Runnable;)V

    return-void
.end method
