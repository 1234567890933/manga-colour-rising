.class public final Lc/d/b/a/e/a/k31;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/d31;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/d31<",
        "Lc/d/b/a/e/a/x00;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/lg1;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/ct;

.field public final c:Landroid/content/Context;

.field public final d:Lc/d/b/a/e/a/a31;

.field public e:Lc/d/b/a/e/a/l10;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ct;Landroid/content/Context;Lc/d/b/a/e/a/a31;Lc/d/b/a/e/a/lg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/k31;->b:Lc/d/b/a/e/a/ct;

    iput-object p2, p0, Lc/d/b/a/e/a/k31;->c:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/k31;->d:Lc/d/b/a/e/a/a31;

    iput-object p4, p0, Lc/d/b/a/e/a/k31;->a:Lc/d/b/a/e/a/lg1;

    .line 1
    iget-object p1, p3, Lc/d/b/a/e/a/a31;->b:Lc/d/b/a/e/a/m21;

    .line 2
    iput-object p1, p4, Lc/d/b/a/e/a/lg1;->q:Lc/d/b/a/e/a/m21;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/k31;->e:Lc/d/b/a/e/a/l10;

    if-eqz v0, :cond_0

    .line 1
    iget-boolean v0, v0, Lc/d/b/a/e/a/l10;->d:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final b(Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/b31;Lc/d/b/a/e/a/c31;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ds2;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/b31;",
            "Lc/d/b/a/e/a/c31<",
            "-",
            "Lc/d/b/a/e/a/x00;",
            ">;)Z"
        }
    .end annotation

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/k31;->c:Landroid/content/Context;

    invoke-static {v0}, Lc/d/b/a/a/v/b/g1;->h(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p1, Lc/d/b/a/e/a/ds2;->t:Lc/d/b/a/e/a/vr2;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string p1, "Failed to load the ad because app ID is missing."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/k31;->b:Lc/d/b/a/e/a/ct;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ct;->f()Ljava/util/concurrent/Executor;

    move-result-object p1

    new-instance p2, Lc/d/b/a/e/a/f31;

    invoke-direct {p2, p0}, Lc/d/b/a/e/a/f31;-><init>(Lc/d/b/a/e/a/k31;)V

    goto :goto_1

    :cond_1
    :goto_0
    if-nez p2, :cond_2

    const-string p1, "Ad unit ID should not be null for NativeAdLoader."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/k31;->b:Lc/d/b/a/e/a/ct;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ct;->f()Ljava/util/concurrent/Executor;

    move-result-object p1

    new-instance p2, Lc/d/b/a/e/a/g31;

    invoke-direct {p2, p0}, Lc/d/b/a/e/a/g31;-><init>(Lc/d/b/a/e/a/k31;)V

    :goto_1
    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    const/4 p1, 0x0

    return p1

    :cond_2
    iget-object p2, p0, Lc/d/b/a/e/a/k31;->c:Landroid/content/Context;

    iget-boolean v0, p1, Lc/d/b/a/e/a/ds2;->g:Z

    invoke-static {p2, v0}, Lc/d/b/a/e/a/hu0;->i(Landroid/content/Context;Z)V

    sget-object p2, Lc/d/b/a/e/a/w2;->g5:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    const/4 v0, 0x1

    if-eqz p2, :cond_3

    iget-boolean p2, p1, Lc/d/b/a/e/a/ds2;->g:Z

    if-eqz p2, :cond_3

    iget-object p2, p0, Lc/d/b/a/e/a/k31;->b:Lc/d/b/a/e/a/ct;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ct;->z()Lc/d/b/a/e/a/kp0;

    move-result-object p2

    invoke-virtual {p2, v0}, Lc/d/b/a/e/a/kp0;->b(Z)V

    :cond_3
    check-cast p3, Lc/d/b/a/e/a/e31;

    iget p2, p3, Lc/d/b/a/e/a/e31;->a:I

    iget-object p3, p0, Lc/d/b/a/e/a/k31;->a:Lc/d/b/a/e/a/lg1;

    .line 5
    iput-object p1, p3, Lc/d/b/a/e/a/lg1;->a:Lc/d/b/a/e/a/ds2;

    .line 6
    iput p2, p3, Lc/d/b/a/e/a/lg1;->m:I

    .line 7
    invoke-virtual {p3}, Lc/d/b/a/e/a/lg1;->a()Lc/d/b/a/e/a/mg1;

    move-result-object p1

    iget-object p2, p1, Lc/d/b/a/e/a/mg1;->n:Lc/d/b/a/e/a/y;

    if-eqz p2, :cond_4

    iget-object p3, p0, Lc/d/b/a/e/a/k31;->d:Lc/d/b/a/e/a/a31;

    .line 8
    iget-object p3, p3, Lc/d/b/a/e/a/a31;->b:Lc/d/b/a/e/a/m21;

    .line 9
    iget-object v1, p3, Lc/d/b/a/e/a/m21;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget-object p2, p3, Lc/d/b/a/e/a/m21;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {p3}, Lc/d/b/a/e/a/m21;->n()V

    .line 10
    :cond_4
    iget-object p2, p0, Lc/d/b/a/e/a/k31;->b:Lc/d/b/a/e/a/ct;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ct;->s()Lc/d/b/a/e/a/zt;

    move-result-object p2

    new-instance p3, Lc/d/b/a/e/a/c40;

    invoke-direct {p3}, Lc/d/b/a/e/a/c40;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/k31;->c:Landroid/content/Context;

    .line 11
    iput-object v1, p3, Lc/d/b/a/e/a/c40;->a:Landroid/content/Context;

    .line 12
    iput-object p1, p3, Lc/d/b/a/e/a/c40;->b:Lc/d/b/a/e/a/mg1;

    .line 13
    new-instance p1, Lc/d/b/a/e/a/d40;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/d40;-><init>(Lc/d/b/a/e/a/c40;)V

    .line 14
    iput-object p1, p2, Lc/d/b/a/e/a/zt;->b:Lc/d/b/a/e/a/d40;

    .line 15
    new-instance p1, Lc/d/b/a/e/a/r80;

    invoke-direct {p1}, Lc/d/b/a/e/a/r80;-><init>()V

    iget-object p3, p0, Lc/d/b/a/e/a/k31;->d:Lc/d/b/a/e/a/a31;

    .line 16
    iget-object p3, p3, Lc/d/b/a/e/a/a31;->b:Lc/d/b/a/e/a/m21;

    .line 17
    iget-object v1, p0, Lc/d/b/a/e/a/k31;->b:Lc/d/b/a/e/a/ct;

    invoke-virtual {v1}, Lc/d/b/a/e/a/ct;->f()Ljava/util/concurrent/Executor;

    move-result-object v1

    invoke-virtual {p1, p3, v1}, Lc/d/b/a/e/a/r80;->d(Lc/d/b/a/e/a/zc2;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    .line 18
    new-instance p3, Lc/d/b/a/e/a/s80;

    invoke-direct {p3, p1}, Lc/d/b/a/e/a/s80;-><init>(Lc/d/b/a/e/a/r80;)V

    .line 19
    iput-object p3, p2, Lc/d/b/a/e/a/zt;->a:Lc/d/b/a/e/a/s80;

    .line 20
    iget-object p1, p0, Lc/d/b/a/e/a/k31;->d:Lc/d/b/a/e/a/a31;

    .line 21
    new-instance p3, Lc/d/b/a/e/a/uc0;

    iget-object v1, p1, Lc/d/b/a/e/a/a31;->a:Lc/d/b/a/e/a/ue0;

    iget-object p1, p1, Lc/d/b/a/e/a/a31;->b:Lc/d/b/a/e/a/m21;

    invoke-virtual {p1}, Lc/d/b/a/e/a/m21;->a()Lc/d/b/a/e/a/g;

    move-result-object p1

    invoke-direct {p3, v1, p1}, Lc/d/b/a/e/a/uc0;-><init>(Lc/d/b/a/e/a/ue0;Lc/d/b/a/e/a/g;)V

    .line 22
    iput-object p3, p2, Lc/d/b/a/e/a/zt;->c:Lc/d/b/a/e/a/uc0;

    .line 23
    new-instance p1, Lc/d/b/a/e/a/vy;

    const/4 p3, 0x0

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/vy;-><init>(Landroid/view/ViewGroup;)V

    .line 24
    iput-object p1, p2, Lc/d/b/a/e/a/zt;->d:Lc/d/b/a/e/a/vy;

    .line 25
    invoke-virtual {p2}, Lc/d/b/a/e/a/zt;->e()Lc/d/b/a/e/a/zc0;

    move-result-object p1

    iget-object p2, p0, Lc/d/b/a/e/a/k31;->b:Lc/d/b/a/e/a/ct;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ct;->y()Lc/d/b/a/e/a/ah1;

    move-result-object p2

    invoke-virtual {p2, v0}, Lc/d/b/a/e/a/ah1;->a(I)V

    new-instance p2, Lc/d/b/a/e/a/l10;

    sget-object p3, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    const-string v1, "Cannot return null from a non-@Nullable @Provides method"

    .line 26
    invoke-static {p3, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    iget-object v1, p0, Lc/d/b/a/e/a/k31;->b:Lc/d/b/a/e/a/ct;

    invoke-virtual {v1}, Lc/d/b/a/e/a/ct;->g()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v1

    invoke-virtual {p1}, Lc/d/b/a/e/a/zc0;->a()Lc/d/b/a/e/a/b20;

    move-result-object v2

    invoke-virtual {v2}, Lc/d/b/a/e/a/b20;->b()Lc/d/b/a/e/a/ct1;

    move-result-object v3

    invoke-virtual {v2, v3}, Lc/d/b/a/e/a/b20;->c(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    invoke-direct {p2, p3, v1, v2}, Lc/d/b/a/e/a/l10;-><init>(Ljava/util/concurrent/Executor;Ljava/util/concurrent/ScheduledExecutorService;Lc/d/b/a/e/a/ct1;)V

    iput-object p2, p0, Lc/d/b/a/e/a/k31;->e:Lc/d/b/a/e/a/l10;

    new-instance v1, Lc/d/b/a/e/a/j31;

    invoke-direct {v1, p0, p4, p1}, Lc/d/b/a/e/a/j31;-><init>(Lc/d/b/a/e/a/k31;Lc/d/b/a/e/a/c31;Lc/d/b/a/e/a/zc0;)V

    .line 28
    new-instance p1, Lc/d/b/a/e/a/j10;

    invoke-direct {p1, p2, v1}, Lc/d/b/a/e/a/j10;-><init>(Lc/d/b/a/e/a/l10;Lc/d/b/a/e/a/us1;)V

    .line 29
    new-instance p2, Lc/d/b/a/e/a/vs1;

    invoke-direct {p2, v2, p1}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    check-cast v2, Lc/d/b/a/e/a/ij1;

    .line 30
    iget-object p1, v2, Lc/d/b/a/e/a/ij1;->d:Lc/d/b/a/e/a/ct1;

    invoke-interface {p1, p2, p3}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return v0
.end method
