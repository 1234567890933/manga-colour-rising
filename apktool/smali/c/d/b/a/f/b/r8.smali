.class public final Lc/d/b/a/f/b/r8;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroid/content/Context;",
        ":",
        "Lc/d/b/a/f/b/v8;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    iput-object p1, p0, Lc/d/b/a/f/b/r8;->a:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Intent;)Z
    .locals 3

    const/4 v0, 0x1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/f/b/r8;->b()Lc/d/b/a/f/b/s3;

    move-result-object p1

    .line 1
    iget-object p1, p1, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string v1, "onUnbind called with null intent"

    .line 2
    invoke-virtual {p1, v1}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    return v0

    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lc/d/b/a/f/b/r8;->b()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 3
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    const-string v2, "onUnbind called for intent. action"

    .line 4
    invoke-virtual {v1, v2, p1}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    return v0
.end method

.method public final b()Lc/d/b/a/f/b/s3;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/f/b/r8;->a:Landroid/content/Context;

    const/4 v1, 0x0

    invoke-static {v0, v1, v1}, Lc/d/b/a/f/b/w4;->b(Landroid/content/Context;Lc/d/b/a/e/d/e;Ljava/lang/Long;)Lc/d/b/a/f/b/w4;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/f/b/w4;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    return-object v0
.end method

.method public final c(Landroid/content/Intent;)V
    .locals 2

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/f/b/r8;->b()Lc/d/b/a/f/b/s3;

    move-result-object p1

    .line 1
    iget-object p1, p1, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string v0, "onRebind called with null intent"

    .line 2
    invoke-virtual {p1, v0}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lc/d/b/a/f/b/r8;->b()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 3
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    const-string v1, "onRebind called. action"

    .line 4
    invoke-virtual {v0, v1, p1}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method
