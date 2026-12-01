.class public final Lc/d/b/a/e/a/vn1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/b/i/b$a;
.implements Lc/d/b/a/b/i/b$b;


# instance fields
.field public final a:Lc/d/b/a/e/a/ro1;

.field public final b:Lc/d/b/a/e/a/no1;

.field public final c:Ljava/lang/Object;

.field public d:Z

.field public e:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lc/d/b/a/e/a/no1;)V
    .locals 7

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/vn1;->c:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/vn1;->d:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/vn1;->e:Z

    iput-object p3, p0, Lc/d/b/a/e/a/vn1;->b:Lc/d/b/a/e/a/no1;

    new-instance p3, Lc/d/b/a/e/a/ro1;

    const v6, 0xc35000

    move-object v1, p3

    move-object v2, p1

    move-object v3, p2

    move-object v4, p0

    move-object v5, p0

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/ro1;-><init>(Landroid/content/Context;Landroid/os/Looper;Lc/d/b/a/b/i/b$a;Lc/d/b/a/b/i/b$b;I)V

    iput-object p3, p0, Lc/d/b/a/e/a/vn1;->a:Lc/d/b/a/e/a/ro1;

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 0

    return-void
.end method

.method public final b(Lc/d/b/a/b/b;)V
    .locals 0

    return-void
.end method

.method public final c(Landroid/os/Bundle;)V
    .locals 3

    iget-object p1, p0, Lc/d/b/a/e/a/vn1;->c:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/vn1;->e:Z

    if-eqz v0, :cond_0

    monitor-exit p1

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/vn1;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/vn1;->a:Lc/d/b/a/e/a/ro1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ro1;->p()Lc/d/b/a/e/a/wo1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/po1;

    iget-object v2, p0, Lc/d/b/a/e/a/vn1;->b:Lc/d/b/a/e/a/no1;

    invoke-virtual {v2}, Lc/d/b/a/e/a/h32;->E()[B

    move-result-object v2

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/po1;-><init>([B)V

    .line 1
    invoke-virtual {v0}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v2

    invoke-static {v2, v1}, Lc/d/b/a/e/a/vc2;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    const/4 v1, 0x2

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 2
    :catch_0
    :try_start_2
    invoke-virtual {p0}, Lc/d/b/a/e/a/vn1;->d()V

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, Lc/d/b/a/e/a/vn1;->d()V

    throw v0

    :goto_0
    monitor-exit p1

    return-void

    :catchall_1
    move-exception v0

    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/vn1;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/vn1;->a:Lc/d/b/a/e/a/ro1;

    invoke-virtual {v1}, Lc/d/b/a/b/i/b;->i()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/vn1;->a:Lc/d/b/a/e/a/ro1;

    invoke-virtual {v1}, Lc/d/b/a/b/i/b;->j()Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/vn1;->a:Lc/d/b/a/e/a/ro1;

    invoke-virtual {v1}, Lc/d/b/a/b/i/b;->c()V

    :cond_1
    invoke-static {}, Landroid/os/Binder;->flushPendingCommands()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
