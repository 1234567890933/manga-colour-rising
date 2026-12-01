.class public final Lc/d/b/a/e/a/z60;
.super Lc/d/b/a/e/a/q80;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/k50;
.implements Lc/d/b/a/e/a/p60;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/q80<",
        "Lc/d/b/a/e/a/b70;",
        ">;",
        "Lc/d/b/a/e/a/k50;",
        "Lc/d/b/a/e/a/p60;"
    }
.end annotation


# instance fields
.field public final c:Lc/d/b/a/e/a/wf1;

.field public final d:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Ljava/util/Set;Lc/d/b/a/e/a/wf1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/b70;",
            ">;>;",
            "Lc/d/b/a/e/a/wf1;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/q80;-><init>(Ljava/util/Set;)V

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/z60;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p2, p0, Lc/d/b/a/e/a/z60;->c:Lc/d/b/a/e/a/wf1;

    return-void
.end method


# virtual methods
.method public final F()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/z60;->c:Lc/d/b/a/e/a/wf1;

    iget v0, v0, Lc/d/b/a/e/a/wf1;->b:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/z60;->b()V

    :cond_0
    return-void
.end method

.method public final b()V
    .locals 3

    sget-object v0, Lc/d/b/a/e/a/w2;->t4:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/z60;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/z60;->c:Lc/d/b/a/e/a/wf1;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->Z:Lc/d/b/a/e/a/js2;

    if-eqz v0, :cond_0

    iget v0, v0, Lc/d/b/a/e/a/js2;->b:I

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    new-instance v0, Lc/d/b/a/e/a/y60;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/y60;-><init>(Lc/d/b/a/e/a/z60;)V

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    :cond_0
    return-void
.end method

.method public final i()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/z60;->c:Lc/d/b/a/e/a/wf1;

    iget v0, v0, Lc/d/b/a/e/a/wf1;->b:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x5

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-eq v0, v1, :cond_1

    const/4 v1, 0x6

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/z60;->b()V

    return-void
.end method
