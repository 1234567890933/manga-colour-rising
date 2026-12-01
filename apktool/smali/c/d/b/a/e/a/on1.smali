.class public final synthetic Lc/d/b/a/e/a/on1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/v40;

.field public final b:I


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/v40;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/on1;->a:Lc/d/b/a/e/a/v40;

    iput p2, p0, Lc/d/b/a/e/a/on1;->b:I

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/g/f;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/on1;->a:Lc/d/b/a/e/a/v40;

    iget v1, p0, Lc/d/b/a/e/a/on1;->b:I

    invoke-virtual {p1}, Lc/d/b/a/g/f;->c()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {p1}, Lc/d/b/a/g/f;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/co2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/y90;

    invoke-virtual {v0}, Lc/d/b/a/e/a/h32;->E()[B

    move-result-object v0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x0

    .line 2
    :try_start_0
    iget-boolean v3, p1, Lc/d/b/a/e/a/co2;->b:Z

    if-eqz v3, :cond_0

    iget-object v3, p1, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    invoke-interface {v3, v0}, Lc/d/b/a/e/a/yc2;->o1([B)V

    iget-object v0, p1, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    invoke-interface {v0, v2}, Lc/d/b/a/e/a/yc2;->M0(I)V

    iget-object v0, p1, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/yc2;->F1(I)V

    iget-object v0, p1, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/yc2;->z0([I)V

    iget-object p1, p1, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    invoke-interface {p1}, Lc/d/b/a/e/a/yc2;->d()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    move-exception p1

    :try_start_1
    const-string v0, "Clearcut log failed"

    invoke-static {v0, p1}, Lb/v/c;->k1(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 3
    :cond_0
    :goto_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_2

    .line 4
    :goto_1
    throw p1

    .line 5
    :cond_1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :goto_2
    return-object p1
.end method
