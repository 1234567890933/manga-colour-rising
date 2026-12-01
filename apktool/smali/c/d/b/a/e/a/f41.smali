.class public final Lc/d/b/a/e/a/f41;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/g41;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/dt1;

.field public final b:Lc/d/b/a/e/a/uk0;

.field public final c:Lc/d/b/a/e/a/uo0;

.field public final d:Lc/d/b/a/e/a/h41;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dt1;Lc/d/b/a/e/a/uk0;Lc/d/b/a/e/a/uo0;Lc/d/b/a/e/a/h41;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/f41;->a:Lc/d/b/a/e/a/dt1;

    iput-object p2, p0, Lc/d/b/a/e/a/f41;->b:Lc/d/b/a/e/a/uk0;

    iput-object p3, p0, Lc/d/b/a/e/a/f41;->c:Lc/d/b/a/e/a/uo0;

    iput-object p4, p0, Lc/d/b/a/e/a/f41;->d:Lc/d/b/a/e/a/h41;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/g41;",
            ">;"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/w2;->Q0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 3
    sget v1, Lc/d/b/a/e/a/wp1;->a:I

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    move v0, v1

    :goto_1
    if-nez v0, :cond_3

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/f41;->d:Lc/d/b/a/e/a/h41;

    .line 5
    iget-object v0, v0, Lc/d/b/a/e/a/h41;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_3

    .line 6
    iget-object v0, p0, Lc/d/b/a/e/a/f41;->c:Lc/d/b/a/e/a/uo0;

    .line 7
    iget-boolean v0, v0, Lc/d/b/a/e/a/uo0;->b:Z

    if-nez v0, :cond_2

    goto :goto_2

    .line 8
    :cond_2
    iget-object v0, p0, Lc/d/b/a/e/a/f41;->d:Lc/d/b/a/e/a/h41;

    .line 9
    iget-object v0, v0, Lc/d/b/a/e/a/h41;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 10
    iget-object v0, p0, Lc/d/b/a/e/a/f41;->a:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/e41;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/e41;-><init>(Lc/d/b/a/e/a/f41;)V

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0

    :cond_3
    :goto_2
    new-instance v0, Lc/d/b/a/e/a/g41;

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/g41;-><init>(Landroid/os/Bundle;)V

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
