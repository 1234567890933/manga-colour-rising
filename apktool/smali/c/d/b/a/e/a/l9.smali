.class public final Lc/d/b/a/e/a/l9;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/oo2;


# instance fields
.field public volatile a:Lc/d/b/a/e/a/y8;

.field public final b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/l9;->b:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/s0;)Lc/d/b/a/e/a/kr2;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/s0<",
            "*>;)",
            "Lc/d/b/a/e/a/kr2;"
        }
    .end annotation

    const-string v0, "ms"

    const-string v1, "Http assets remote cache took "

    invoke-virtual {p1}, Lc/d/b/a/e/a/s0;->l()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->size()I

    move-result v3

    new-array v4, v3, [Ljava/lang/String;

    new-array v3, v3, [Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map$Entry;

    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    aput-object v8, v4, v6

    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    aput-object v7, v3, v6

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_0
    new-instance v2, Lc/d/b/a/e/a/z8;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/s0;->d:Ljava/lang/String;

    .line 2
    invoke-direct {v2, p1, v4, v3}, Lc/d/b/a/e/a/z8;-><init>(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, p1, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {v3}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v3

    const/16 v6, 0x34

    const/4 v7, 0x0

    :try_start_0
    new-instance v8, Lc/d/b/a/e/a/dn;

    invoke-direct {v8}, Lc/d/b/a/e/a/dn;-><init>()V

    new-instance v9, Lc/d/b/a/e/a/j9;

    invoke-direct {v9, p0, v8}, Lc/d/b/a/e/a/j9;-><init>(Lc/d/b/a/e/a/l9;Lc/d/b/a/e/a/dn;)V

    new-instance v10, Lc/d/b/a/e/a/k9;

    invoke-direct {v10, v8}, Lc/d/b/a/e/a/k9;-><init>(Lc/d/b/a/e/a/dn;)V

    new-instance v11, Lc/d/b/a/e/a/y8;

    iget-object v12, p0, Lc/d/b/a/e/a/l9;->b:Landroid/content/Context;

    .line 5
    iget-object v13, p1, Lc/d/b/a/a/v/u;->q:Lc/d/b/a/a/v/b/i0;

    .line 6
    invoke-virtual {v13}, Lc/d/b/a/a/v/b/i0;->a()Landroid/os/Looper;

    move-result-object v13

    invoke-direct {v11, v12, v13, v9, v10}, Lc/d/b/a/e/a/y8;-><init>(Landroid/content/Context;Landroid/os/Looper;Lc/d/b/a/b/i/b$a;Lc/d/b/a/b/i/b$b;)V

    iput-object v11, p0, Lc/d/b/a/e/a/l9;->a:Lc/d/b/a/e/a/y8;

    iget-object v9, p0, Lc/d/b/a/e/a/l9;->a:Lc/d/b/a/e/a/y8;

    invoke-virtual {v9}, Lc/d/b/a/b/i/b;->a()V

    new-instance v9, Lc/d/b/a/e/a/g9;

    invoke-direct {v9, v2}, Lc/d/b/a/e/a/g9;-><init>(Lc/d/b/a/e/a/z8;)V

    sget-object v2, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    invoke-static {v8, v9, v2}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v8

    sget-object v9, Lc/d/b/a/e/a/w2;->m2:Lc/d/b/a/e/a/o2;

    .line 7
    sget-object v10, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v10, v10, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v10, v9}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    int-to-long v9, v9

    sget-object v11, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    sget-object v12, Lc/d/b/a/e/a/zm;->d:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-static {v8, v9, v10, v11, v12}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object v8

    new-instance v9, Lc/d/b/a/e/a/i9;

    invoke-direct {v9, p0}, Lc/d/b/a/e/a/i9;-><init>(Lc/d/b/a/e/a/l9;)V

    invoke-interface {v8, v9, v2}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    invoke-interface {v8}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/ParcelFileDescriptor;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 9
    iget-object p1, p1, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 10
    invoke-interface {p1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v8

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sub-long/2addr v8, v3

    invoke-virtual {p1, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    sget-object p1, Lc/d/b/a/e/a/b9;->CREATOR:Landroid/os/Parcelable$Creator;

    if-nez v2, :cond_1

    const-string p1, "File descriptor is empty, returning null."

    .line 11
    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/io/DataInputStream;

    new-instance v1, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;

    invoke-direct {v1, v2}, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;-><init>(Landroid/os/ParcelFileDescriptor;)V

    invoke-direct {v0, v1}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    :try_start_1
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readInt()I

    move-result v1

    new-array v2, v1, [B

    invoke-virtual {v0, v2, v5, v1}, Ljava/io/DataInputStream;->readFully([BII)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 12
    :try_start_2
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 13
    :catch_0
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v0

    :try_start_3
    invoke-virtual {v0, v2, v5, v1}, Landroid/os/Parcel;->unmarshall([BII)V

    invoke-virtual {v0, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-interface {p1, v0}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/Parcelable;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    check-cast p1, Lc/d/b/a/b/i/k/c;

    goto :goto_2

    :catchall_0
    move-exception p1

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    throw p1

    :catchall_1
    move-exception p1

    goto :goto_5

    :catch_1
    move-exception p1

    :try_start_4
    const-string v1, "Could not read from parcel file descriptor"

    invoke-static {v1, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 14
    :try_start_5
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2

    :catch_2
    :goto_1
    move-object p1, v7

    .line 15
    :goto_2
    check-cast p1, Lc/d/b/a/e/a/b9;

    if-nez p1, :cond_2

    return-object v7

    :cond_2
    iget-boolean v0, p1, Lc/d/b/a/e/a/b9;->b:Z

    if-nez v0, :cond_5

    iget-object v0, p1, Lc/d/b/a/e/a/b9;->f:[Ljava/lang/String;

    array-length v0, v0

    iget-object v1, p1, Lc/d/b/a/e/a/b9;->g:[Ljava/lang/String;

    array-length v1, v1

    if-eq v0, v1, :cond_3

    goto :goto_4

    :cond_3
    new-instance v11, Ljava/util/HashMap;

    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    :goto_3
    iget-object v0, p1, Lc/d/b/a/e/a/b9;->f:[Ljava/lang/String;

    array-length v1, v0

    if-ge v5, v1, :cond_4

    aget-object v0, v0, v5

    iget-object v1, p1, Lc/d/b/a/e/a/b9;->g:[Ljava/lang/String;

    aget-object v1, v1, v5

    invoke-virtual {v11, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_4
    new-instance v7, Lc/d/b/a/e/a/kr2;

    iget v9, p1, Lc/d/b/a/e/a/b9;->d:I

    iget-object v10, p1, Lc/d/b/a/e/a/b9;->e:[B

    iget-boolean v13, p1, Lc/d/b/a/e/a/b9;->h:Z

    .line 16
    invoke-static {v11}, Lc/d/b/a/e/a/kr2;->a(Ljava/util/Map;)Ljava/util/List;

    move-result-object v12

    move-object v8, v7

    invoke-direct/range {v8 .. v13}, Lc/d/b/a/e/a/kr2;-><init>(I[BLjava/util/Map;Ljava/util/List;Z)V

    :goto_4
    return-object v7

    .line 17
    :cond_5
    new-instance v0, Lc/d/b/a/e/a/u8;

    iget-object p1, p1, Lc/d/b/a/e/a/b9;->c:Ljava/lang/String;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/u8;-><init>(Ljava/lang/String;)V

    throw v0

    .line 18
    :goto_5
    :try_start_6
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3

    .line 19
    :catch_3
    throw p1

    :catchall_2
    move-exception p1

    .line 20
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 21
    invoke-interface {v2}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v7

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sub-long/2addr v7, v3

    invoke-virtual {v2, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb/v/c;->w0(Ljava/lang/String;)V

    throw p1

    .line 22
    :catch_4
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 23
    invoke-interface {p1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v8

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sub-long/2addr v8, v3

    invoke-virtual {p1, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    return-object v7
.end method
