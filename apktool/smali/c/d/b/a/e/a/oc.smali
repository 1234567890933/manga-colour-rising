.class public final synthetic Lc/d/b/a/e/a/oc;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/qc;Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/oc;->b:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/oc;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/oc;->b:Landroid/content/Context;

    iget-object v1, p0, Lc/d/b/a/e/a/oc;->c:Ljava/lang/String;

    invoke-static {v0}, Lc/d/b/a/e/a/w2;->a(Landroid/content/Context;)V

    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    sget-object v3, Lc/d/b/a/e/a/w2;->Z:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v5, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const-string v5, "measurementEnabled"

    invoke-virtual {v2, v5, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    sget-object v3, Lc/d/b/a/e/a/w2;->g0:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v4, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v4, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_0

    const-string v3, "ad_storage"

    const-string v4, "denied"

    invoke-virtual {v2, v3, v4}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "analytics_storage"

    invoke-virtual {v2, v3, v4}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    const-string v3, "FA-Ads"

    const-string v4, "am"

    .line 5
    invoke-static {v0, v3, v4, v1, v2}, Lc/d/b/a/e/d/g;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Lc/d/b/a/e/d/g;

    move-result-object v1

    .line 6
    iget-object v1, v1, Lc/d/b/a/e/d/g;->d:Lc/d/b/a/f/a/a;

    :try_start_0
    const-string v2, "com.google.android.gms.ads.measurement.DynamiteMeasurementManager"

    .line 7
    sget-object v3, Lc/d/b/a/e/a/pc;->a:Lc/d/b/a/e/a/qm;

    invoke-static {v0, v2, v3}, Lb/v/c;->n0(Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/qm;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/bt;

    .line 8
    new-instance v3, Lc/d/b/a/c/b;

    invoke-direct {v3, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 9
    new-instance v0, Lc/d/b/a/e/a/nc;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/nc;-><init>(Lc/d/b/a/f/a/a;)V

    invoke-interface {v2, v3, v0}, Lc/d/b/a/e/a/bt;->J0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ys;)V
    :try_end_0
    .catch Lc/d/b/a/e/a/rm; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_0

    :catch_2
    move-exception v0

    :goto_0
    const-string v1, "#007 Could not call remote method."

    invoke-static {v1, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
