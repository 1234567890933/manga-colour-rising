.class public abstract Lc/d/b/a/e/a/r5;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Landroid/os/IInterface;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 2

    const/4 p4, 0x1

    if-eq p1, p4, :cond_5

    const/4 v0, 0x2

    if-eq p1, v0, :cond_3

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/df0;

    .line 1
    monitor-enter p2

    :try_start_0
    iget-object v0, p2, Lc/d/b/a/e/a/df0;->f:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_2

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Landroid/view/View;

    if-nez v0, :cond_1

    const-string v0, "Calling NativeAdViewHolderNonagonDelegate.setClickConfirmingView with wrong wrapped object"

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    :cond_1
    iget-object v0, p2, Lc/d/b/a/e/a/df0;->f:Lc/d/b/a/e/a/fe0;

    check-cast p1, Landroid/view/View;

    .line 2
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->k:Lc/d/b/a/e/a/se0;

    invoke-interface {v1, p1}, Lc/d/b/a/e/a/se0;->j(Landroid/view/View;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 3
    :cond_2
    :goto_0
    monitor-exit p2

    goto :goto_2

    :catchall_1
    move-exception p1

    monitor-exit p2

    throw p1

    .line 4
    :cond_3
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/df0;

    .line 5
    monitor-enter p1

    :try_start_3
    iget-object p2, p1, Lc/d/b/a/e/a/df0;->f:Lc/d/b/a/e/a/fe0;

    if-eqz p2, :cond_4

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/fe0;->k(Lc/d/b/a/e/a/eg0;)V

    const/4 p2, 0x0

    iput-object p2, p1, Lc/d/b/a/e/a/df0;->f:Lc/d/b/a/e/a/fe0;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :cond_4
    monitor-exit p1

    goto :goto_2

    :catchall_2
    move-exception p2

    monitor-exit p1

    throw p2

    .line 6
    :cond_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/df0;

    .line 7
    monitor-enter p2

    :try_start_4
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Lc/d/b/a/e/a/fe0;

    if-nez v0, :cond_6

    const-string p1, "Not an instance of InternalNativeAd. This is most likely a transient error"

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :goto_1
    monitor-exit p2

    goto :goto_2

    :cond_6
    :try_start_5
    iget-object v0, p2, Lc/d/b/a/e/a/df0;->f:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_7

    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/fe0;->k(Lc/d/b/a/e/a/eg0;)V

    :cond_7
    check-cast p1, Lc/d/b/a/e/a/fe0;

    .line 8
    iget-object v0, p1, Lc/d/b/a/e/a/fe0;->m:Lc/d/b/a/e/a/pe0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/pe0;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 9
    iput-object p1, p2, Lc/d/b/a/e/a/df0;->f:Lc/d/b/a/e/a/fe0;

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/fe0;->j(Lc/d/b/a/e/a/eg0;)V

    iget-object p1, p2, Lc/d/b/a/e/a/df0;->f:Lc/d/b/a/e/a/fe0;

    invoke-virtual {p2}, Lc/d/b/a/e/a/df0;->T1()Landroid/view/View;

    move-result-object v0

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/fe0;->d(Landroid/view/View;)V

    goto :goto_1

    :cond_8
    const-string p1, "Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_1

    .line 10
    :goto_2
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    return p4

    :catchall_3
    move-exception p1

    .line 11
    monitor-exit p2

    throw p1
.end method
