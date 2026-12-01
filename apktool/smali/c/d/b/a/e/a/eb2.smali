.class public final Lc/d/b/a/e/a/eb2;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final r:Ljava/lang/String; = "eb2"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:Ljava/util/concurrent/ExecutorService;

.field public c:Ldalvik/system/DexClassLoader;

.field public d:Lc/d/b/a/e/a/ja2;

.field public e:[B

.field public volatile f:Lc/d/b/a/a/u/a;

.field public volatile g:Z

.field public h:Ljava/util/concurrent/Future;

.field public final i:Z

.field public volatile j:Lc/d/b/a/e/a/w01;

.field public k:Ljava/util/concurrent/Future;

.field public l:Lc/d/b/a/e/a/d72;

.field public m:Z

.field public n:Z

.field public final o:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lc/d/b/a/e/a/kc2;",
            ">;"
        }
    .end annotation
.end field

.field public p:Z

.field public q:Lc/d/b/a/e/a/wa2;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/eb2;->f:Lc/d/b/a/a/u/a;

    const/4 v1, 0x0

    iput-boolean v1, p0, Lc/d/b/a/e/a/eb2;->g:Z

    iput-object v0, p0, Lc/d/b/a/e/a/eb2;->h:Ljava/util/concurrent/Future;

    iput-object v0, p0, Lc/d/b/a/e/a/eb2;->j:Lc/d/b/a/e/a/w01;

    iput-object v0, p0, Lc/d/b/a/e/a/eb2;->k:Ljava/util/concurrent/Future;

    iput-boolean v1, p0, Lc/d/b/a/e/a/eb2;->m:Z

    iput-boolean v1, p0, Lc/d/b/a/e/a/eb2;->n:Z

    iput-boolean v1, p0, Lc/d/b/a/e/a/eb2;->p:Z

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    iput-boolean v1, p0, Lc/d/b/a/e/a/eb2;->i:Z

    if-eqz v0, :cond_1

    move-object p1, v0

    :cond_1
    iput-object p1, p0, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/eb2;->o:Ljava/util/Map;

    iget-object v0, p0, Lc/d/b/a/e/a/eb2;->q:Lc/d/b/a/e/a/wa2;

    if-eqz v0, :cond_2

    return-void

    :cond_2
    new-instance v0, Lc/d/b/a/e/a/wa2;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/wa2;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lc/d/b/a/e/a/eb2;->q:Lc/d/b/a/e/a/wa2;

    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Lc/d/b/a/e/a/eb2;
    .locals 9

    const-string p1, "%s/%s.dex"

    const-string p2, "1610724645094"

    new-instance v0, Lc/d/b/a/e/a/eb2;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/eb2;-><init>(Landroid/content/Context;)V

    :try_start_0
    new-instance p0, Lc/d/b/a/e/a/za2;

    invoke-direct {p0}, Lc/d/b/a/e/a/za2;-><init>()V

    invoke-static {p0}, Ljava/util/concurrent/Executors;->newCachedThreadPool(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object p0

    iput-object p0, v0, Lc/d/b/a/e/a/eb2;->b:Ljava/util/concurrent/ExecutorService;

    iput-boolean p3, v0, Lc/d/b/a/e/a/eb2;->g:Z

    if-eqz p3, :cond_0

    iget-object p0, v0, Lc/d/b/a/e/a/eb2;->b:Ljava/util/concurrent/ExecutorService;

    new-instance p3, Lc/d/b/a/e/a/bb2;

    invoke-direct {p3, v0}, Lc/d/b/a/e/a/bb2;-><init>(Lc/d/b/a/e/a/eb2;)V

    invoke-interface {p0, p3}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object p0

    iput-object p0, v0, Lc/d/b/a/e/a/eb2;->h:Ljava/util/concurrent/Future;

    :cond_0
    iget-object p0, v0, Lc/d/b/a/e/a/eb2;->b:Ljava/util/concurrent/ExecutorService;

    new-instance p3, Lc/d/b/a/e/a/db2;

    invoke-direct {p3, v0}, Lc/d/b/a/e/a/db2;-><init>(Lc/d/b/a/e/a/eb2;)V

    invoke-interface {p0, p3}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Lc/d/b/a/e/a/ua2; {:try_start_0 .. :try_end_0} :catch_6

    const/4 p0, 0x0

    const/4 p3, 0x1

    .line 1
    :try_start_1
    sget-object v1, Lc/d/b/a/b/d;->b:Lc/d/b/a/b/d;

    .line 2
    iget-object v2, v0, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    invoke-virtual {v1, v2}, Lc/d/b/a/b/d;->a(Landroid/content/Context;)I

    move-result v2

    if-lez v2, :cond_1

    move v2, p3

    goto :goto_0

    :cond_1
    move v2, p0

    :goto_0
    iput-boolean v2, v0, Lc/d/b/a/e/a/eb2;->m:Z

    iget-object v2, v0, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    .line 3
    sget v3, Lc/d/b/a/b/d;->a:I

    invoke-virtual {v1, v2, v3}, Lc/d/b/a/b/d;->b(Landroid/content/Context;I)I

    move-result v1

    if-nez v1, :cond_2

    move v1, p3

    goto :goto_1

    :cond_2
    move v1, p0

    .line 4
    :goto_1
    iput-boolean v1, v0, Lc/d/b/a/e/a/eb2;->n:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 5
    :catchall_0
    :try_start_2
    iget-boolean v1, v0, Lc/d/b/a/e/a/eb2;->n:Z

    if-eqz v1, :cond_3

    iget-object v1, v0, Lc/d/b/a/e/a/eb2;->b:Ljava/util/concurrent/ExecutorService;

    new-instance v2, Lc/d/b/a/e/a/cb2;

    invoke-direct {v2, v0, p0}, Lc/d/b/a/e/a/cb2;-><init>(Lc/d/b/a/e/a/eb2;I)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object v1

    iput-object v1, v0, Lc/d/b/a/e/a/eb2;->k:Ljava/util/concurrent/Future;

    .line 6
    :cond_3
    sget v1, Lc/d/b/a/e/a/gb2;->a:I

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    if-ne v1, v2, :cond_4

    move v1, p3

    goto :goto_2

    :cond_4
    move v1, p0

    :goto_2
    if-eqz v1, :cond_6

    .line 7
    sget-object v1, Lc/d/b/a/e/a/w2;->y1:Lc/d/b/a/e/a/o2;

    .line 8
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 9
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_3

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Task Context initialization must not be called from the UI thread."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6
    :goto_3
    new-instance v1, Lc/d/b/a/e/a/ja2;

    invoke-direct {v1}, Lc/d/b/a/e/a/ja2;-><init>()V

    iput-object v1, v0, Lc/d/b/a/e/a/eb2;->d:Lc/d/b/a/e/a/ja2;
    :try_end_2
    .catch Lc/d/b/a/e/a/ua2; {:try_start_2 .. :try_end_2} :catch_6

    :try_start_3
    const-string v1, "pPUxBYyr76piI8i0eva67UkfRUCvzuFdlUmAk6Mi2Tw="
    :try_end_3
    .catch Lc/d/b/a/e/a/ia2; {:try_start_3 .. :try_end_3} :catch_5
    .catch Lc/d/b/a/e/a/ua2; {:try_start_3 .. :try_end_3} :catch_6

    :try_start_4
    invoke-static {v1, p0}, Lc/d/b/a/e/a/wh1;->B0(Ljava/lang/String;Z)[B

    move-result-object v1

    array-length v2, v1

    const/16 v3, 0x20

    if-ne v2, v3, :cond_b

    const/4 v2, 0x4

    const/16 v3, 0x10

    invoke-static {v1, v2, v3}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    move-result-object v1

    new-array v2, v3, [B

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    move v1, p0

    :goto_4
    if-ge v1, v3, :cond_7

    aget-byte v4, v2, v1

    xor-int/lit8 v4, v4, 0x44

    int-to-byte v4, v4

    aput-byte v4, v2, v1
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_4
    .catch Lc/d/b/a/e/a/ia2; {:try_start_4 .. :try_end_4} :catch_5
    .catch Lc/d/b/a/e/a/ua2; {:try_start_4 .. :try_end_4} :catch_6

    add-int/lit8 v1, v1, 0x1

    goto :goto_4

    :cond_7
    :try_start_5
    iput-object v2, v0, Lc/d/b/a/e/a/eb2;->e:[B
    :try_end_5
    .catch Lc/d/b/a/e/a/ia2; {:try_start_5 .. :try_end_5} :catch_5
    .catch Lc/d/b/a/e/a/ua2; {:try_start_5 .. :try_end_5} :catch_6

    :try_start_6
    iget-object v1, v0, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v1

    if-nez v1, :cond_9

    iget-object v1, v0, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    const-string v2, "dex"

    invoke-virtual {v1, v2, p0}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    move-result-object v1

    if-eqz v1, :cond_8

    goto :goto_5

    :cond_8
    new-instance p0, Lc/d/b/a/e/a/ua2;

    invoke-direct {p0}, Lc/d/b/a/e/a/ua2;-><init>()V

    throw p0

    :cond_9
    :goto_5
    const-string v2, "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"

    new-instance v3, Ljava/io/File;

    const/4 v4, 0x2

    new-array v5, v4, [Ljava/lang/Object;

    aput-object v1, v5, p0

    aput-object p2, v5, p3

    const-string v6, "%s/%s.jar"

    invoke-static {v6, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    move-result v5

    if-nez v5, :cond_a

    iget-object v5, v0, Lc/d/b/a/e/a/eb2;->d:Lc/d/b/a/e/a/ja2;

    iget-object v6, v0, Lc/d/b/a/e/a/eb2;->e:[B

    invoke-virtual {v5, v6, v2}, Lc/d/b/a/e/a/ja2;->b([BLjava/lang/String;)[B

    move-result-object v2

    invoke-virtual {v3}, Ljava/io/File;->createNewFile()Z

    new-instance v5, Ljava/io/FileOutputStream;

    invoke-direct {v5, v3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    array-length v6, v2

    invoke-virtual {v5, v2, p0, v6}, Ljava/io/FileOutputStream;->write([BII)V

    invoke-virtual {v5}, Ljava/io/FileOutputStream;->close()V

    :cond_a
    invoke-virtual {v0, v1, p2}, Lc/d/b/a/e/a/eb2;->f(Ljava/io/File;Ljava/lang/String;)Z
    :try_end_6
    .catch Ljava/io/FileNotFoundException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_2
    .catch Lc/d/b/a/e/a/ia2; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_6 .. :try_end_6} :catch_0
    .catch Lc/d/b/a/e/a/ua2; {:try_start_6 .. :try_end_6} :catch_6

    :try_start_7
    new-instance v2, Ldalvik/system/DexClassLoader;

    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    iget-object v8, v0, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    invoke-virtual {v8}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v8

    invoke-direct {v2, v5, v6, v7, v8}, Ldalvik/system/DexClassLoader;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/ClassLoader;)V

    iput-object v2, v0, Lc/d/b/a/e/a/eb2;->c:Ldalvik/system/DexClassLoader;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :try_start_8
    invoke-static {v3}, Lc/d/b/a/e/a/eb2;->g(Ljava/io/File;)V

    invoke-virtual {v0, v1, p2}, Lc/d/b/a/e/a/eb2;->e(Ljava/io/File;Ljava/lang/String;)V

    new-array v2, v4, [Ljava/lang/Object;

    aput-object v1, v2, p0

    aput-object p2, v2, p3

    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lc/d/b/a/e/a/eb2;->h(Ljava/lang/String;)V
    :try_end_8
    .catch Ljava/io/FileNotFoundException; {:try_start_8 .. :try_end_8} :catch_3
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_2
    .catch Lc/d/b/a/e/a/ia2; {:try_start_8 .. :try_end_8} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_8 .. :try_end_8} :catch_0
    .catch Lc/d/b/a/e/a/ua2; {:try_start_8 .. :try_end_8} :catch_6

    :try_start_9
    new-instance p0, Lc/d/b/a/e/a/d72;

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/d72;-><init>(Lc/d/b/a/e/a/eb2;)V

    iput-object p0, v0, Lc/d/b/a/e/a/eb2;->l:Lc/d/b/a/e/a/d72;

    iput-boolean p3, v0, Lc/d/b/a/e/a/eb2;->p:Z
    :try_end_9
    .catch Lc/d/b/a/e/a/ua2; {:try_start_9 .. :try_end_9} :catch_6

    goto :goto_6

    :catchall_1
    move-exception v2

    :try_start_a
    invoke-static {v3}, Lc/d/b/a/e/a/eb2;->g(Ljava/io/File;)V

    invoke-virtual {v0, v1, p2}, Lc/d/b/a/e/a/eb2;->e(Ljava/io/File;Ljava/lang/String;)V

    new-array v3, v4, [Ljava/lang/Object;

    aput-object v1, v3, p0

    aput-object p2, v3, p3

    invoke-static {p1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lc/d/b/a/e/a/eb2;->h(Ljava/lang/String;)V

    throw v2
    :try_end_a
    .catch Ljava/io/FileNotFoundException; {:try_start_a .. :try_end_a} :catch_3
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_2
    .catch Lc/d/b/a/e/a/ia2; {:try_start_a .. :try_end_a} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_a .. :try_end_a} :catch_0
    .catch Lc/d/b/a/e/a/ua2; {:try_start_a .. :try_end_a} :catch_6

    :catch_0
    move-exception p0

    :try_start_b
    new-instance p1, Lc/d/b/a/e/a/ua2;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/ua2;-><init>(Ljava/lang/Throwable;)V

    throw p1

    :catch_1
    move-exception p0

    new-instance p1, Lc/d/b/a/e/a/ua2;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/ua2;-><init>(Ljava/lang/Throwable;)V

    throw p1

    :catch_2
    move-exception p0

    new-instance p1, Lc/d/b/a/e/a/ua2;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/ua2;-><init>(Ljava/lang/Throwable;)V

    throw p1

    :catch_3
    move-exception p0

    new-instance p1, Lc/d/b/a/e/a/ua2;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/ua2;-><init>(Ljava/lang/Throwable;)V

    throw p1
    :try_end_b
    .catch Lc/d/b/a/e/a/ua2; {:try_start_b .. :try_end_b} :catch_6

    :cond_b
    :try_start_c
    new-instance p0, Lc/d/b/a/e/a/ia2;

    invoke-direct {p0}, Lc/d/b/a/e/a/ia2;-><init>()V

    throw p0
    :try_end_c
    .catch Ljava/lang/IllegalArgumentException; {:try_start_c .. :try_end_c} :catch_4
    .catch Lc/d/b/a/e/a/ia2; {:try_start_c .. :try_end_c} :catch_5
    .catch Lc/d/b/a/e/a/ua2; {:try_start_c .. :try_end_c} :catch_6

    :catch_4
    move-exception p0

    :try_start_d
    new-instance p1, Lc/d/b/a/e/a/ia2;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/ia2;-><init>(Ljava/lang/Throwable;)V

    throw p1
    :try_end_d
    .catch Lc/d/b/a/e/a/ia2; {:try_start_d .. :try_end_d} :catch_5
    .catch Lc/d/b/a/e/a/ua2; {:try_start_d .. :try_end_d} :catch_6

    :catch_5
    move-exception p0

    :try_start_e
    new-instance p1, Lc/d/b/a/e/a/ua2;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/ua2;-><init>(Ljava/lang/Throwable;)V

    throw p1
    :try_end_e
    .catch Lc/d/b/a/e/a/ua2; {:try_start_e .. :try_end_e} :catch_6

    :catch_6
    :goto_6
    return-object v0
.end method

.method public static final g(Ljava/io/File;)V
    .locals 3

    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/eb2;->r:Ljava/lang/String;

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    aput-object p0, v1, v2

    const-string p0, "File %s not found. No need for deletion"

    invoke-static {p0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    return-void
.end method

.method public static final h(Ljava/lang/String;)V
    .locals 1

    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lc/d/b/a/e/a/eb2;->g(Ljava/io/File;)V

    return-void
.end method


# virtual methods
.method public final varargs b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/eb2;->o:Ljava/util/Map;

    new-instance v1, Landroid/util/Pair;

    invoke-direct {v1, p1, p2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/eb2;->o:Ljava/util/Map;

    new-instance v1, Landroid/util/Pair;

    invoke-direct {v1, p1, p2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lc/d/b/a/e/a/kc2;

    invoke-direct {v2, p0, p1, p2, p3}, Lc/d/b/a/e/a/kc2;-><init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/eb2;->o:Ljava/util/Map;

    new-instance v1, Landroid/util/Pair;

    invoke-direct {v1, p1, p2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/kc2;

    const/4 p2, 0x0

    if-nez p1, :cond_0

    return-object p2

    .line 1
    :cond_0
    iget-object v0, p1, Lc/d/b/a/e/a/kc2;->d:Ljava/lang/reflect/Method;

    if-eqz v0, :cond_1

    iget-object p2, p1, Lc/d/b/a/e/a/kc2;->d:Ljava/lang/reflect/Method;

    goto :goto_0

    :cond_1
    :try_start_0
    iget-object v0, p1, Lc/d/b/a/e/a/kc2;->f:Ljava/util/concurrent/CountDownLatch;

    const-wide/16 v1, 0x2

    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v1, v2, v3}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object p2, p1, Lc/d/b/a/e/a/kc2;->d:Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_0
    return-object p2
.end method

.method public final d()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/eb2;->l:Lc/d/b/a/e/a/d72;

    if-eqz v0, :cond_0

    .line 1
    sget-object v0, Lc/d/b/a/e/a/d72;->c:Landroid/os/ConditionVariable;

    :try_start_0
    invoke-static {}, Ljava/util/concurrent/ThreadLocalRandom;->current()Ljava/util/concurrent/ThreadLocalRandom;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/ThreadLocalRandom;->nextInt()I

    move-result v0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    invoke-static {}, Lc/d/b/a/e/a/d72;->b()Ljava/util/Random;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Random;->nextInt()I

    move-result v0

    :goto_0
    return v0

    :cond_0
    const/high16 v0, -0x80000000

    return v0
.end method

.method public final e(Ljava/io/File;Ljava/lang/String;)V
    .locals 10

    const-string p2, "test"

    new-instance v0, Ljava/io/File;

    const/4 v1, 0x2

    new-array v2, v1, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const/4 v4, 0x1

    const-string v5, "1610724645094"

    aput-object v5, v2, v4

    const-string v6, "%s/%s.tmp"

    invoke-static {v6, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_0

    return-void

    :cond_0
    new-instance v2, Ljava/io/File;

    new-array v1, v1, [Ljava/lang/Object;

    aput-object p1, v1, v3

    aput-object v5, v1, v4

    const-string p1, "%s/%s.dex"

    invoke-static {p1, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result p1

    if-nez p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {v2}, Ljava/io/File;->length()J

    move-result-wide v6

    const-wide/16 v8, 0x0

    cmp-long p1, v6, v8

    if-gtz p1, :cond_2

    return-void

    :cond_2
    long-to-int p1, v6

    new-array p1, p1, [B

    const/4 v1, 0x0

    :try_start_0
    new-instance v4, Ljava/io/FileInputStream;

    invoke-direct {v4, v2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_7
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_7
    .catch Lc/d/b/a/e/a/ia2; {:try_start_0 .. :try_end_0} :catch_7
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    invoke-virtual {v4, p1}, Ljava/io/FileInputStream;->read([B)I

    move-result v6
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Lc/d/b/a/e/a/ia2; {:try_start_1 .. :try_end_1} :catch_4
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-gtz v6, :cond_3

    :try_start_2
    invoke-virtual {v4}, Ljava/io/FileInputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    invoke-static {v2}, Lc/d/b/a/e/a/eb2;->g(Ljava/io/File;)V

    return-void

    :cond_3
    :try_start_3
    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v6, p2}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v6, p2}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v6, p2}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    invoke-static {}, Lc/d/b/a/e/a/z41;->A()Lc/d/b/a/e/a/z31;

    move-result-object p2

    sget-object v6, Landroid/os/Build$VERSION;->SDK:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->getBytes()[B

    move-result-object v6

    invoke-static {v6}, Lc/d/b/a/e/a/x32;->C([B)Lc/d/b/a/e/a/x32;

    move-result-object v6

    invoke-virtual {p2, v6}, Lc/d/b/a/e/a/z31;->o(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/z31;

    invoke-virtual {v5}, Ljava/lang/String;->getBytes()[B

    move-result-object v5

    invoke-static {v5}, Lc/d/b/a/e/a/x32;->C([B)Lc/d/b/a/e/a/x32;

    move-result-object v5

    invoke-virtual {p2, v5}, Lc/d/b/a/e/a/z31;->n(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/z31;

    iget-object v5, p0, Lc/d/b/a/e/a/eb2;->d:Lc/d/b/a/e/a/ja2;

    iget-object v6, p0, Lc/d/b/a/e/a/eb2;->e:[B

    invoke-virtual {v5, v6, p1}, Lc/d/b/a/e/a/ja2;->a([B[B)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/x32;->C([B)Lc/d/b/a/e/a/x32;

    move-result-object v5

    invoke-virtual {p2, v5}, Lc/d/b/a/e/a/z31;->l(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/z31;

    invoke-static {p1}, Lc/d/b/a/e/a/bp1;->c([B)[B

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/x32;->C([B)Lc/d/b/a/e/a/x32;

    move-result-object p1

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/z31;->m(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/z31;

    invoke-virtual {v0}, Ljava/io/File;->createNewFile()Z

    new-instance p1, Ljava/io/FileOutputStream;

    invoke-direct {p1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Lc/d/b/a/e/a/ia2; {:try_start_3 .. :try_end_3} :catch_4
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {p2}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/z41;

    invoke-virtual {p2}, Lc/d/b/a/e/a/h32;->E()[B

    move-result-object p2

    array-length v0, p2

    invoke-virtual {p1, p2, v3, v0}, Ljava/io/FileOutputStream;->write([BII)V

    invoke-virtual {p1}, Ljava/io/FileOutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Lc/d/b/a/e/a/ia2; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    invoke-virtual {v4}, Ljava/io/FileInputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    :catch_1
    :try_start_6
    invoke-virtual {p1}, Ljava/io/FileOutputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_2

    :catch_2
    invoke-static {v2}, Lc/d/b/a/e/a/eb2;->g(Ljava/io/File;)V

    return-void

    :catchall_0
    move-exception p2

    move-object v1, p1

    goto :goto_0

    :catch_3
    move-object v1, p1

    goto :goto_1

    :catchall_1
    move-exception p1

    move-object p2, p1

    :goto_0
    move-object p1, v1

    move-object v1, v4

    goto :goto_2

    :catch_4
    :goto_1
    move-object p1, v1

    move-object v1, v4

    goto :goto_3

    :catchall_2
    move-exception p1

    move-object p2, p1

    move-object p1, v1

    :goto_2
    if-eqz v1, :cond_4

    :try_start_7
    invoke-virtual {v1}, Ljava/io/FileInputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_5

    :catch_5
    :cond_4
    if-eqz p1, :cond_5

    :try_start_8
    invoke-virtual {p1}, Ljava/io/FileOutputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_6

    :catch_6
    :cond_5
    invoke-static {v2}, Lc/d/b/a/e/a/eb2;->g(Ljava/io/File;)V

    throw p2

    :catch_7
    move-object p1, v1

    :goto_3
    if-eqz v1, :cond_6

    :try_start_9
    invoke-virtual {v1}, Ljava/io/FileInputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_8

    :catch_8
    :cond_6
    if-eqz p1, :cond_7

    :try_start_a
    invoke-virtual {p1}, Ljava/io/FileOutputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_9

    :catch_9
    :cond_7
    invoke-static {v2}, Lc/d/b/a/e/a/eb2;->g(Ljava/io/File;)V

    return-void
.end method

.method public final f(Ljava/io/File;Ljava/lang/String;)Z
    .locals 9

    new-instance p2, Ljava/io/File;

    const/4 v0, 0x2

    new-array v1, v0, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    const/4 v3, 0x1

    const-string v4, "1610724645094"

    aput-object v4, v1, v3

    const-string v5, "%s/%s.tmp"

    invoke-static {v5, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    move-result v1

    if-nez v1, :cond_0

    return v2

    :cond_0
    new-instance v1, Ljava/io/File;

    new-array v0, v0, [Ljava/lang/Object;

    aput-object p1, v0, v2

    aput-object v4, v0, v3

    const-string p1, "%s/%s.dex"

    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result p1

    if-nez p1, :cond_8

    const/4 p1, 0x0

    :try_start_0
    invoke-virtual {p2}, Ljava/io/File;->length()J

    move-result-wide v5

    const-wide/16 v7, 0x0

    cmp-long v0, v5, v7

    if-gtz v0, :cond_1

    invoke-static {p2}, Lc/d/b/a/e/a/eb2;->g(Ljava/io/File;)V

    return v2

    :cond_1
    long-to-int v0, v5

    new-array v0, v0, [B

    new-instance v5, Ljava/io/FileInputStream;

    invoke-direct {v5, p2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_a
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_a
    .catch Lc/d/b/a/e/a/ia2; {:try_start_0 .. :try_end_0} :catch_a
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    invoke-virtual {v5, v0}, Ljava/io/FileInputStream;->read([B)I

    move-result v6

    if-gtz v6, :cond_2

    sget-object v0, Lc/d/b/a/e/a/eb2;->r:Ljava/lang/String;

    const-string v1, "Cannot read the cache data."

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {p2}, Lc/d/b/a/e/a/eb2;->g(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_7
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_1 .. :try_end_1} :catch_7
    .catch Lc/d/b/a/e/a/ia2; {:try_start_1 .. :try_end_1} :catch_7
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v5}, Ljava/io/FileInputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    return v2

    :cond_2
    :try_start_3
    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v6

    invoke-static {v0, v6}, Lc/d/b/a/e/a/z41;->z([BLc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/z41;

    move-result-object v0
    :try_end_3
    .catch Ljava/lang/NullPointerException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_7
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_3 .. :try_end_3} :catch_7
    .catch Lc/d/b/a/e/a/ia2; {:try_start_3 .. :try_end_3} :catch_7
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    new-instance v6, Ljava/lang/String;

    invoke-virtual {v0}, Lc/d/b/a/e/a/z41;->x()Lc/d/b/a/e/a/x32;

    move-result-object v7

    invoke-virtual {v7}, Lc/d/b/a/e/a/x32;->H()[B

    move-result-object v7

    invoke-direct {v6, v7}, Ljava/lang/String;-><init>([B)V

    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {v0}, Lc/d/b/a/e/a/z41;->w()Lc/d/b/a/e/a/x32;

    move-result-object v4

    invoke-virtual {v4}, Lc/d/b/a/e/a/x32;->H()[B

    move-result-object v4

    invoke-virtual {v0}, Lc/d/b/a/e/a/z41;->v()Lc/d/b/a/e/a/x32;

    move-result-object v6

    invoke-virtual {v6}, Lc/d/b/a/e/a/x32;->H()[B

    move-result-object v6

    invoke-static {v6}, Lc/d/b/a/e/a/bp1;->c([B)[B

    move-result-object v6

    invoke-static {v4, v6}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {v0}, Lc/d/b/a/e/a/z41;->y()Lc/d/b/a/e/a/x32;

    move-result-object v4

    invoke-virtual {v4}, Lc/d/b/a/e/a/x32;->H()[B

    move-result-object v4

    sget-object v6, Landroid/os/Build$VERSION;->SDK:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->getBytes()[B

    move-result-object v6

    invoke-static {v4, v6}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v4

    if-nez v4, :cond_3

    goto :goto_0

    :cond_3
    iget-object p2, p0, Lc/d/b/a/e/a/eb2;->d:Lc/d/b/a/e/a/ja2;

    iget-object v4, p0, Lc/d/b/a/e/a/eb2;->e:[B

    new-instance v6, Ljava/lang/String;

    invoke-virtual {v0}, Lc/d/b/a/e/a/z41;->v()Lc/d/b/a/e/a/x32;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/x32;->H()[B

    move-result-object v0

    invoke-direct {v6, v0}, Ljava/lang/String;-><init>([B)V

    invoke-virtual {p2, v4, v6}, Lc/d/b/a/e/a/ja2;->b([BLjava/lang/String;)[B

    move-result-object p2

    invoke-virtual {v1}, Ljava/io/File;->createNewFile()Z

    new-instance v0, Ljava/io/FileOutputStream;

    invoke-direct {v0, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_7
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_4 .. :try_end_4} :catch_7
    .catch Lc/d/b/a/e/a/ia2; {:try_start_4 .. :try_end_4} :catch_7
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    array-length p1, p2

    invoke-virtual {v0, p2, v2, p1}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Lc/d/b/a/e/a/ia2; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    invoke-virtual {v5}, Ljava/io/FileInputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1

    :catch_1
    :try_start_7
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2

    :catch_2
    return v3

    :catchall_0
    move-exception p1

    move-object p2, p1

    move-object p1, v0

    goto :goto_1

    :catch_3
    move-object p1, v0

    goto :goto_2

    :cond_4
    :goto_0
    :try_start_8
    invoke-static {p2}, Lc/d/b/a/e/a/eb2;->g(Ljava/io/File;)V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_7
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_8 .. :try_end_8} :catch_7
    .catch Lc/d/b/a/e/a/ia2; {:try_start_8 .. :try_end_8} :catch_7
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    :try_start_9
    invoke-virtual {v5}, Ljava/io/FileInputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_4

    :catch_4
    return v2

    :catch_5
    :try_start_a
    invoke-virtual {v5}, Ljava/io/FileInputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_6

    :catch_6
    return v2

    :catchall_1
    move-exception p2

    :goto_1
    move-object v0, p2

    move-object p2, p1

    move-object p1, v5

    goto :goto_3

    :catch_7
    :goto_2
    move-object p2, p1

    move-object p1, v5

    goto :goto_4

    :catchall_2
    move-exception p2

    move-object v0, p2

    move-object p2, p1

    :goto_3
    if-eqz p1, :cond_5

    :try_start_b
    invoke-virtual {p1}, Ljava/io/FileInputStream;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_8

    :catch_8
    :cond_5
    if-eqz p2, :cond_6

    :try_start_c
    invoke-virtual {p2}, Ljava/io/FileOutputStream;->close()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_9

    :catch_9
    :cond_6
    throw v0

    :catch_a
    move-object p2, p1

    :goto_4
    if-eqz p1, :cond_7

    :try_start_d
    invoke-virtual {p1}, Ljava/io/FileInputStream;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_b

    :catch_b
    :cond_7
    if-eqz p2, :cond_8

    :try_start_e
    invoke-virtual {p2}, Ljava/io/FileOutputStream;->close()V
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_c

    :catch_c
    :cond_8
    return v2
.end method
