.class public final Lc/d/b/a/e/d/w;
.super Lc/d/b/a/e/d/g$a;
.source ""


# instance fields
.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Z

.field public final synthetic i:Lc/d/b/a/e/d/ec;

.field public final synthetic j:Lc/d/b/a/e/d/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g;Ljava/lang/String;Ljava/lang/String;ZLc/d/b/a/e/d/ec;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/d/w;->j:Lc/d/b/a/e/d/g;

    iput-object p2, p0, Lc/d/b/a/e/d/w;->f:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/d/w;->g:Ljava/lang/String;

    iput-boolean p4, p0, Lc/d/b/a/e/d/w;->h:Z

    iput-object p5, p0, Lc/d/b/a/e/d/w;->i:Lc/d/b/a/e/d/ec;

    const/4 p2, 0x1

    .line 1
    invoke-direct {p0, p1, p2}, Lc/d/b/a/e/d/g$a;-><init>(Lc/d/b/a/e/d/g;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/d/w;->j:Lc/d/b/a/e/d/g;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/d/g;->h:Lc/d/b/a/e/d/gc;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/d/w;->f:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/d/w;->g:Ljava/lang/String;

    iget-boolean v3, p0, Lc/d/b/a/e/d/w;->h:Z

    iget-object v4, p0, Lc/d/b/a/e/d/w;->i:Lc/d/b/a/e/d/ec;

    invoke-interface {v0, v1, v2, v3, v4}, Lc/d/b/a/e/d/gc;->getUserProperties(Ljava/lang/String;Ljava/lang/String;ZLc/d/b/a/e/d/hc;)V

    return-void
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/w;->i:Lc/d/b/a/e/d/ec;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/d/ec;->I(Landroid/os/Bundle;)V

    return-void
.end method
