.class public final Lc/d/b/a/e/d/y;
.super Lc/d/b/a/e/d/g$a;
.source ""


# instance fields
.field public final synthetic f:Landroid/os/Bundle;

.field public final synthetic g:Lc/d/b/a/e/d/ec;

.field public final synthetic h:Lc/d/b/a/e/d/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g;Landroid/os/Bundle;Lc/d/b/a/e/d/ec;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/d/y;->h:Lc/d/b/a/e/d/g;

    iput-object p2, p0, Lc/d/b/a/e/d/y;->f:Landroid/os/Bundle;

    iput-object p3, p0, Lc/d/b/a/e/d/y;->g:Lc/d/b/a/e/d/ec;

    const/4 p2, 0x1

    .line 1
    invoke-direct {p0, p1, p2}, Lc/d/b/a/e/d/g$a;-><init>(Lc/d/b/a/e/d/g;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/d/y;->h:Lc/d/b/a/e/d/g;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/d/g;->h:Lc/d/b/a/e/d/gc;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/d/y;->f:Landroid/os/Bundle;

    iget-object v2, p0, Lc/d/b/a/e/d/y;->g:Lc/d/b/a/e/d/ec;

    iget-wide v3, p0, Lc/d/b/a/e/d/g$a;->b:J

    invoke-interface {v0, v1, v2, v3, v4}, Lc/d/b/a/e/d/gc;->performAction(Landroid/os/Bundle;Lc/d/b/a/e/d/hc;J)V

    return-void
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/y;->g:Lc/d/b/a/e/d/ec;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/d/ec;->I(Landroid/os/Bundle;)V

    return-void
.end method
