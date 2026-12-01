.class public final Lc/d/b/a/e/d/i;
.super Lc/d/b/a/e/d/g$a;
.source ""


# instance fields
.field public final synthetic f:Landroid/os/Bundle;

.field public final synthetic g:Lc/d/b/a/e/d/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g;Landroid/os/Bundle;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/d/i;->g:Lc/d/b/a/e/d/g;

    iput-object p2, p0, Lc/d/b/a/e/d/i;->f:Landroid/os/Bundle;

    const/4 p2, 0x1

    .line 1
    invoke-direct {p0, p1, p2}, Lc/d/b/a/e/d/g$a;-><init>(Lc/d/b/a/e/d/g;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/d/i;->g:Lc/d/b/a/e/d/g;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/d/g;->h:Lc/d/b/a/e/d/gc;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/d/i;->f:Landroid/os/Bundle;

    iget-wide v2, p0, Lc/d/b/a/e/d/g$a;->b:J

    invoke-interface {v0, v1, v2, v3}, Lc/d/b/a/e/d/gc;->setConditionalUserProperty(Landroid/os/Bundle;J)V

    return-void
.end method
