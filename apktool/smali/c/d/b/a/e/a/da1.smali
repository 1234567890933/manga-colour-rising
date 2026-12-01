.class public final Lc/d/b/a/e/a/da1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/ea1;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/dt1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/rl;Lc/d/b/a/e/a/dt1;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/da1;->a:Lc/d/b/a/e/a/dt1;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/ea1;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lc/d/b/a/e/a/jt1;

    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    sget-object v2, Lc/d/b/a/e/a/w2;->r3:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    :cond_0
    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    const/4 v2, 0x2

    new-array v2, v2, [Lc/d/b/a/e/a/ct1;

    const/4 v3, 0x0

    aput-object v1, v2, v3

    const/4 v3, 0x1

    aput-object v0, v2, v3

    invoke-static {v2}, Lc/d/b/a/e/a/hu0;->u([Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ws1;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/ca1;

    invoke-direct {v3, v1, v0}, Lc/d/b/a/e/a/ca1;-><init>(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;)V

    sget-object v0, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    invoke-virtual {v2, v3, v0}, Lc/d/b/a/e/a/ws1;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
