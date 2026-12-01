.class public final Lc/d/b/a/e/a/cx0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hv0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/hv0<",
        "Lc/d/b/a/e/a/yy;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/vz;

.field public final b:Lc/d/b/a/e/a/jw0;

.field public final c:Lc/d/b/a/e/a/dt1;

.field public final d:Lc/d/b/a/e/a/t40;

.field public final e:Ljava/util/concurrent/ScheduledExecutorService;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/vz;Lc/d/b/a/e/a/jw0;Lc/d/b/a/e/a/t40;Ljava/util/concurrent/ScheduledExecutorService;Lc/d/b/a/e/a/dt1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/cx0;->a:Lc/d/b/a/e/a/vz;

    iput-object p2, p0, Lc/d/b/a/e/a/cx0;->b:Lc/d/b/a/e/a/jw0;

    iput-object p3, p0, Lc/d/b/a/e/a/cx0;->d:Lc/d/b/a/e/a/t40;

    iput-object p4, p0, Lc/d/b/a/e/a/cx0;->e:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p5, p0, Lc/d/b/a/e/a/cx0;->c:Lc/d/b/a/e/a/dt1;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Z
    .locals 1

    iget-object v0, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v0, v0, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/mg1;->a()Lc/d/b/a/e/a/u6;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/cx0;->b:Lc/d/b/a/e/a/jw0;

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/jw0;->a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hg1;",
            "Lc/d/b/a/e/a/wf1;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/yy;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/cx0;->c:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/zw0;

    invoke-direct {v1, p0, p1, p2}, Lc/d/b/a/e/a/zw0;-><init>(Lc/d/b/a/e/a/cx0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)V

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
