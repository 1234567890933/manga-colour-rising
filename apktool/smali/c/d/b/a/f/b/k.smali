.class public final Lc/d/b/a/f/b/k;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/f/b/v5;

.field public final synthetic c:Lc/d/b/a/f/b/i;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/i;Lc/d/b/a/f/b/v5;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/k;->c:Lc/d/b/a/f/b/i;

    iput-object p2, p0, Lc/d/b/a/f/b/k;->b:Lc/d/b/a/f/b/v5;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/f/b/k;->b:Lc/d/b/a/f/b/v5;

    invoke-interface {v0}, Lc/d/b/a/f/b/v5;->o()Lc/d/b/a/f/b/ka;

    invoke-static {}, Lc/d/b/a/f/b/ka;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/f/b/k;->b:Lc/d/b/a/f/b/v5;

    invoke-interface {v0}, Lc/d/b/a/f/b/v5;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    invoke-virtual {v0, p0}, Lc/d/b/a/f/b/t4;->v(Ljava/lang/Runnable;)V

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/f/b/k;->c:Lc/d/b/a/f/b/i;

    .line 1
    iget-wide v0, v0, Lc/d/b/a/f/b/i;->c:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lc/d/b/a/f/b/k;->c:Lc/d/b/a/f/b/i;

    .line 3
    iput-wide v2, v1, Lc/d/b/a/f/b/i;->c:J

    if-eqz v0, :cond_2

    .line 4
    iget-object v0, p0, Lc/d/b/a/f/b/k;->c:Lc/d/b/a/f/b/i;

    invoke-virtual {v0}, Lc/d/b/a/f/b/i;->a()V

    :cond_2
    return-void
.end method
