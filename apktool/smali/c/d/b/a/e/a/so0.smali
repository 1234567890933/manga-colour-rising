.class public final Lc/d/b/a/e/a/so0;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/p9;


# instance fields
.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:J

.field public final synthetic e:Lc/d/b/a/e/a/dn;

.field public final synthetic f:Lc/d/b/a/e/a/uo0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uo0;Ljava/lang/Object;Ljava/lang/String;JLc/d/b/a/e/a/dn;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/so0;->f:Lc/d/b/a/e/a/uo0;

    iput-object p2, p0, Lc/d/b/a/e/a/so0;->b:Ljava/lang/Object;

    iput-object p3, p0, Lc/d/b/a/e/a/so0;->c:Ljava/lang/String;

    iput-wide p4, p0, Lc/d/b/a/e/a/so0;->d:J

    iput-object p6, p0, Lc/d/b/a/e/a/so0;->e:Lc/d/b/a/e/a/dn;

    const-string p1, "com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback"

    .line 1
    invoke-direct {p0, p1}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 6

    const/4 p4, 0x2

    const/4 v0, 0x1

    if-eq p1, p4, :cond_1

    const/4 p4, 0x3

    if-eq p1, p4, :cond_0

    const/4 v0, 0x0

    goto :goto_1

    .line 1
    :cond_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/so0;->E(Ljava/lang/String;)V

    goto :goto_0

    .line 2
    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/so0;->b:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-object p2, p0, Lc/d/b/a/e/a/so0;->f:Lc/d/b/a/e/a/uo0;

    iget-object p4, p0, Lc/d/b/a/e/a/so0;->c:Ljava/lang/String;

    const-string v1, ""

    .line 3
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {v2}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v2

    iget-wide v4, p0, Lc/d/b/a/e/a/so0;->d:J

    sub-long/2addr v2, v4

    long-to-int v2, v2

    invoke-static {p2, p4, v0, v1, v2}, Lc/d/b/a/e/a/uo0;->c(Lc/d/b/a/e/a/uo0;Ljava/lang/String;ZLjava/lang/String;I)V

    iget-object p2, p0, Lc/d/b/a/e/a/so0;->f:Lc/d/b/a/e/a/uo0;

    .line 5
    iget-object p2, p2, Lc/d/b/a/e/a/uo0;->l:Lc/d/b/a/e/a/gn0;

    .line 6
    iget-object p4, p0, Lc/d/b/a/e/a/so0;->c:Ljava/lang/String;

    invoke-virtual {p2, p4}, Lc/d/b/a/e/a/gn0;->b(Ljava/lang/String;)V

    iget-object p2, p0, Lc/d/b/a/e/a/so0;->f:Lc/d/b/a/e/a/uo0;

    .line 7
    iget-object p2, p2, Lc/d/b/a/e/a/uo0;->o:Lc/d/b/a/e/a/v90;

    .line 8
    iget-object p4, p0, Lc/d/b/a/e/a/so0;->c:Ljava/lang/String;

    .line 9
    new-instance v1, Lc/d/b/a/e/a/r90;

    invoke-direct {v1, p4}, Lc/d/b/a/e/a/r90;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 10
    iget-object p2, p0, Lc/d/b/a/e/a/so0;->e:Lc/d/b/a/e/a/dn;

    sget-object p4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p2, p4}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    :goto_1
    return v0

    :catchall_0
    move-exception p2

    .line 12
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p2
.end method

.method public final E(Ljava/lang/String;)V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/so0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/so0;->f:Lc/d/b/a/e/a/uo0;

    iget-object v2, p0, Lc/d/b/a/e/a/so0;->c:Ljava/lang/String;

    const/4 v3, 0x0

    .line 1
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v4}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v4

    iget-wide v6, p0, Lc/d/b/a/e/a/so0;->d:J

    sub-long/2addr v4, v6

    long-to-int v4, v4

    invoke-static {v1, v2, v3, p1, v4}, Lc/d/b/a/e/a/uo0;->c(Lc/d/b/a/e/a/uo0;Ljava/lang/String;ZLjava/lang/String;I)V

    iget-object p1, p0, Lc/d/b/a/e/a/so0;->f:Lc/d/b/a/e/a/uo0;

    .line 3
    iget-object p1, p1, Lc/d/b/a/e/a/uo0;->l:Lc/d/b/a/e/a/gn0;

    .line 4
    iget-object v1, p0, Lc/d/b/a/e/a/so0;->c:Ljava/lang/String;

    const-string v2, "error"

    invoke-virtual {p1, v1, v2}, Lc/d/b/a/e/a/gn0;->c(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/so0;->f:Lc/d/b/a/e/a/uo0;

    .line 5
    iget-object p1, p1, Lc/d/b/a/e/a/uo0;->o:Lc/d/b/a/e/a/v90;

    .line 6
    iget-object v1, p0, Lc/d/b/a/e/a/so0;->c:Ljava/lang/String;

    const-string v2, "error"

    invoke-virtual {p1, v1, v2}, Lc/d/b/a/e/a/v90;->O(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/so0;->e:Lc/d/b/a/e/a/dn;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p1, v1}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
