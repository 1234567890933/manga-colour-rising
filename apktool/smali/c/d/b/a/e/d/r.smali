.class public final Lc/d/b/a/e/d/r;
.super Lc/d/b/a/e/d/g$a;
.source ""


# instance fields
.field public final synthetic f:Lc/d/b/a/e/d/ec;

.field public final synthetic g:Lc/d/b/a/e/d/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g;Lc/d/b/a/e/d/ec;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/d/r;->g:Lc/d/b/a/e/d/g;

    iput-object p2, p0, Lc/d/b/a/e/d/r;->f:Lc/d/b/a/e/d/ec;

    const/4 p2, 0x1

    .line 1
    invoke-direct {p0, p1, p2}, Lc/d/b/a/e/d/g$a;-><init>(Lc/d/b/a/e/d/g;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/r;->g:Lc/d/b/a/e/d/g;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/d/g;->h:Lc/d/b/a/e/d/gc;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/d/r;->f:Lc/d/b/a/e/d/ec;

    invoke-interface {v0, v1}, Lc/d/b/a/e/d/gc;->getCachedAppInstanceId(Lc/d/b/a/e/d/hc;)V

    return-void
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/r;->f:Lc/d/b/a/e/d/ec;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/d/ec;->I(Landroid/os/Bundle;)V

    return-void
.end method
