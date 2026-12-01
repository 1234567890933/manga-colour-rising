.class public final Lc/d/b/a/e/a/sy;
.super Lc/d/b/a/e/a/tm2;
.source ""


# instance fields
.field public final b:Lc/d/b/a/e/a/ry;

.field public final c:Lc/d/b/a/e/a/t;

.field public final d:Lc/d/b/a/e/a/yb1;

.field public e:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ry;Lc/d/b/a/e/a/t;Lc/d/b/a/e/a/yb1;)V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/tm2;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/sy;->e:Z

    iput-object p1, p0, Lc/d/b/a/e/a/sy;->b:Lc/d/b/a/e/a/ry;

    iput-object p2, p0, Lc/d/b/a/e/a/sy;->c:Lc/d/b/a/e/a/t;

    iput-object p3, p0, Lc/d/b/a/e/a/sy;->d:Lc/d/b/a/e/a/yb1;

    return-void
.end method


# virtual methods
.method public final F0(Z)V
    .locals 0

    iput-boolean p1, p0, Lc/d/b/a/e/a/sy;->e:Z

    return-void
.end method

.method public final L2(Lc/d/b/a/e/a/ym2;)V
    .locals 0

    return-void
.end method

.method public final S0(Lc/d/b/a/e/a/v0;)V
    .locals 1

    const-string v0, "setOnPaidEventListener must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/sy;->d:Lc/d/b/a/e/a/yb1;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yb1;->h:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final c()Lc/d/b/a/e/a/t;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/sy;->c:Lc/d/b/a/e/a/t;

    return-object v0
.end method

.method public final g()Lc/d/b/a/e/a/x0;
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/w2;->i4:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/sy;->b:Lc/d/b/a/e/a/ry;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    return-object v0
.end method

.method public final x1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/an2;)V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/sy;->d:Lc/d/b/a/e/a/yb1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yb1;->e:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/sy;->b:Lc/d/b/a/e/a/ry;

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/Activity;

    iget-boolean v1, p0, Lc/d/b/a/e/a/sy;->e:Z

    invoke-virtual {v0, p1, p2, v1}, Lc/d/b/a/e/a/ry;->c(Landroid/app/Activity;Lc/d/b/a/e/a/an2;Z)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string p2, "#007 Could not call remote method."

    invoke-static {p2, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
