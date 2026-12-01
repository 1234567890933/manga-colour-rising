.class public final Lc/d/b/a/e/a/jw0;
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

.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/hk0;

.field public final d:Lc/d/b/a/e/a/mg1;

.field public final e:Ljava/util/concurrent/Executor;

.field public final f:Lc/d/b/a/e/a/tp1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/tp1<",
            "Lc/d/b/a/e/a/wf1;",
            "Lc/d/b/a/a/v/b/l;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/vz;Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/hk0;Lc/d/b/a/e/a/mg1;Lc/d/b/a/e/a/tp1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/vz;",
            "Landroid/content/Context;",
            "Ljava/util/concurrent/Executor;",
            "Lc/d/b/a/e/a/hk0;",
            "Lc/d/b/a/e/a/mg1;",
            "Lc/d/b/a/e/a/tp1<",
            "Lc/d/b/a/e/a/wf1;",
            "Lc/d/b/a/a/v/b/l;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/jw0;->b:Landroid/content/Context;

    iput-object p1, p0, Lc/d/b/a/e/a/jw0;->a:Lc/d/b/a/e/a/vz;

    iput-object p3, p0, Lc/d/b/a/e/a/jw0;->e:Ljava/util/concurrent/Executor;

    iput-object p4, p0, Lc/d/b/a/e/a/jw0;->c:Lc/d/b/a/e/a/hk0;

    iput-object p5, p0, Lc/d/b/a/e/a/jw0;->d:Lc/d/b/a/e/a/mg1;

    iput-object p6, p0, Lc/d/b/a/e/a/jw0;->f:Lc/d/b/a/e/a/tp1;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Z
    .locals 0

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lc/d/b/a/e/a/bg1;->a:Ljava/lang/String;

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

    const/4 v0, 0x0

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/dw0;

    invoke-direct {v1, p0, p1, p2}, Lc/d/b/a/e/a/dw0;-><init>(Lc/d/b/a/e/a/jw0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)V

    iget-object p1, p0, Lc/d/b/a/e/a/jw0;->e:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1, p1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
