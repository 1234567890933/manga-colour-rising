.class public Lc/d/b/a/e/a/zd;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/oo2;


# instance fields
.field public final a:Lc/d/b/a/e/a/pf;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/bd;)V
    .locals 1

    new-instance p1, Lc/d/b/a/e/a/pf;

    const/16 v0, 0x1000

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/pf;-><init>(I)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/zd;->a:Lc/d/b/a/e/a/pf;

    return-void
.end method


# virtual methods
.method public a(Lc/d/b/a/e/a/s0;)Lc/d/b/a/e/a/kr2;
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/s0<",
            "*>;)",
            "Lc/d/b/a/e/a/kr2;"
        }
    .end annotation

    move-object/from16 v1, p1

    const-string v2, "Error occurred when closing InputStream"

    const-string v3, "Content-Type"

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v4

    :goto_0
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    const/4 v6, 0x0

    const/4 v8, 0x1

    const/4 v9, 0x0

    .line 1
    :try_start_0
    iget-object v0, v1, Lc/d/b/a/e/a/s0;->k:Lc/d/b/a/e/a/of2;

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v0

    goto :goto_1

    :cond_0
    new-instance v10, Ljava/util/HashMap;

    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    iget-object v11, v0, Lc/d/b/a/e/a/of2;->b:Ljava/lang/String;

    if-eqz v11, :cond_1

    const-string v12, "If-None-Match"

    invoke-virtual {v10, v12, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    iget-wide v11, v0, Lc/d/b/a/e/a/of2;->d:J

    const-wide/16 v13, 0x0

    cmp-long v0, v11, v13

    if-lez v0, :cond_2

    const-string v0, "If-Modified-Since"

    .line 3
    new-instance v13, Ljava/text/SimpleDateFormat;

    sget-object v14, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v15, "EEE, dd MMM yyyy HH:mm:ss \'GMT\'"

    invoke-direct {v13, v15, v14}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    const-string v14, "GMT"

    invoke-static {v14}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v14

    invoke-virtual {v13, v14}, Ljava/text/SimpleDateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 4
    new-instance v14, Ljava/util/Date;

    invoke-direct {v14, v11, v12}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v13, v14}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v11

    .line 5
    invoke-virtual {v10, v0, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    move-object v0, v10

    :goto_1
    const-string v10, "application/x-www-form-urlencoded; charset=UTF-8"

    .line 6
    iget-object v11, v1, Lc/d/b/a/e/a/s0;->d:Ljava/lang/String;

    .line 7
    new-instance v12, Ljava/util/HashMap;

    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v12, v0}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    invoke-virtual/range {p1 .. p1}, Lc/d/b/a/e/a/s0;->l()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {v12, v0}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, v11}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v11

    check-cast v11, Ljava/net/HttpURLConnection;

    invoke-static {}, Ljava/net/HttpURLConnection;->getFollowRedirects()Z

    move-result v13

    invoke-virtual {v11, v13}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 8
    iget-object v13, v1, Lc/d/b/a/e/a/s0;->m:Lc/d/b/a/e/a/bk2;

    .line 9
    iget v13, v13, Lc/d/b/a/e/a/bk2;->a:I

    .line 10
    invoke-virtual {v11, v13}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    invoke-virtual {v11, v13}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    invoke-virtual {v11, v6}, Ljava/net/HttpURLConnection;->setUseCaches(Z)V

    invoke-virtual {v11, v8}, Ljava/net/HttpURLConnection;->setDoInput(Z)V

    const-string v13, "https"

    invoke-virtual {v0}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v13, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_6

    :try_start_1
    invoke-virtual {v12}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    invoke-virtual {v12, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    invoke-virtual {v11, v13, v14}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    .line 11
    :cond_3
    iget v0, v1, Lc/d/b/a/e/a/s0;->c:I

    if-eqz v0, :cond_5

    const-string v0, "POST"

    .line 12
    invoke-virtual {v11, v0}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lc/d/b/a/e/a/s0;->m()[B

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {v11, v8}, Ljava/net/HttpURLConnection;->setDoOutput(Z)V

    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->getRequestProperties()Ljava/util/Map;

    move-result-object v12

    invoke-interface {v12, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_4

    invoke-virtual {v11, v3, v10}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    new-instance v10, Ljava/io/DataOutputStream;

    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v12

    invoke-direct {v10, v12}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    invoke-virtual {v10, v0}, Ljava/io/DataOutputStream;->write([B)V

    invoke-virtual {v10}, Ljava/io/DataOutputStream;->close()V

    goto :goto_3

    :cond_5
    const-string v0, "GET"

    invoke-virtual {v11, v0}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    :cond_6
    :goto_3
    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    const/4 v10, -0x1

    if-eq v0, v10, :cond_17

    const/16 v12, 0x64

    const/16 v13, 0x130

    const/16 v14, 0xc8

    if-lt v0, v12, :cond_7

    if-lt v0, v14, :cond_8

    :cond_7
    const/16 v12, 0xcc

    if-eq v0, v12, :cond_8

    if-eq v0, v13, :cond_8

    :try_start_2
    new-instance v12, Lc/d/b/a/e/a/jl;

    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->getHeaderFields()Ljava/util/Map;

    move-result-object v15

    invoke-static {v15}, Lc/d/b/a/e/a/ho;->a(Ljava/util/Map;)Ljava/util/List;

    move-result-object v15

    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->getContentLength()I

    move-result v14

    new-instance v7, Lc/d/b/a/e/a/km;

    invoke-direct {v7, v11}, Lc/d/b/a/e/a/km;-><init>(Ljava/net/HttpURLConnection;)V

    invoke-direct {v12, v0, v15, v14, v7}, Lc/d/b/a/e/a/jl;-><init>(ILjava/util/List;ILjava/io/InputStream;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v0

    move-object/from16 v14, p0

    goto/16 :goto_11

    :cond_8
    :try_start_3
    new-instance v12, Lc/d/b/a/e/a/jl;

    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->getHeaderFields()Ljava/util/Map;

    move-result-object v7

    invoke-static {v7}, Lc/d/b/a/e/a/ho;->a(Ljava/util/Map;)Ljava/util/List;

    move-result-object v7

    invoke-direct {v12, v0, v7, v10, v9}, Lc/d/b/a/e/a/jl;-><init>(ILjava/util/List;ILjava/io/InputStream;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    :try_start_4
    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_6

    .line 13
    :goto_4
    :try_start_5
    iget v0, v12, Lc/d/b/a/e/a/jl;->a:I

    .line 14
    iget-object v7, v12, Lc/d/b/a/e/a/jl;->b:Ljava/util/List;

    invoke-static {v7}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v7

    if-ne v0, v13, :cond_f

    .line 15
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v10

    sub-long v20, v10, v4

    .line 16
    iget-object v0, v1, Lc/d/b/a/e/a/s0;->k:Lc/d/b/a/e/a/of2;

    if-nez v0, :cond_9

    .line 17
    new-instance v0, Lc/d/b/a/e/a/kr2;

    const/16 v17, 0x130

    const/16 v18, 0x0

    const/16 v19, 0x1

    move-object/from16 v16, v0

    move-object/from16 v22, v7

    invoke-direct/range {v16 .. v22}, Lc/d/b/a/e/a/kr2;-><init>(I[BZJLjava/util/List;)V

    goto/16 :goto_8

    :cond_9
    new-instance v10, Ljava/util/TreeSet;

    sget-object v11, Ljava/lang/String;->CASE_INSENSITIVE_ORDER:Ljava/util/Comparator;

    invoke-direct {v10, v11}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_a

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_5
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_a

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lc/d/b/a/e/a/sn2;

    .line 18
    iget-object v13, v13, Lc/d/b/a/e/a/sn2;->a:Ljava/lang/String;

    .line 19
    invoke-virtual {v10, v13}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_a
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object v7, v0, Lc/d/b/a/e/a/of2;->h:Ljava/util/List;

    if-eqz v7, :cond_c

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_e

    iget-object v7, v0, Lc/d/b/a/e/a/of2;->h:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_b
    :goto_6
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_e

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lc/d/b/a/e/a/sn2;

    .line 20
    iget-object v14, v13, Lc/d/b/a/e/a/sn2;->a:Ljava/lang/String;

    .line 21
    invoke-virtual {v10, v14}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_b

    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_c
    iget-object v7, v0, Lc/d/b/a/e/a/of2;->g:Ljava/util/Map;

    invoke-interface {v7}, Ljava/util/Map;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_e

    iget-object v7, v0, Lc/d/b/a/e/a/of2;->g:Ljava/util/Map;

    invoke-interface {v7}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_d
    :goto_7
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_e

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/util/Map$Entry;

    invoke-interface {v13}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v14

    invoke-virtual {v10, v14}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_d

    new-instance v14, Lc/d/b/a/e/a/sn2;

    invoke-interface {v13}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/String;

    invoke-interface {v13}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    invoke-direct {v14, v15, v13}, Lc/d/b/a/e/a/sn2;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v11, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_e
    new-instance v7, Lc/d/b/a/e/a/kr2;

    const/16 v17, 0x130

    iget-object v0, v0, Lc/d/b/a/e/a/of2;->a:[B

    const/16 v19, 0x1

    move-object/from16 v16, v7

    move-object/from16 v18, v0

    move-object/from16 v22, v11

    invoke-direct/range {v16 .. v22}, Lc/d/b/a/e/a/kr2;-><init>(I[BZJLjava/util/List;)V

    move-object v0, v7

    :goto_8
    return-object v0

    .line 22
    :cond_f
    iget-object v11, v12, Lc/d/b/a/e/a/jl;->d:Ljava/io/InputStream;

    if-eqz v11, :cond_10

    goto :goto_9

    :cond_10
    move-object v11, v9

    :goto_9
    if-eqz v11, :cond_12

    .line 23
    iget v13, v12, Lc/d/b/a/e/a/jl;->c:I
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    move-object/from16 v14, p0

    .line 24
    :try_start_6
    iget-object v15, v14, Lc/d/b/a/e/a/zd;->a:Lc/d/b/a/e/a/pf;

    new-instance v9, Lc/d/b/a/e/a/hq;

    invoke-direct {v9, v15, v13}, Lc/d/b/a/e/a/hq;-><init>(Lc/d/b/a/e/a/pf;I)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3

    const/16 v13, 0x400

    :try_start_7
    invoke-virtual {v15, v13}, Lc/d/b/a/e/a/pf;->a(I)[B

    move-result-object v13
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :goto_a
    :try_start_8
    invoke-virtual {v11, v13}, Ljava/io/InputStream;->read([B)I

    move-result v8

    if-eq v8, v10, :cond_11

    invoke-virtual {v9, v13, v6, v8}, Lc/d/b/a/e/a/hq;->write([BII)V

    goto :goto_a

    :cond_11
    invoke-virtual {v9}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v8
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    :try_start_9
    invoke-virtual {v11}, Ljava/io/InputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0

    goto :goto_b

    :catch_0
    :try_start_a
    new-array v10, v6, [Ljava/lang/Object;

    invoke-static {v2, v10}, Lc/d/b/a/e/a/bb;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_b
    invoke-virtual {v15, v13}, Lc/d/b/a/e/a/pf;->b([B)V

    invoke-virtual {v9}, Lc/d/b/a/e/a/hq;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_3

    goto :goto_e

    :catchall_1
    move-exception v0

    goto :goto_c

    :catchall_2
    move-exception v0

    const/4 v13, 0x0

    :goto_c
    :try_start_b
    invoke-virtual {v11}, Ljava/io/InputStream;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_1

    goto :goto_d

    :catch_1
    :try_start_c
    new-array v7, v6, [Ljava/lang/Object;

    invoke-static {v2, v7}, Lc/d/b/a/e/a/bb;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_d
    invoke-virtual {v15, v13}, Lc/d/b/a/e/a/pf;->b([B)V

    invoke-virtual {v9}, Lc/d/b/a/e/a/hq;->close()V

    throw v0

    :cond_12
    move-object/from16 v14, p0

    new-array v8, v6, [B
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_3

    :goto_e
    move-object v9, v8

    :try_start_d
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v10

    sub-long/2addr v10, v4

    sget-boolean v8, Lc/d/b/a/e/a/bb;->a:Z

    if-nez v8, :cond_13

    const-wide/16 v16, 0xbb8

    cmp-long v8, v10, v16

    if-lez v8, :cond_15

    :cond_13
    const-string v8, "HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]"

    const/4 v13, 0x5

    new-array v13, v13, [Ljava/lang/Object;

    aput-object v1, v13, v6

    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v10

    const/4 v11, 0x1

    aput-object v10, v13, v11

    if-eqz v9, :cond_14

    array-length v10, v9

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    goto :goto_f

    :cond_14
    const-string v10, "null"

    :goto_f
    const/4 v11, 0x2

    aput-object v10, v13, v11

    const/4 v10, 0x3

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    aput-object v11, v13, v10

    const/4 v10, 0x4

    .line 25
    iget-object v11, v1, Lc/d/b/a/e/a/s0;->m:Lc/d/b/a/e/a/bk2;

    .line 26
    iget v11, v11, Lc/d/b/a/e/a/bk2;->b:I

    .line 27
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    aput-object v11, v13, v10

    invoke-static {v8, v13}, Lc/d/b/a/e/a/bb;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_15
    const/16 v8, 0xc8

    if-lt v0, v8, :cond_16

    const/16 v8, 0x12b

    if-gt v0, v8, :cond_16

    new-instance v8, Lc/d/b/a/e/a/kr2;

    const/16 v19, 0x0

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v10

    sub-long v20, v10, v4

    move-object/from16 v16, v8

    move/from16 v17, v0

    move-object/from16 v18, v9

    move-object/from16 v22, v7

    invoke-direct/range {v16 .. v22}, Lc/d/b/a/e/a/kr2;-><init>(I[BZJLjava/util/List;)V

    return-object v8

    :cond_16
    new-instance v0, Ljava/io/IOException;

    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    throw v0
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_2

    :catch_2
    move-exception v0

    goto :goto_14

    :catch_3
    move-exception v0

    goto :goto_13

    :catch_4
    move-exception v0

    move-object/from16 v14, p0

    goto :goto_13

    :cond_17
    move-object/from16 v14, p0

    :try_start_e
    new-instance v0, Ljava/io/IOException;

    const-string v7, "Could not retrieve response code from HttpUrlConnection."

    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    :catchall_3
    move-exception v0

    goto :goto_10

    :catchall_4
    move-exception v0

    move-object/from16 v14, p0

    :goto_10
    move v8, v6

    :goto_11
    if-nez v8, :cond_18

    :try_start_f
    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_18
    throw v0
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_5

    :catch_5
    move-exception v0

    goto :goto_12

    :catch_6
    move-exception v0

    move-object/from16 v14, p0

    :goto_12
    const/4 v12, 0x0

    :goto_13
    const/4 v9, 0x0

    .line 28
    :goto_14
    instance-of v7, v0, Ljava/net/SocketTimeoutException;

    if-eqz v7, :cond_19

    new-instance v0, Lc/d/b/a/e/a/u7;

    invoke-direct {v0}, Lc/d/b/a/e/a/u7;-><init>()V

    const-string v6, "socket"

    goto/16 :goto_18

    :cond_19
    instance-of v7, v0, Ljava/net/MalformedURLException;

    if-eqz v7, :cond_1b

    new-instance v2, Ljava/lang/RuntimeException;

    .line 29
    iget-object v1, v1, Lc/d/b/a/e/a/s0;->d:Ljava/lang/String;

    .line 30
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "Bad URL "

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    if-eqz v4, :cond_1a

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_15

    :cond_1a
    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, v3}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_15
    invoke-direct {v2, v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    :cond_1b
    if-eqz v12, :cond_22

    .line 31
    iget v0, v12, Lc/d/b/a/e/a/jl;->a:I

    const/4 v7, 0x2

    new-array v7, v7, [Ljava/lang/Object;

    .line 32
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    aput-object v8, v7, v6

    .line 33
    iget-object v6, v1, Lc/d/b/a/e/a/s0;->d:Ljava/lang/String;

    const/4 v8, 0x1

    aput-object v6, v7, v8

    const-string v6, "Unexpected response code %d for %s"

    .line 34
    invoke-static {v6, v7}, Lc/d/b/a/e/a/bb;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    if-eqz v9, :cond_21

    .line 35
    iget-object v6, v12, Lc/d/b/a/e/a/jl;->b:Ljava/util/List;

    invoke-static {v6}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v13

    .line 36
    new-instance v6, Lc/d/b/a/e/a/kr2;

    const/4 v10, 0x0

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v7

    sub-long v11, v7, v4

    move-object v7, v6

    move v8, v0

    invoke-direct/range {v7 .. v13}, Lc/d/b/a/e/a/kr2;-><init>(I[BZJLjava/util/List;)V

    const/16 v7, 0x191

    if-eq v0, v7, :cond_20

    const/16 v7, 0x193

    if-ne v0, v7, :cond_1c

    goto :goto_17

    :cond_1c
    const/16 v1, 0x190

    if-lt v0, v1, :cond_1e

    const/16 v1, 0x1f3

    if-le v0, v1, :cond_1d

    goto :goto_16

    :cond_1d
    new-instance v0, Lc/d/b/a/e/a/fj2;

    invoke-direct {v0, v6}, Lc/d/b/a/e/a/fj2;-><init>(Lc/d/b/a/e/a/kr2;)V

    throw v0

    :cond_1e
    :goto_16
    const/16 v1, 0x1f4

    if-lt v0, v1, :cond_1f

    const/16 v1, 0x257

    if-gt v0, v1, :cond_1f

    new-instance v0, Lc/d/b/a/e/a/x6;

    invoke-direct {v0, v6}, Lc/d/b/a/e/a/x6;-><init>(Lc/d/b/a/e/a/kr2;)V

    throw v0

    :cond_1f
    new-instance v0, Lc/d/b/a/e/a/x6;

    invoke-direct {v0, v6}, Lc/d/b/a/e/a/x6;-><init>(Lc/d/b/a/e/a/kr2;)V

    throw v0

    :cond_20
    :goto_17
    new-instance v0, Lc/d/b/a/e/a/se2;

    invoke-direct {v0, v6}, Lc/d/b/a/e/a/se2;-><init>(Lc/d/b/a/e/a/kr2;)V

    const-string v6, "auth"

    goto :goto_18

    :cond_21
    new-instance v0, Lc/d/b/a/e/a/kq2;

    invoke-direct {v0}, Lc/d/b/a/e/a/kq2;-><init>()V

    const-string v6, "network"

    :goto_18
    invoke-static {v6, v1, v0}, Lb/v/c;->N0(Ljava/lang/String;Lc/d/b/a/e/a/s0;Lc/d/b/a/e/a/u8;)V

    goto/16 :goto_0

    :cond_22
    new-instance v1, Lc/d/b/a/e/a/ks2;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/ks2;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method
