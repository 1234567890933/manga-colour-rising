.class public final Lc/d/b/a/e/a/u31;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# instance fields
.field public final a:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ct1;Ljava/util/concurrent/Executor;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/concurrent/Executor;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/u31;->a:Lc/d/b/a/e/a/ct1;

    iput-object p2, p0, Lc/d/b/a/e/a/u31;->b:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/u31;->a:Lc/d/b/a/e/a/ct1;

    sget-object v1, Lc/d/b/a/e/a/s31;->a:Lc/d/b/a/e/a/is1;

    iget-object v2, p0, Lc/d/b/a/e/a/u31;->b:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
