.class public final Lc/d/b/a/e/d/j0;
.super Lc/d/b/a/e/d/g$a;
.source ""


# instance fields
.field public final synthetic f:Landroid/app/Activity;

.field public final synthetic g:Lc/d/b/a/e/d/g$b;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g$b;Landroid/app/Activity;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/d/j0;->g:Lc/d/b/a/e/d/g$b;

    iput-object p2, p0, Lc/d/b/a/e/d/j0;->f:Landroid/app/Activity;

    iget-object p1, p1, Lc/d/b/a/e/d/g$b;->b:Lc/d/b/a/e/d/g;

    const/4 p2, 0x1

    .line 1
    invoke-direct {p0, p1, p2}, Lc/d/b/a/e/d/g$a;-><init>(Lc/d/b/a/e/d/g;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/d/j0;->g:Lc/d/b/a/e/d/g$b;

    iget-object v0, v0, Lc/d/b/a/e/d/g$b;->b:Lc/d/b/a/e/d/g;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/d/g;->h:Lc/d/b/a/e/d/gc;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/d/j0;->f:Landroid/app/Activity;

    .line 3
    new-instance v2, Lc/d/b/a/c/b;

    invoke-direct {v2, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 4
    iget-wide v3, p0, Lc/d/b/a/e/d/g$a;->c:J

    invoke-interface {v0, v2, v3, v4}, Lc/d/b/a/e/d/gc;->onActivityDestroyed(Lc/d/b/a/c/a;J)V

    return-void
.end method
