.class public final Lc/d/b/a/e/a/mc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/d31;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/d31<",
        "Lc/d/b/a/e/a/yy;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Lc/d/b/a/e/a/ct;

.field public final d:Lc/d/b/a/e/a/m21;

.field public final e:Lc/d/b/a/e/a/q21;

.field public final f:Landroid/view/ViewGroup;

.field public g:Lc/d/b/a/e/a/o3;

.field public final h:Lc/d/b/a/e/a/e70;

.field public final i:Lc/d/b/a/e/a/lg1;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public j:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/yy;",
            ">;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/ct;Lc/d/b/a/e/a/m21;Lc/d/b/a/e/a/q21;Lc/d/b/a/e/a/lg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/mc1;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    iput-object p4, p0, Lc/d/b/a/e/a/mc1;->c:Lc/d/b/a/e/a/ct;

    iput-object p5, p0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    iput-object p6, p0, Lc/d/b/a/e/a/mc1;->e:Lc/d/b/a/e/a/q21;

    iput-object p7, p0, Lc/d/b/a/e/a/mc1;->i:Lc/d/b/a/e/a/lg1;

    invoke-virtual {p4}, Lc/d/b/a/e/a/ct;->i()Lc/d/b/a/e/a/e70;

    move-result-object p2

    iput-object p2, p0, Lc/d/b/a/e/a/mc1;->h:Lc/d/b/a/e/a/e70;

    new-instance p2, Landroid/widget/FrameLayout;

    invoke-direct {p2, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lc/d/b/a/e/a/mc1;->f:Landroid/view/ViewGroup;

    .line 1
    iput-object p3, p7, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/mc1;->j:Lc/d/b/a/e/a/ct1;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final b(Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/b31;Lc/d/b/a/e/a/c31;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ds2;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/b31;",
            "Lc/d/b/a/e/a/c31<",
            "-",
            "Lc/d/b/a/e/a/yy;",
            ">;)Z"
        }
    .end annotation

    const/4 p3, 0x0

    if-nez p2, :cond_0

    const-string p1, "Ad unit ID should not be null for banner ad."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    new-instance p2, Lc/d/b/a/e/a/ic1;

    invoke-direct {p2, p0}, Lc/d/b/a/e/a/ic1;-><init>(Lc/d/b/a/e/a/mc1;)V

    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return p3

    :cond_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/mc1;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    return p3

    :cond_1
    sget-object v0, Lc/d/b/a/e/a/w2;->g5:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_2

    iget-boolean v0, p1, Lc/d/b/a/e/a/ds2;->g:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/e/a/mc1;->c:Lc/d/b/a/e/a/ct;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ct;->z()Lc/d/b/a/e/a/kp0;

    move-result-object v0

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/kp0;->b(Z)V

    :cond_2
    iget-object v0, p0, Lc/d/b/a/e/a/mc1;->i:Lc/d/b/a/e/a/lg1;

    .line 3
    iput-object p2, v0, Lc/d/b/a/e/a/lg1;->c:Ljava/lang/String;

    .line 4
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->a:Lc/d/b/a/e/a/ds2;

    .line 5
    invoke-virtual {v0}, Lc/d/b/a/e/a/lg1;->a()Lc/d/b/a/e/a/mg1;

    move-result-object p1

    sget-object p2, Lc/d/b/a/e/a/k4;->b:Lc/d/b/a/e/a/v3;

    invoke-virtual {p2}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    const/4 v0, 0x0

    if-eqz p2, :cond_4

    iget-object p2, p0, Lc/d/b/a/e/a/mc1;->i:Lc/d/b/a/e/a/lg1;

    .line 6
    iget-object p2, p2, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    .line 7
    iget-boolean p2, p2, Lc/d/b/a/e/a/hs2;->l:Z

    if-eqz p2, :cond_4

    iget-object p1, p0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    if-eqz p1, :cond_3

    const/4 p2, 0x7

    invoke-static {p2, v0, v0}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object p2

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/m21;->Q(Lc/d/b/a/e/a/xr2;)V

    :cond_3
    return p3

    :cond_4
    sget-object p2, Lc/d/b/a/e/a/w2;->F4:Lc/d/b/a/e/a/o2;

    .line 8
    iget-object p3, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 9
    invoke-virtual {p3, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_5

    iget-object p2, p0, Lc/d/b/a/e/a/mc1;->c:Lc/d/b/a/e/a/ct;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ct;->l()Lc/d/b/a/e/a/mu;

    move-result-object p2

    new-instance p3, Lc/d/b/a/e/a/c40;

    invoke-direct {p3}, Lc/d/b/a/e/a/c40;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->a:Landroid/content/Context;

    .line 10
    iput-object v1, p3, Lc/d/b/a/e/a/c40;->a:Landroid/content/Context;

    .line 11
    iput-object p1, p3, Lc/d/b/a/e/a/c40;->b:Lc/d/b/a/e/a/mg1;

    .line 12
    new-instance p1, Lc/d/b/a/e/a/d40;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/d40;-><init>(Lc/d/b/a/e/a/c40;)V

    .line 13
    iput-object p1, p2, Lc/d/b/a/e/a/mu;->b:Lc/d/b/a/e/a/d40;

    .line 14
    new-instance p1, Lc/d/b/a/e/a/r80;

    invoke-direct {p1}, Lc/d/b/a/e/a/r80;-><init>()V

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p3, v1}, Lc/d/b/a/e/a/r80;->g(Lc/d/b/a/e/a/j70;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p3, v1}, Lc/d/b/a/e/a/r80;->d(Lc/d/b/a/e/a/zc2;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    .line 15
    new-instance p3, Lc/d/b/a/e/a/s80;

    invoke-direct {p3, p1}, Lc/d/b/a/e/a/s80;-><init>(Lc/d/b/a/e/a/r80;)V

    .line 16
    iput-object p3, p2, Lc/d/b/a/e/a/mu;->a:Lc/d/b/a/e/a/s80;

    .line 17
    new-instance p1, Lc/d/b/a/e/a/v01;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->g:Lc/d/b/a/e/a/o3;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/v01;-><init>(Lc/d/b/a/e/a/o3;)V

    .line 18
    iput-object p1, p2, Lc/d/b/a/e/a/mu;->c:Lc/d/b/a/e/a/v01;

    .line 19
    new-instance p1, Lc/d/b/a/e/a/uc0;

    sget-object p3, Lc/d/b/a/e/a/ue0;->h:Lc/d/b/a/e/a/ue0;

    invoke-direct {p1, p3, v0}, Lc/d/b/a/e/a/uc0;-><init>(Lc/d/b/a/e/a/ue0;Lc/d/b/a/e/a/g;)V

    .line 20
    iput-object p1, p2, Lc/d/b/a/e/a/mu;->f:Lc/d/b/a/e/a/uc0;

    .line 21
    new-instance p1, Lc/d/b/a/e/a/q00;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->h:Lc/d/b/a/e/a/e70;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/q00;-><init>(Lc/d/b/a/e/a/e70;)V

    .line 22
    iput-object p1, p2, Lc/d/b/a/e/a/mu;->d:Lc/d/b/a/e/a/q00;

    .line 23
    new-instance p1, Lc/d/b/a/e/a/vy;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->f:Landroid/view/ViewGroup;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/vy;-><init>(Landroid/view/ViewGroup;)V

    goto/16 :goto_0

    :cond_5
    iget-object p2, p0, Lc/d/b/a/e/a/mc1;->c:Lc/d/b/a/e/a/ct;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ct;->l()Lc/d/b/a/e/a/mu;

    move-result-object p2

    new-instance p3, Lc/d/b/a/e/a/c40;

    invoke-direct {p3}, Lc/d/b/a/e/a/c40;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->a:Landroid/content/Context;

    .line 24
    iput-object v1, p3, Lc/d/b/a/e/a/c40;->a:Landroid/content/Context;

    .line 25
    iput-object p1, p3, Lc/d/b/a/e/a/c40;->b:Lc/d/b/a/e/a/mg1;

    .line 26
    new-instance p1, Lc/d/b/a/e/a/d40;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/d40;-><init>(Lc/d/b/a/e/a/c40;)V

    .line 27
    iput-object p1, p2, Lc/d/b/a/e/a/mu;->b:Lc/d/b/a/e/a/d40;

    .line 28
    new-instance p1, Lc/d/b/a/e/a/r80;

    invoke-direct {p1}, Lc/d/b/a/e/a/r80;-><init>()V

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p3, v1}, Lc/d/b/a/e/a/r80;->g(Lc/d/b/a/e/a/j70;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p3, v1}, Lc/d/b/a/e/a/r80;->e(Lc/d/b/a/e/a/tr2;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->e:Lc/d/b/a/e/a/q21;

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p3, v1}, Lc/d/b/a/e/a/r80;->e(Lc/d/b/a/e/a/tr2;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    .line 29
    iget-object v3, p1, Lc/d/b/a/e/a/r80;->e:Ljava/util/Set;

    new-instance v4, Lc/d/b/a/e/a/la0;

    invoke-direct {v4, p3, v1}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-interface {v3, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 30
    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p3, v1}, Lc/d/b/a/e/a/r80;->a(Lc/d/b/a/e/a/r40;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p3, v1}, Lc/d/b/a/e/a/r80;->b(Lc/d/b/a/e/a/e60;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p3, v1}, Lc/d/b/a/e/a/r80;->c(Lc/d/b/a/e/a/u40;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p3, v1}, Lc/d/b/a/e/a/r80;->d(Lc/d/b/a/e/a/zc2;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    iget-object v1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p3, v1}, Lc/d/b/a/e/a/r80;->f(Lc/d/b/a/e/a/b70;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    .line 31
    new-instance p3, Lc/d/b/a/e/a/s80;

    invoke-direct {p3, p1}, Lc/d/b/a/e/a/s80;-><init>(Lc/d/b/a/e/a/r80;)V

    .line 32
    iput-object p3, p2, Lc/d/b/a/e/a/mu;->a:Lc/d/b/a/e/a/s80;

    .line 33
    new-instance p1, Lc/d/b/a/e/a/v01;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->g:Lc/d/b/a/e/a/o3;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/v01;-><init>(Lc/d/b/a/e/a/o3;)V

    .line 34
    iput-object p1, p2, Lc/d/b/a/e/a/mu;->c:Lc/d/b/a/e/a/v01;

    .line 35
    new-instance p1, Lc/d/b/a/e/a/uc0;

    sget-object p3, Lc/d/b/a/e/a/ue0;->h:Lc/d/b/a/e/a/ue0;

    invoke-direct {p1, p3, v0}, Lc/d/b/a/e/a/uc0;-><init>(Lc/d/b/a/e/a/ue0;Lc/d/b/a/e/a/g;)V

    .line 36
    iput-object p1, p2, Lc/d/b/a/e/a/mu;->f:Lc/d/b/a/e/a/uc0;

    .line 37
    new-instance p1, Lc/d/b/a/e/a/q00;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->h:Lc/d/b/a/e/a/e70;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/q00;-><init>(Lc/d/b/a/e/a/e70;)V

    .line 38
    iput-object p1, p2, Lc/d/b/a/e/a/mu;->d:Lc/d/b/a/e/a/q00;

    .line 39
    new-instance p1, Lc/d/b/a/e/a/vy;

    iget-object p3, p0, Lc/d/b/a/e/a/mc1;->f:Landroid/view/ViewGroup;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/vy;-><init>(Landroid/view/ViewGroup;)V

    .line 40
    :goto_0
    iput-object p1, p2, Lc/d/b/a/e/a/mu;->e:Lc/d/b/a/e/a/vy;

    .line 41
    invoke-virtual {p2}, Lc/d/b/a/e/a/mu;->e()Lc/d/b/a/e/a/vz;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/vz;->b()Lc/d/b/a/e/a/b20;

    move-result-object p2

    invoke-virtual {p2}, Lc/d/b/a/e/a/b20;->b()Lc/d/b/a/e/a/ct1;

    move-result-object p3

    invoke-virtual {p2, p3}, Lc/d/b/a/e/a/b20;->c(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ct1;

    move-result-object p2

    iput-object p2, p0, Lc/d/b/a/e/a/mc1;->j:Lc/d/b/a/e/a/ct1;

    new-instance p3, Lc/d/b/a/e/a/lc1;

    invoke-direct {p3, p0, p4, p1}, Lc/d/b/a/e/a/lc1;-><init>(Lc/d/b/a/e/a/mc1;Lc/d/b/a/e/a/c31;Lc/d/b/a/e/a/vz;)V

    iget-object p1, p0, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    .line 42
    new-instance p4, Lc/d/b/a/e/a/vs1;

    invoke-direct {p4, p2, p3}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    check-cast p2, Lc/d/b/a/e/a/ij1;

    .line 43
    iget-object p2, p2, Lc/d/b/a/e/a/ij1;->d:Lc/d/b/a/e/a/ct1;

    invoke-interface {p2, p4, p1}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return v2
.end method

.method public final c()Z
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/mc1;->f:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/View;

    if-nez v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    check-cast v0, Landroid/view/View;

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 3
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    const-string v4, "power"

    invoke-virtual {v2, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/PowerManager;

    goto :goto_0

    :cond_1
    move-object v2, v3

    :goto_0
    const-string v4, "keyguard"

    .line 4
    invoke-virtual {v1, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_2

    instance-of v4, v1, Landroid/app/KeyguardManager;

    if-eqz v4, :cond_2

    move-object v3, v1

    check-cast v3, Landroid/app/KeyguardManager;

    .line 5
    :cond_2
    invoke-static {v0, v2, v3}, Lc/d/b/a/a/v/b/g1;->q(Landroid/view/View;Landroid/os/PowerManager;Landroid/app/KeyguardManager;)Z

    move-result v0

    return v0
.end method
