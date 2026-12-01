.class public final Lc/d/b/a/e/a/r41;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/n81<",
        "Landroid/os/Bundle;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:Lc/d/b/a/e/a/am;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/am;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/r41;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lc/d/b/a/e/a/r41;->b:Lc/d/b/a/e/a/am;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/n81<",
            "Landroid/os/Bundle;",
            ">;>;"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/w2;->u1:Lc/d/b/a/e/a/o2;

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

    const/4 v0, 0x0

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/r41;->b:Lc/d/b/a/e/a/am;

    invoke-virtual {v0}, Lc/d/b/a/e/a/am;->f()Lc/d/b/a/e/a/ct1;

    move-result-object v0

    sget-object v1, Lc/d/b/a/e/a/p41;->a:Lc/d/b/a/e/a/tp1;

    iget-object v2, p0, Lc/d/b/a/e/a/r41;->a:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
