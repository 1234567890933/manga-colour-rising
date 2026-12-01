.class public final Lc/d/b/a/e/a/qs2;
.super Lc/d/b/a/e/a/bt2;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bt2<",
        "Lc/d/b/a/e/a/og;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Landroid/app/Activity;

.field public final synthetic c:Lc/d/b/a/e/a/at2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/at2;Landroid/app/Activity;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/qs2;->c:Lc/d/b/a/e/a/at2;

    iput-object p2, p0, Lc/d/b/a/e/a/qs2;->b:Landroid/app/Activity;

    invoke-direct {p0}, Lc/d/b/a/e/a/bt2;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/qs2;->b:Landroid/app/Activity;

    const-string v1, "ad_overlay"

    invoke-static {v0, v1}, Lc/d/b/a/e/a/at2;->b(Landroid/content/Context;Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public final b()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/qs2;->c:Lc/d/b/a/e/a/at2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/at2;->d:Lc/d/b/a/e/a/lg;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/qs2;->b:Landroid/app/Activity;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "Could not create remote AdOverlay."

    const/4 v3, 0x0

    .line 4
    :try_start_0
    new-instance v4, Lc/d/b/a/c/b;

    invoke-direct {v4, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 5
    invoke-virtual {v0, v1}, Lc/d/b/a/c/c;->b(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/pg;

    .line 6
    invoke-virtual {v0}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v1

    invoke-static {v1, v4}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/4 v4, 0x1

    invoke-virtual {v0, v4, v1}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v1

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    if-nez v1, :cond_0

    goto :goto_2

    :cond_0
    const-string v0, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay"

    .line 7
    invoke-interface {v1, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v4, v0, Lc/d/b/a/e/a/og;

    if-eqz v4, :cond_1

    check-cast v0, Lc/d/b/a/e/a/og;

    :goto_0
    move-object v3, v0

    goto :goto_2

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/mg;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/mg;-><init>(Landroid/os/IBinder;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lc/d/b/a/c/c$a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v0

    :goto_1
    invoke-static {v2, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    return-object v3
.end method

.method public final c(Lc/d/b/a/e/a/b0;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/qs2;->b:Landroid/app/Activity;

    .line 1
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    invoke-interface {p1, v1}, Lc/d/b/a/e/a/b0;->M(Lc/d/b/a/c/a;)Lc/d/b/a/e/a/og;

    move-result-object p1

    return-object p1
.end method
