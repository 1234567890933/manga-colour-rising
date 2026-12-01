.class public final Lc/d/b/a/e/a/co2;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Lc/d/b/a/e/a/yc2;

.field public b:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lc/d/b/a/e/a/w2;->a(Landroid/content/Context;)V

    sget-object v0, Lc/d/b/a/e/a/w2;->I2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    :try_start_0
    const-string v0, "com.google.android.gms.ads.clearcut.DynamiteClearcutLogger"

    sget-object v1, Lc/d/b/a/e/a/bo2;->a:Lc/d/b/a/e/a/qm;

    invoke-static {p1, v0, v1}, Lb/v/c;->n0(Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/qm;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/yc2;

    iput-object v0, p0, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    .line 3
    new-instance v0, Lc/d/b/a/c/b;

    invoke-direct {v0, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    .line 5
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    const-string p1, "GMA_SDK"

    .line 6
    invoke-interface {v0, v1, p1}, Lc/d/b/a/e/a/yc2;->B1(Lc/d/b/a/c/a;Ljava/lang/String;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/d/b/a/e/a/co2;->b:Z
    :try_end_0
    .catch Lc/d/b/a/e/a/rm; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    const-string p1, "Cannot dynamite load clearcut"

    invoke-static {p1}, Lb/v/c;->h1(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lc/d/b/a/e/a/w2;->a(Landroid/content/Context;)V

    :try_start_0
    const-string p3, "com.google.android.gms.ads.clearcut.DynamiteClearcutLogger"

    sget-object v0, Lc/d/b/a/e/a/ao2;->a:Lc/d/b/a/e/a/qm;

    invoke-static {p1, p3, v0}, Lb/v/c;->n0(Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/qm;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lc/d/b/a/e/a/yc2;

    iput-object p3, p0, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    .line 7
    new-instance p3, Lc/d/b/a/c/b;

    invoke-direct {p3, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 8
    iget-object p3, p0, Lc/d/b/a/e/a/co2;->a:Lc/d/b/a/e/a/yc2;

    .line 9
    new-instance v0, Lc/d/b/a/c/b;

    invoke-direct {v0, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    const/4 p1, 0x0

    .line 10
    invoke-interface {p3, v0, p2, p1}, Lc/d/b/a/e/a/yc2;->s1(Lc/d/b/a/c/a;Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/d/b/a/e/a/co2;->b:Z
    :try_end_0
    .catch Lc/d/b/a/e/a/rm; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    const-string p1, "Cannot dynamite load clearcut"

    invoke-static {p1}, Lb/v/c;->h1(Ljava/lang/String;)V

    return-void
.end method
