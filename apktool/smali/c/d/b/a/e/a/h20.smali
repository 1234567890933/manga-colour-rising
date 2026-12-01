.class public final Lc/d/b/a/e/a/h20;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/vl;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/b/k/b;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/em;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mg1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/b/k/b;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/em;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mg1;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/h20;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/h20;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/h20;->c:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/h20;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/b/k/b;

    iget-object v1, p0, Lc/d/b/a/e/a/h20;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/lh1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/lh1;->b()Lc/d/b/a/e/a/em;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/h20;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/i40;

    invoke-virtual {v2}, Lc/d/b/a/e/a/i40;->b()Lc/d/b/a/e/a/mg1;

    move-result-object v2

    iget-object v2, v2, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    .line 1
    new-instance v3, Lc/d/b/a/e/a/vl;

    iget-object v4, v1, Lc/d/b/a/e/a/em;->c:Lc/d/b/a/e/a/cm;

    .line 2
    monitor-enter v4

    :try_start_0
    iget-object v5, v4, Lc/d/b/a/e/a/cm;->a:Ljava/math/BigInteger;

    invoke-virtual {v5}, Ljava/math/BigInteger;->toString()Ljava/lang/String;

    move-result-object v5

    iget-object v6, v4, Lc/d/b/a/e/a/cm;->a:Ljava/math/BigInteger;

    sget-object v7, Ljava/math/BigInteger;->ONE:Ljava/math/BigInteger;

    invoke-virtual {v6, v7}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v6

    iput-object v6, v4, Lc/d/b/a/e/a/cm;->a:Ljava/math/BigInteger;

    iput-object v5, v4, Lc/d/b/a/e/a/cm;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v4

    .line 3
    invoke-direct {v3, v0, v1, v5, v2}, Lc/d/b/a/e/a/vl;-><init>(Lc/d/b/a/b/k/b;Lc/d/b/a/e/a/em;Ljava/lang/String;Ljava/lang/String;)V

    return-object v3

    :catchall_0
    move-exception v0

    .line 4
    monitor-exit v4

    throw v0
.end method
