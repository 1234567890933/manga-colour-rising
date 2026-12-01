.class public final Lc/d/b/a/e/d/l;
.super Lc/d/b/a/e/d/g$a;
.source ""


# instance fields
.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Landroid/os/Bundle;

.field public final synthetic i:Lc/d/b/a/e/d/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/d/l;->i:Lc/d/b/a/e/d/g;

    iput-object p2, p0, Lc/d/b/a/e/d/l;->f:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/d/l;->g:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/d/l;->h:Landroid/os/Bundle;

    const/4 p2, 0x1

    .line 1
    invoke-direct {p0, p1, p2}, Lc/d/b/a/e/d/g$a;-><init>(Lc/d/b/a/e/d/g;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/d/l;->i:Lc/d/b/a/e/d/g;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/d/g;->h:Lc/d/b/a/e/d/gc;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/d/l;->f:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/d/l;->g:Ljava/lang/String;

    iget-object v3, p0, Lc/d/b/a/e/d/l;->h:Landroid/os/Bundle;

    invoke-interface {v0, v1, v2, v3}, Lc/d/b/a/e/d/gc;->clearConditionalUserProperty(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method
