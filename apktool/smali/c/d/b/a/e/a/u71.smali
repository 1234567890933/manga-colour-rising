.class public final Lc/d/b/a/e/a/u71;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/v71;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/dt1;

.field public final b:Ljava/util/concurrent/ScheduledExecutorService;

.field public final c:Lc/d/b/a/e/a/k11;

.field public final d:Landroid/content/Context;

.field public final e:Lc/d/b/a/e/a/mg1;

.field public final f:Lc/d/b/a/e/a/f11;

.field public final g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dt1;Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/String;Lc/d/b/a/e/a/k11;Landroid/content/Context;Lc/d/b/a/e/a/mg1;Lc/d/b/a/e/a/f11;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/u71;->a:Lc/d/b/a/e/a/dt1;

    iput-object p2, p0, Lc/d/b/a/e/a/u71;->b:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p3, p0, Lc/d/b/a/e/a/u71;->g:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/a/u71;->c:Lc/d/b/a/e/a/k11;

    iput-object p5, p0, Lc/d/b/a/e/a/u71;->d:Landroid/content/Context;

    iput-object p6, p0, Lc/d/b/a/e/a/u71;->e:Lc/d/b/a/e/a/mg1;

    iput-object p7, p0, Lc/d/b/a/e/a/u71;->f:Lc/d/b/a/e/a/f11;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/v71;",
            ">;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/q71;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/q71;-><init>(Lc/d/b/a/e/a/u71;)V

    iget-object v1, p0, Lc/d/b/a/e/a/u71;->a:Lc/d/b/a/e/a/dt1;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->n(Lc/d/b/a/e/a/hs1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
