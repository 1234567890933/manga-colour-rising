.class public final Lc/d/b/a/f/b/e4;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Ljava/net/URL;

.field public final c:[B

.field public final d:Lc/d/b/a/f/b/b4;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lc/d/b/a/f/b/z3;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/z3;Ljava/lang/String;Ljava/net/URL;[BLjava/util/Map;Lc/d/b/a/f/b/b4;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/net/URL;",
            "[B",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lc/d/b/a/f/b/b4;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lc/d/b/a/f/b/e4;->g:Lc/d/b/a/f/b/z3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p2}, Lb/v/c;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 1
    iput-object p3, p0, Lc/d/b/a/f/b/e4;->b:Ljava/net/URL;

    iput-object p4, p0, Lc/d/b/a/f/b/e4;->c:[B

    iput-object p6, p0, Lc/d/b/a/f/b/e4;->d:Lc/d/b/a/f/b/b4;

    iput-object p2, p0, Lc/d/b/a/f/b/e4;->e:Ljava/lang/String;

    iput-object p5, p0, Lc/d/b/a/f/b/e4;->f:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    const-string v0, "Error closing HTTP compressed POST connection output stream. appId"

    iget-object v1, p0, Lc/d/b/a/f/b/e4;->g:Lc/d/b/a/f/b/z3;

    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->a()V

    const/4 v1, 0x0

    const/4 v2, 0x0

    :try_start_0
    iget-object v3, p0, Lc/d/b/a/f/b/e4;->g:Lc/d/b/a/f/b/z3;

    iget-object v4, p0, Lc/d/b/a/f/b/e4;->b:Ljava/net/URL;

    invoke-virtual {v3, v4}, Lc/d/b/a/f/b/z3;->s(Ljava/net/URL;)Ljava/net/HttpURLConnection;

    move-result-object v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_5
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    :try_start_1
    iget-object v4, p0, Lc/d/b/a/f/b/e4;->f:Ljava/util/Map;

    if-eqz v4, :cond_0

    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v3, v6, v5}, Ljava/net/HttpURLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-object v4, p0, Lc/d/b/a/f/b/e4;->c:[B

    if-eqz v4, :cond_1

    iget-object v4, p0, Lc/d/b/a/f/b/e4;->g:Lc/d/b/a/f/b/z3;

    invoke-virtual {v4}, Lc/d/b/a/f/b/k9;->h()Lc/d/b/a/f/b/s9;

    move-result-object v4

    iget-object v5, p0, Lc/d/b/a/f/b/e4;->c:[B

    invoke-virtual {v4, v5}, Lc/d/b/a/f/b/s9;->T([B)[B

    move-result-object v4

    iget-object v5, p0, Lc/d/b/a/f/b/e4;->g:Lc/d/b/a/f/b/z3;

    invoke-virtual {v5}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v5

    .line 1
    iget-object v5, v5, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    const-string v6, "Uploading data. size"

    .line 2
    array-length v7, v4

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v5, v6, v7}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v5, 0x1

    invoke-virtual {v3, v5}, Ljava/net/HttpURLConnection;->setDoOutput(Z)V

    const-string v5, "Content-Encoding"

    const-string v6, "gzip"

    invoke-virtual {v3, v5, v6}, Ljava/net/HttpURLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    array-length v5, v4

    invoke-virtual {v3, v5}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->connect()V

    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v5
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    :try_start_2
    invoke-virtual {v5, v4}, Ljava/io/OutputStream;->write([B)V

    invoke-virtual {v5}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v4

    move-object v10, v1

    move v7, v2

    move-object v2, v4

    move-object v1, v5

    goto/16 :goto_4

    :catch_0
    move-exception v4

    move-object v10, v1

    move v7, v2

    move-object v8, v4

    move-object v1, v5

    goto/16 :goto_8

    :cond_1
    :goto_1
    :try_start_3
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v8
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    :try_start_4
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getHeaderFields()Ljava/util/Map;

    move-result-object v11
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    invoke-static {v3}, Lc/d/b/a/f/b/z3;->t(Ljava/net/HttpURLConnection;)[B

    move-result-object v10
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    iget-object v0, p0, Lc/d/b/a/f/b/e4;->g:Lc/d/b/a/f/b/z3;

    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    new-instance v1, Lc/d/b/a/f/b/a4;

    iget-object v6, p0, Lc/d/b/a/f/b/e4;->e:Ljava/lang/String;

    iget-object v7, p0, Lc/d/b/a/f/b/e4;->d:Lc/d/b/a/f/b/b4;

    const/4 v9, 0x0

    const/4 v12, 0x0

    move-object v5, v1

    invoke-direct/range {v5 .. v12}, Lc/d/b/a/f/b/a4;-><init>(Ljava/lang/String;Lc/d/b/a/f/b/b4;ILjava/lang/Throwable;[BLjava/util/Map;Lc/d/b/a/f/b/y3;)V

    :goto_2
    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/t4;->v(Ljava/lang/Runnable;)V

    return-void

    :catchall_1
    move-exception v4

    move-object v2, v4

    move v7, v8

    move-object v10, v11

    goto :goto_4

    :catch_1
    move-exception v4

    move v7, v8

    move-object v10, v11

    goto :goto_7

    :catchall_2
    move-exception v4

    move-object v10, v1

    move-object v2, v4

    move v7, v8

    goto :goto_4

    :catch_2
    move-exception v4

    move-object v10, v1

    move v7, v8

    goto :goto_7

    :catchall_3
    move-exception v4

    move-object v10, v1

    goto :goto_3

    :catch_3
    move-exception v4

    move-object v10, v1

    goto :goto_6

    :catchall_4
    move-exception v4

    move-object v3, v1

    move-object v10, v3

    :goto_3
    move v7, v2

    move-object v2, v4

    :goto_4
    if-eqz v1, :cond_2

    :try_start_6
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4

    goto :goto_5

    :catch_4
    move-exception v1

    iget-object v4, p0, Lc/d/b/a/f/b/e4;->g:Lc/d/b/a/f/b/z3;

    invoke-virtual {v4}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v4

    .line 3
    iget-object v4, v4, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    .line 4
    iget-object v5, p0, Lc/d/b/a/f/b/e4;->e:Ljava/lang/String;

    invoke-static {v5}, Lc/d/b/a/f/b/s3;->s(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v0, v5, v1}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    :goto_5
    if-eqz v3, :cond_3

    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_3
    iget-object v0, p0, Lc/d/b/a/f/b/e4;->g:Lc/d/b/a/f/b/z3;

    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    new-instance v1, Lc/d/b/a/f/b/a4;

    iget-object v5, p0, Lc/d/b/a/f/b/e4;->e:Ljava/lang/String;

    iget-object v6, p0, Lc/d/b/a/f/b/e4;->d:Lc/d/b/a/f/b/b4;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    move-object v4, v1

    invoke-direct/range {v4 .. v11}, Lc/d/b/a/f/b/a4;-><init>(Ljava/lang/String;Lc/d/b/a/f/b/b4;ILjava/lang/Throwable;[BLjava/util/Map;Lc/d/b/a/f/b/y3;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/t4;->v(Ljava/lang/Runnable;)V

    throw v2

    :catch_5
    move-exception v4

    move-object v3, v1

    move-object v10, v3

    :goto_6
    move v7, v2

    :goto_7
    move-object v8, v4

    :goto_8
    if-eqz v1, :cond_4

    :try_start_7
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_6

    goto :goto_9

    :catch_6
    move-exception v1

    iget-object v2, p0, Lc/d/b/a/f/b/e4;->g:Lc/d/b/a/f/b/z3;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v2

    .line 5
    iget-object v2, v2, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    .line 6
    iget-object v4, p0, Lc/d/b/a/f/b/e4;->e:Ljava/lang/String;

    invoke-static {v4}, Lc/d/b/a/f/b/s3;->s(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2, v0, v4, v1}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_4
    :goto_9
    if-eqz v3, :cond_5

    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_5
    iget-object v0, p0, Lc/d/b/a/f/b/e4;->g:Lc/d/b/a/f/b/z3;

    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    new-instance v1, Lc/d/b/a/f/b/a4;

    iget-object v5, p0, Lc/d/b/a/f/b/e4;->e:Ljava/lang/String;

    iget-object v6, p0, Lc/d/b/a/f/b/e4;->d:Lc/d/b/a/f/b/b4;

    const/4 v9, 0x0

    const/4 v11, 0x0

    move-object v4, v1

    invoke-direct/range {v4 .. v11}, Lc/d/b/a/f/b/a4;-><init>(Ljava/lang/String;Lc/d/b/a/f/b/b4;ILjava/lang/Throwable;[BLjava/util/Map;Lc/d/b/a/f/b/y3;)V

    goto/16 :goto_2
.end method
