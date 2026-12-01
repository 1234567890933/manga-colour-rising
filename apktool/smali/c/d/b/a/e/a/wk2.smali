.class public final Lc/d/b/a/e/a/wk2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:F

.field public final synthetic f:Lc/d/b/a/e/a/al2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/al2;IIIF)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/wk2;->f:Lc/d/b/a/e/a/al2;

    iput p2, p0, Lc/d/b/a/e/a/wk2;->b:I

    iput p3, p0, Lc/d/b/a/e/a/wk2;->c:I

    iput p4, p0, Lc/d/b/a/e/a/wk2;->d:I

    iput p5, p0, Lc/d/b/a/e/a/wk2;->e:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/wk2;->f:Lc/d/b/a/e/a/al2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/al2;->b:Lc/d/b/a/e/a/bl2;

    .line 2
    iget v1, p0, Lc/d/b/a/e/a/wk2;->b:I

    iget v2, p0, Lc/d/b/a/e/a/wk2;->c:I

    check-cast v0, Lc/d/b/a/e/a/yp;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->l:Lc/d/b/a/e/a/xp;

    if-eqz v0, :cond_0

    invoke-interface {v0, v1, v2}, Lc/d/b/a/e/a/xp;->d(II)V

    :cond_0
    return-void
.end method
