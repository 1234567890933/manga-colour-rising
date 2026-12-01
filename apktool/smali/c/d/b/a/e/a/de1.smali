.class public final Lc/d/b/a/e/a/de1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/d31;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/d31<",
        "Lc/d/b/a/e/a/hb0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Lc/d/b/a/e/a/ct;

.field public final d:Lc/d/b/a/e/a/m21;

.field public final e:Lc/d/b/a/e/a/bf1;

.field public f:Lc/d/b/a/e/a/o3;

.field public final g:Lc/d/b/a/e/a/lg1;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public h:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/hb0;",
            ">;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/ct;Lc/d/b/a/e/a/m21;Lc/d/b/a/e/a/bf1;Lc/d/b/a/e/a/lg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/de1;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lc/d/b/a/e/a/de1;->c:Lc/d/b/a/e/a/ct;

    iput-object p4, p0, Lc/d/b/a/e/a/de1;->d:Lc/d/b/a/e/a/m21;

    iput-object p6, p0, Lc/d/b/a/e/a/de1;->g:Lc/d/b/a/e/a/lg1;

    iput-object p5, p0, Lc/d/b/a/e/a/de1;->e:Lc/d/b/a/e/a/bf1;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->h:Lc/d/b/a/e/a/ct1;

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
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ds2;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/b31;",
            "Lc/d/b/a/e/a/c31<",
            "-",
            "Lc/d/b/a/e/a/hb0;",
            ">;)Z"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p2, :cond_0

    const-string p1, "Ad unit ID should not be null for interstitial ad."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    new-instance p2, Lc/d/b/a/e/a/xd1;

    invoke-direct {p2, p0}, Lc/d/b/a/e/a/xd1;-><init>(Lc/d/b/a/e/a/de1;)V

    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return v0

    :cond_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/de1;->a()Z

    move-result v1

    if-eqz v1, :cond_1

    return v0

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

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->c:Lc/d/b/a/e/a/ct;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ct;->z()Lc/d/b/a/e/a/kp0;

    move-result-object v0

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/kp0;->b(Z)V

    :cond_2
    check-cast p3, Lc/d/b/a/e/a/wd1;

    iget-object p3, p3, Lc/d/b/a/e/a/wd1;->a:Lc/d/b/a/e/a/hs2;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->g:Lc/d/b/a/e/a/lg1;

    .line 3
    iput-object p2, v0, Lc/d/b/a/e/a/lg1;->c:Ljava/lang/String;

    .line 4
    iput-object p3, v0, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    .line 5
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->a:Lc/d/b/a/e/a/ds2;

    .line 6
    invoke-virtual {v0}, Lc/d/b/a/e/a/lg1;->a()Lc/d/b/a/e/a/mg1;

    move-result-object p1

    sget-object p2, Lc/d/b/a/e/a/w2;->H4:Lc/d/b/a/e/a/o2;

    .line 7
    iget-object p3, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {p3, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_3

    iget-object p2, p0, Lc/d/b/a/e/a/de1;->c:Lc/d/b/a/e/a/ct;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ct;->q()Lc/d/b/a/e/a/vu;

    move-result-object p2

    new-instance p3, Lc/d/b/a/e/a/c40;

    invoke-direct {p3}, Lc/d/b/a/e/a/c40;-><init>()V

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->a:Landroid/content/Context;

    .line 9
    iput-object v0, p3, Lc/d/b/a/e/a/c40;->a:Landroid/content/Context;

    .line 10
    iput-object p1, p3, Lc/d/b/a/e/a/c40;->b:Lc/d/b/a/e/a/mg1;

    .line 11
    new-instance p1, Lc/d/b/a/e/a/d40;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/d40;-><init>(Lc/d/b/a/e/a/c40;)V

    .line 12
    iput-object p1, p2, Lc/d/b/a/e/a/vu;->b:Lc/d/b/a/e/a/d40;

    .line 13
    new-instance p1, Lc/d/b/a/e/a/r80;

    invoke-direct {p1}, Lc/d/b/a/e/a/r80;-><init>()V

    iget-object p3, p0, Lc/d/b/a/e/a/de1;->d:Lc/d/b/a/e/a/m21;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p3, v0}, Lc/d/b/a/e/a/r80;->g(Lc/d/b/a/e/a/j70;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p3, p0, Lc/d/b/a/e/a/de1;->d:Lc/d/b/a/e/a/m21;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p3, v0}, Lc/d/b/a/e/a/r80;->d(Lc/d/b/a/e/a/zc2;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    .line 14
    new-instance p3, Lc/d/b/a/e/a/s80;

    invoke-direct {p3, p1}, Lc/d/b/a/e/a/s80;-><init>(Lc/d/b/a/e/a/r80;)V

    .line 15
    iput-object p3, p2, Lc/d/b/a/e/a/vu;->a:Lc/d/b/a/e/a/s80;

    .line 16
    new-instance p1, Lc/d/b/a/e/a/v01;

    iget-object p3, p0, Lc/d/b/a/e/a/de1;->f:Lc/d/b/a/e/a/o3;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/v01;-><init>(Lc/d/b/a/e/a/o3;)V

    .line 17
    iput-object p1, p2, Lc/d/b/a/e/a/vu;->c:Lc/d/b/a/e/a/v01;

    .line 18
    invoke-virtual {p2}, Lc/d/b/a/e/a/vu;->e()Lc/d/b/a/e/a/dc0;

    move-result-object p1

    goto/16 :goto_0

    :cond_3
    new-instance p2, Lc/d/b/a/e/a/r80;

    invoke-direct {p2}, Lc/d/b/a/e/a/r80;-><init>()V

    iget-object p3, p0, Lc/d/b/a/e/a/de1;->e:Lc/d/b/a/e/a/bf1;

    if-eqz p3, :cond_4

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    .line 19
    iget-object v1, p2, Lc/d/b/a/e/a/r80;->d:Ljava/util/Set;

    new-instance v3, Lc/d/b/a/e/a/la0;

    invoke-direct {v3, p3, v0}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-interface {v1, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 20
    iget-object p3, p0, Lc/d/b/a/e/a/de1;->e:Lc/d/b/a/e/a/bf1;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, p3, v0}, Lc/d/b/a/e/a/r80;->b(Lc/d/b/a/e/a/e60;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p3, p0, Lc/d/b/a/e/a/de1;->e:Lc/d/b/a/e/a/bf1;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, p3, v0}, Lc/d/b/a/e/a/r80;->c(Lc/d/b/a/e/a/u40;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    :cond_4
    iget-object p3, p0, Lc/d/b/a/e/a/de1;->c:Lc/d/b/a/e/a/ct;

    invoke-virtual {p3}, Lc/d/b/a/e/a/ct;->q()Lc/d/b/a/e/a/vu;

    move-result-object p3

    new-instance v0, Lc/d/b/a/e/a/c40;

    invoke-direct {v0}, Lc/d/b/a/e/a/c40;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/de1;->a:Landroid/content/Context;

    .line 21
    iput-object v1, v0, Lc/d/b/a/e/a/c40;->a:Landroid/content/Context;

    .line 22
    iput-object p1, v0, Lc/d/b/a/e/a/c40;->b:Lc/d/b/a/e/a/mg1;

    .line 23
    new-instance p1, Lc/d/b/a/e/a/d40;

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/d40;-><init>(Lc/d/b/a/e/a/c40;)V

    .line 24
    iput-object p1, p3, Lc/d/b/a/e/a/vu;->b:Lc/d/b/a/e/a/d40;

    .line 25
    iget-object p1, p0, Lc/d/b/a/e/a/de1;->d:Lc/d/b/a/e/a/m21;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, p1, v0}, Lc/d/b/a/e/a/r80;->g(Lc/d/b/a/e/a/j70;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p1, p0, Lc/d/b/a/e/a/de1;->d:Lc/d/b/a/e/a/m21;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, p1, v0}, Lc/d/b/a/e/a/r80;->a(Lc/d/b/a/e/a/r40;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p1, p0, Lc/d/b/a/e/a/de1;->d:Lc/d/b/a/e/a/m21;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, p1, v0}, Lc/d/b/a/e/a/r80;->b(Lc/d/b/a/e/a/e60;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p1, p0, Lc/d/b/a/e/a/de1;->d:Lc/d/b/a/e/a/m21;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, p1, v0}, Lc/d/b/a/e/a/r80;->c(Lc/d/b/a/e/a/u40;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p1, p0, Lc/d/b/a/e/a/de1;->d:Lc/d/b/a/e/a/m21;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, p1, v0}, Lc/d/b/a/e/a/r80;->e(Lc/d/b/a/e/a/tr2;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p1, p0, Lc/d/b/a/e/a/de1;->d:Lc/d/b/a/e/a/m21;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, p1, v0}, Lc/d/b/a/e/a/r80;->d(Lc/d/b/a/e/a/zc2;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p1, p0, Lc/d/b/a/e/a/de1;->d:Lc/d/b/a/e/a/m21;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, p1, v0}, Lc/d/b/a/e/a/r80;->f(Lc/d/b/a/e/a/b70;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/r80;

    iget-object p1, p0, Lc/d/b/a/e/a/de1;->d:Lc/d/b/a/e/a/m21;

    iget-object v0, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    .line 26
    iget-object v1, p2, Lc/d/b/a/e/a/r80;->k:Ljava/util/Set;

    new-instance v3, Lc/d/b/a/e/a/la0;

    invoke-direct {v3, p1, v0}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-interface {v1, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 27
    new-instance p1, Lc/d/b/a/e/a/s80;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/s80;-><init>(Lc/d/b/a/e/a/r80;)V

    .line 28
    iput-object p1, p3, Lc/d/b/a/e/a/vu;->a:Lc/d/b/a/e/a/s80;

    .line 29
    new-instance p1, Lc/d/b/a/e/a/v01;

    iget-object p2, p0, Lc/d/b/a/e/a/de1;->f:Lc/d/b/a/e/a/o3;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/v01;-><init>(Lc/d/b/a/e/a/o3;)V

    .line 30
    iput-object p1, p3, Lc/d/b/a/e/a/vu;->c:Lc/d/b/a/e/a/v01;

    .line 31
    invoke-virtual {p3}, Lc/d/b/a/e/a/vu;->e()Lc/d/b/a/e/a/dc0;

    move-result-object p1

    :goto_0
    invoke-virtual {p1}, Lc/d/b/a/e/a/dc0;->b()Lc/d/b/a/e/a/b20;

    move-result-object p2

    invoke-virtual {p2}, Lc/d/b/a/e/a/b20;->b()Lc/d/b/a/e/a/ct1;

    move-result-object p3

    invoke-virtual {p2, p3}, Lc/d/b/a/e/a/b20;->c(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ct1;

    move-result-object p2

    iput-object p2, p0, Lc/d/b/a/e/a/de1;->h:Lc/d/b/a/e/a/ct1;

    new-instance p3, Lc/d/b/a/e/a/ce1;

    invoke-direct {p3, p0, p4, p1}, Lc/d/b/a/e/a/ce1;-><init>(Lc/d/b/a/e/a/de1;Lc/d/b/a/e/a/c31;Lc/d/b/a/e/a/dc0;)V

    iget-object p1, p0, Lc/d/b/a/e/a/de1;->b:Ljava/util/concurrent/Executor;

    .line 32
    new-instance p4, Lc/d/b/a/e/a/vs1;

    invoke-direct {p4, p2, p3}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    check-cast p2, Lc/d/b/a/e/a/ij1;

    .line 33
    iget-object p2, p2, Lc/d/b/a/e/a/ij1;->d:Lc/d/b/a/e/a/ct1;

    invoke-interface {p2, p4, p1}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return v2
.end method
