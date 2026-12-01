.class public Lc/d/b/a/b/g;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation runtime Ljavax/annotation/CheckReturnValue;
.end annotation


# static fields
.field public static c:Lc/d/b/a/b/g;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# instance fields
.field public final a:Landroid/content/Context;

.field public volatile b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/b/g;->a:Landroid/content/Context;

    return-void
.end method

.method public static a(Landroid/content/Context;)Lc/d/b/a/b/g;
    .locals 4
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    const-string v0, "null reference"

    .line 1
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    const-class v0, Lc/d/b/a/b/g;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lc/d/b/a/b/g;->c:Lc/d/b/a/b/g;

    if-nez v1, :cond_1

    .line 3
    sget-object v1, Lc/d/b/a/b/x;->a:Lc/d/b/a/b/v;

    const-class v1, Lc/d/b/a/b/x;

    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    sget-object v2, Lc/d/b/a/b/x;->e:Landroid/content/Context;

    if-nez v2, :cond_0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    sput-object v2, Lc/d/b/a/b/x;->e:Landroid/content/Context;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_0
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_3

    :cond_0
    :try_start_3
    const-string v2, "GoogleCertificates"

    const-string v3, "GoogleCertificates has been initialized already"

    invoke-static {v2, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_0

    .line 4
    :goto_1
    :try_start_4
    new-instance v1, Lc/d/b/a/b/g;

    invoke-direct {v1, p0}, Lc/d/b/a/b/g;-><init>(Landroid/content/Context;)V

    sput-object v1, Lc/d/b/a/b/g;->c:Lc/d/b/a/b/g;

    goto :goto_2

    :catchall_1
    move-exception p0

    .line 5
    monitor-exit v1

    throw p0

    .line 6
    :cond_1
    :goto_2
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    sget-object p0, Lc/d/b/a/b/g;->c:Lc/d/b/a/b/g;

    return-object p0

    :goto_3
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p0
.end method

.method public static final varargs c(Landroid/content/pm/PackageInfo;[Lc/d/b/a/b/t;)Lc/d/b/a/b/t;
    .locals 3
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    iget-object v0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    array-length v0, v0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    const-string p0, "GoogleSignatureVerifier"

    const-string p1, "Package has more than one signature."

    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    return-object v1

    :cond_1
    new-instance v0, Lc/d/b/a/b/u;

    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    const/4 v2, 0x0

    aget-object p0, p0, v2

    invoke-virtual {p0}, Landroid/content/pm/Signature;->toByteArray()[B

    move-result-object p0

    invoke-direct {v0, p0}, Lc/d/b/a/b/u;-><init>([B)V

    :goto_0
    array-length p0, p1

    if-ge v2, p0, :cond_3

    aget-object p0, p1, v2

    invoke-virtual {p0, v0}, Lc/d/b/a/b/t;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    aget-object p0, p1, v2

    return-object p0

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    return-object v1
.end method

.method public static final d(Landroid/content/pm/PackageInfo;Z)Z
    .locals 3
    .param p0    # Landroid/content/pm/PackageInfo;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    const/4 v0, 0x0

    if-eqz p0, :cond_1

    iget-object v1, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    if-eqz v1, :cond_1

    const/4 v1, 0x1

    if-eqz p1, :cond_0

    sget-object p1, Lc/d/b/a/b/w;->a:[Lc/d/b/a/b/t;

    invoke-static {p0, p1}, Lc/d/b/a/b/g;->c(Landroid/content/pm/PackageInfo;[Lc/d/b/a/b/t;)Lc/d/b/a/b/t;

    move-result-object p0

    goto :goto_0

    :cond_0
    new-array p1, v1, [Lc/d/b/a/b/t;

    sget-object v2, Lc/d/b/a/b/w;->a:[Lc/d/b/a/b/t;

    aget-object v2, v2, v0

    aput-object v2, p1, v0

    invoke-static {p0, p1}, Lc/d/b/a/b/g;->c(Landroid/content/pm/PackageInfo;[Lc/d/b/a/b/t;)Lc/d/b/a/b/t;

    move-result-object p0

    :goto_0
    if-eqz p0, :cond_1

    return v1

    :cond_1
    return v0
.end method


# virtual methods
.method public b(I)Z
    .locals 19

    move-object/from16 v1, p0

    iget-object v0, v1, Lc/d/b/a/b/g;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    move/from16 v2, p1

    invoke-virtual {v0, v2}, Landroid/content/pm/PackageManager;->getPackagesForUid(I)[Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_10

    array-length v3, v2

    if-nez v3, :cond_0

    goto/16 :goto_c

    :cond_0
    const/4 v0, 0x0

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    const-string v6, "null reference"

    if-ge v5, v3, :cond_f

    aget-object v13, v2, v5

    const-string v14, "Failed to get Google certificates from remote"

    const-string v15, "GoogleCertificates"

    .line 1
    sget-object v16, Lc/d/b/a/b/f0;->d:Lc/d/b/a/b/f0;

    const-string v7, "null pkg"

    if-nez v13, :cond_1

    invoke-static {v7}, Lc/d/b/a/b/f0;->b(Ljava/lang/String;)Lc/d/b/a/b/f0;

    move-result-object v0

    goto/16 :goto_b

    :cond_1
    iget-object v0, v1, Lc/d/b/a/b/g;->b:Ljava/lang/String;

    invoke-virtual {v13, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    .line 2
    sget-object v0, Lc/d/b/a/b/x;->a:Lc/d/b/a/b/v;

    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskReads()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v8

    :try_start_0
    invoke-static {}, Lc/d/b/a/b/x;->a()V

    sget-object v0, Lc/d/b/a/b/x;->c:Lc/d/b/a/b/i/q;

    invoke-interface {v0}, Lc/d/b/a/b/i/q;->g()Z

    move-result v0
    :try_end_0
    .catch Lcom/google/android/gms/dynamite/DynamiteModule$a; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v8}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    goto :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_a

    :catch_0
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v0

    :goto_1
    :try_start_1
    invoke-static {v15, v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {v8}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    move v0, v4

    :goto_2
    if-eqz v0, :cond_6

    .line 3
    iget-object v0, v1, Lc/d/b/a/b/g;->a:Landroid/content/Context;

    invoke-static {v0}, Lc/d/b/a/b/f;->b(Landroid/content/Context;)Z

    move-result v9

    .line 4
    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskReads()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v17

    :try_start_2
    sget-object v0, Lc/d/b/a/b/x;->e:Landroid/content/Context;

    .line 5
    invoke-static {v0, v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 6
    :try_start_3
    invoke-static {}, Lc/d/b/a/b/x;->a()V
    :try_end_3
    .catch Lcom/google/android/gms/dynamite/DynamiteModule$a; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    new-instance v0, Lc/d/b/a/b/y;

    const/4 v10, 0x0

    sget-object v6, Lc/d/b/a/b/x;->e:Landroid/content/Context;

    .line 7
    new-instance v11, Lc/d/b/a/c/b;

    invoke-direct {v11, v6}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    const/4 v12, 0x0

    move-object v7, v0

    move-object v8, v13

    .line 8
    invoke-direct/range {v7 .. v12}, Lc/d/b/a/b/y;-><init>(Ljava/lang/String;ZZLandroid/os/IBinder;Z)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    sget-object v6, Lc/d/b/a/b/x;->c:Lc/d/b/a/b/i/q;

    invoke-interface {v6, v0}, Lc/d/b/a/b/i/q;->c3(Lc/d/b/a/b/y;)Lc/d/b/a/b/a0;

    move-result-object v0
    :try_end_5
    .catch Landroid/os/RemoteException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 9
    :try_start_6
    iget-boolean v6, v0, Lc/d/b/a/b/a0;->b:Z

    if-eqz v6, :cond_2

    goto :goto_4

    .line 10
    :cond_2
    iget-object v6, v0, Lc/d/b/a/b/a0;->c:Ljava/lang/String;

    const-string v7, "error checking package certificate"

    if-nez v6, :cond_3

    move-object v6, v7

    .line 11
    :cond_3
    iget v0, v0, Lc/d/b/a/b/a0;->d:I

    invoke-static {v0}, Lb/v/c;->B0(I)I

    move-result v0

    const/4 v7, 0x4

    if-ne v0, v7, :cond_4

    .line 12
    new-instance v0, Landroid/content/pm/PackageManager$NameNotFoundException;

    invoke-direct {v0}, Landroid/content/pm/PackageManager$NameNotFoundException;-><init>()V

    goto :goto_3

    :cond_4
    invoke-static {v6}, Lc/d/b/a/b/f0;->b(Ljava/lang/String;)Lc/d/b/a/b/f0;

    move-result-object v16

    goto :goto_4

    :catch_2
    move-exception v0

    invoke-static {v15, v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const-string v6, "module call"

    goto :goto_3

    :catch_3
    move-exception v0

    move-object v6, v0

    invoke-static {v15, v14, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const-string v0, "module init: "

    invoke-virtual {v6}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v8

    if-eqz v8, :cond_5

    invoke-virtual {v0, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v18, v6

    move-object v6, v0

    move-object/from16 v0, v18

    goto :goto_3

    :cond_5
    new-instance v7, Ljava/lang/String;

    invoke-direct {v7, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object v0, v6

    move-object v6, v7

    :goto_3
    invoke-static {v6, v0}, Lc/d/b/a/b/f0;->c(Ljava/lang/String;Ljava/lang/Throwable;)Lc/d/b/a/b/f0;

    move-result-object v16
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :goto_4
    invoke-static/range {v17 .. v17}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    goto :goto_5

    :catchall_1
    move-exception v0

    invoke-static/range {v17 .. v17}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    throw v0

    .line 13
    :cond_6
    :try_start_7
    iget-object v0, v1, Lc/d/b/a/b/g;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const/16 v6, 0x40

    invoke-virtual {v0, v13, v6}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0
    :try_end_7
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_7 .. :try_end_7} :catch_4

    iget-object v6, v1, Lc/d/b/a/b/g;->a:Landroid/content/Context;

    invoke-static {v6}, Lc/d/b/a/b/f;->b(Landroid/content/Context;)Z

    move-result v6

    if-nez v0, :cond_7

    invoke-static {v7}, Lc/d/b/a/b/f0;->b(Ljava/lang/String;)Lc/d/b/a/b/f0;

    move-result-object v16

    :goto_5
    move-object/from16 v6, v16

    goto :goto_8

    :cond_7
    iget-object v7, v0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    if-eqz v7, :cond_9

    array-length v7, v7

    const/4 v8, 0x1

    if-eq v7, v8, :cond_8

    goto :goto_6

    :cond_8
    new-instance v7, Lc/d/b/a/b/u;

    iget-object v9, v0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    aget-object v9, v9, v4

    invoke-virtual {v9}, Landroid/content/pm/Signature;->toByteArray()[B

    move-result-object v9

    invoke-direct {v7, v9}, Lc/d/b/a/b/u;-><init>([B)V

    iget-object v9, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 14
    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskReads()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v10

    :try_start_8
    invoke-static {v9, v7, v6, v4}, Lc/d/b/a/b/x;->b(Ljava/lang/String;Lc/d/b/a/b/t;ZZ)Lc/d/b/a/b/f0;

    move-result-object v6
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    invoke-static {v10}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 15
    iget-boolean v10, v6, Lc/d/b/a/b/f0;->a:Z

    if-eqz v10, :cond_a

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    if-eqz v0, :cond_a

    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_a

    .line 16
    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskReads()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v10

    :try_start_9
    invoke-static {v9, v7, v4, v8}, Lc/d/b/a/b/x;->b(Ljava/lang/String;Lc/d/b/a/b/t;ZZ)Lc/d/b/a/b/f0;

    move-result-object v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    invoke-static {v10}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 17
    iget-boolean v0, v0, Lc/d/b/a/b/f0;->a:Z

    if-eqz v0, :cond_a

    const-string v0, "debuggable release cert app rejected"

    goto :goto_7

    :catchall_2
    move-exception v0

    move-object v2, v0

    .line 18
    invoke-static {v10}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    throw v2

    :catchall_3
    move-exception v0

    move-object v2, v0

    invoke-static {v10}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    throw v2

    :cond_9
    :goto_6
    const-string v0, "single cert required"

    .line 19
    :goto_7
    invoke-static {v0}, Lc/d/b/a/b/f0;->b(Ljava/lang/String;)Lc/d/b/a/b/f0;

    move-result-object v16

    goto :goto_5

    :cond_a
    :goto_8
    iget-boolean v0, v6, Lc/d/b/a/b/f0;->a:Z

    if-eqz v0, :cond_b

    iput-object v13, v1, Lc/d/b/a/b/g;->b:Ljava/lang/String;

    :cond_b
    move-object v0, v6

    goto :goto_b

    :catch_4
    move-exception v0

    const-string v6, "no pkg "

    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v7

    if-eqz v7, :cond_c

    invoke-virtual {v6, v13}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    goto :goto_9

    :cond_c
    new-instance v7, Ljava/lang/String;

    invoke-direct {v7, v6}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object v6, v7

    :goto_9
    invoke-static {v6, v0}, Lc/d/b/a/b/f0;->c(Ljava/lang/String;Ljava/lang/Throwable;)Lc/d/b/a/b/f0;

    move-result-object v0

    goto :goto_b

    .line 20
    :goto_a
    invoke-static {v8}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    throw v0

    :cond_d
    move-object/from16 v0, v16

    .line 21
    :goto_b
    iget-boolean v6, v0, Lc/d/b/a/b/f0;->a:Z

    if-eqz v6, :cond_e

    goto :goto_d

    :cond_e
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_0

    .line 22
    :cond_f
    invoke-static {v0, v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto :goto_d

    :cond_10
    :goto_c
    const-string v0, "no pkgs"

    .line 23
    invoke-static {v0}, Lc/d/b/a/b/f0;->b(Ljava/lang/String;)Lc/d/b/a/b/f0;

    move-result-object v0

    .line 24
    :goto_d
    iget-boolean v2, v0, Lc/d/b/a/b/f0;->a:Z

    if-nez v2, :cond_12

    const/4 v2, 0x3

    const-string v3, "GoogleCertificatesRslt"

    invoke-static {v3, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v2

    if-eqz v2, :cond_12

    iget-object v2, v0, Lc/d/b/a/b/f0;->c:Ljava/lang/Throwable;

    if-eqz v2, :cond_11

    invoke-virtual {v0}, Lc/d/b/a/b/f0;->a()Ljava/lang/String;

    move-result-object v2

    iget-object v4, v0, Lc/d/b/a/b/f0;->c:Ljava/lang/Throwable;

    invoke-static {v3, v2, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_e

    :cond_11
    invoke-virtual {v0}, Lc/d/b/a/b/f0;->a()Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    :cond_12
    :goto_e
    iget-boolean v0, v0, Lc/d/b/a/b/f0;->a:Z

    return v0
.end method
