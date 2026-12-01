.class public final Lc/d/b/a/e/a/ld1;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R::",
        "Lc/d/b/a/e/a/b40<",
        "+",
        "Lc/d/b/a/e/a/x00;",
        ">;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/rh1;

.field public final b:Lc/d/b/a/e/a/nd1;

.field public final c:Lc/d/b/a/e/a/od1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/od1<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/concurrent/Executor;

.field public e:Lc/d/b/a/e/a/kd1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/rh1;Lc/d/b/a/e/a/nd1;Lc/d/b/a/e/a/od1;Ljava/util/concurrent/Executor;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/rh1;",
            "Lc/d/b/a/e/a/nd1;",
            "Lc/d/b/a/e/a/od1<",
            "TR;>;",
            "Ljava/util/concurrent/Executor;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ld1;->a:Lc/d/b/a/e/a/rh1;

    iput-object p2, p0, Lc/d/b/a/e/a/ld1;->b:Lc/d/b/a/e/a/nd1;

    iput-object p3, p0, Lc/d/b/a/e/a/ld1;->c:Lc/d/b/a/e/a/od1;

    iput-object p4, p0, Lc/d/b/a/e/a/ld1;->d:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/ai1;
    .locals 8
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/ld1;->c:Lc/d/b/a/e/a/od1;

    iget-object v1, p0, Lc/d/b/a/e/a/ld1;->b:Lc/d/b/a/e/a/nd1;

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/od1;->a(Lc/d/b/a/e/a/nd1;)Lc/d/b/a/e/a/a40;

    move-result-object v0

    invoke-interface {v0}, Lc/d/b/a/e/a/a40;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/b40;

    invoke-interface {v0}, Lc/d/b/a/e/a/b40;->zza()Lc/d/b/a/e/a/mg1;

    move-result-object v0

    iget-object v2, v0, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object v3, v0, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    iget-object v6, v0, Lc/d/b/a/e/a/mg1;->j:Lc/d/b/a/e/a/os2;

    iget-object v0, p0, Lc/d/b/a/e/a/ld1;->a:Lc/d/b/a/e/a/rh1;

    check-cast v0, Lc/d/b/a/e/a/sh1;

    .line 1
    new-instance v1, Lc/d/b/a/e/a/bi;

    iget-object v4, v0, Lc/d/b/a/e/a/sh1;->b:Lc/d/b/a/e/a/xh1;

    iget-object v4, v4, Lc/d/b/a/e/a/xh1;->c:Landroid/content/Context;

    invoke-direct {v1, v4}, Lc/d/b/a/e/a/bi;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1}, Lc/d/b/a/e/a/bi;->a()Lc/d/b/a/e/a/ci;

    move-result-object v1

    iget v4, v1, Lc/d/b/a/e/a/ci;->j:I

    new-instance v7, Lc/d/b/a/e/a/bi1;

    iget-object v0, v0, Lc/d/b/a/e/a/sh1;->b:Lc/d/b/a/e/a/xh1;

    iget-object v5, v0, Lc/d/b/a/e/a/xh1;->i:Ljava/lang/String;

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/bi1;-><init>(Lc/d/b/a/e/a/ds2;Ljava/lang/String;ILjava/lang/String;Lc/d/b/a/e/a/os2;)V

    return-object v7
.end method
