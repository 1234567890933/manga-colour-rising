.class public final Lc/d/b/a/a/z/a/y;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/ct1<",
        "Lc/d/b/a/a/z/a/c;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/bk1;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/a/z/a/a0;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/y30;",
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
            "Lc/d/b/a/e/a/bk1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/a/z/a/a0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/y30;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/z/a/y;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/a/z/a/y;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/a/z/a/y;->c:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/a/z/a/y;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/bk1;

    iget-object v1, p0, Lc/d/b/a/a/z/a/y;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/a/z/a/b;

    .line 1
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    const-string v3, "Cannot return null from a non-@Nullable @Provides method"

    .line 2
    invoke-static {v2, v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    iget-object v1, v1, Lc/d/b/a/a/z/a/b;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/wq0;

    invoke-virtual {v1}, Lc/d/b/a/e/a/wq0;->b()Lc/d/b/a/e/a/vq0;

    move-result-object v1

    new-instance v3, Lc/d/b/a/a/z/a/a0;

    invoke-direct {v3, v2, v1}, Lc/d/b/a/a/z/a/a0;-><init>(Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/vq0;)V

    .line 4
    iget-object v1, p0, Lc/d/b/a/a/z/a/y;->c:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/z30;

    invoke-virtual {v1}, Lc/d/b/a/e/a/z30;->b()Lc/d/b/a/e/a/y30;

    move-result-object v1

    sget-object v2, Lc/d/b/a/e/a/vj1;->v:Lc/d/b/a/e/a/vj1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/y30;->b()Lc/d/b/a/e/a/ct1;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object v0

    .line 5
    iget-object v1, v0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 6
    iget-object v1, v1, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 7
    invoke-virtual {v0, v3, v1}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object v0

    .line 8
    sget-object v1, Lc/d/b/a/e/a/w2;->e3:Lc/d/b/a/e/a/o2;

    .line 9
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 10
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    int-to-long v1, v1

    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v1, v2, v3}, Lc/d/b/a/e/a/sj1;->e(JLjava/util/concurrent/TimeUnit;)Lc/d/b/a/e/a/sj1;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object v0

    return-object v0
.end method
