.class public final synthetic Lc/d/b/a/e/a/zw0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/cx0;

.field public final b:Lc/d/b/a/e/a/hg1;

.field public final c:Lc/d/b/a/e/a/wf1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/cx0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/zw0;->a:Lc/d/b/a/e/a/cx0;

    iput-object p2, p0, Lc/d/b/a/e/a/zw0;->b:Lc/d/b/a/e/a/hg1;

    iput-object p3, p0, Lc/d/b/a/e/a/zw0;->c:Lc/d/b/a/e/a/wf1;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/zw0;->a:Lc/d/b/a/e/a/cx0;

    iget-object v1, p0, Lc/d/b/a/e/a/zw0;->b:Lc/d/b/a/e/a/hg1;

    iget-object v2, p0, Lc/d/b/a/e/a/zw0;->c:Lc/d/b/a/e/a/wf1;

    .line 1
    iget-object v3, v0, Lc/d/b/a/e/a/cx0;->a:Lc/d/b/a/e/a/vz;

    new-instance v4, Lc/d/b/a/e/a/m10;

    const/4 v5, 0x0

    invoke-direct {v4, v1, v2, v5}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance v5, Lc/d/b/a/e/a/h00;

    iget-object v6, v1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v6, v6, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    invoke-virtual {v6}, Lc/d/b/a/e/a/mg1;->a()Lc/d/b/a/e/a/u6;

    move-result-object v6

    new-instance v7, Lc/d/b/a/e/a/ax0;

    invoke-direct {v7, v0, v1, v2}, Lc/d/b/a/e/a/ax0;-><init>(Lc/d/b/a/e/a/cx0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)V

    invoke-direct {v5, v6, v7}, Lc/d/b/a/e/a/h00;-><init>(Lc/d/b/a/e/a/u6;Ljava/lang/Runnable;)V

    invoke-virtual {v3, v4, v5}, Lc/d/b/a/e/a/vz;->d(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/h00;)Lc/d/b/a/e/a/ou;

    move-result-object v0

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/ou;->o:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/g00;

    const-string v1, "Cannot return null from a non-@Nullable @Provides method"

    .line 3
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-object v0
.end method
