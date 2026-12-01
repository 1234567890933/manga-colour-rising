.class public final Lc/d/b/a/e/a/np1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public b:Lc/d/b/a/e/a/dq1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/dq1<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lc/d/b/a/e/a/dq1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/dq1<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lc/d/b/a/e/a/sq;

.field public e:Ljava/net/HttpURLConnection;


# direct methods
.method public constructor <init>()V
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/jp1;->a:Lc/d/b/a/e/a/dq1;

    sget-object v1, Lc/d/b/a/e/a/kp1;->a:Lc/d/b/a/e/a/dq1;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/np1;->b:Lc/d/b/a/e/a/dq1;

    iput-object v1, p0, Lc/d/b/a/e/a/np1;->c:Lc/d/b/a/e/a/dq1;

    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/np1;->d:Lc/d/b/a/e/a/sq;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/sq;I)Ljava/net/HttpURLConnection;
    .locals 6

    new-instance p2, Lc/d/b/a/e/a/lp1;

    invoke-direct {p2}, Lc/d/b/a/e/a/lp1;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/np1;->b:Lc/d/b/a/e/a/dq1;

    new-instance v0, Lc/d/b/a/e/a/mp1;

    invoke-direct {v0}, Lc/d/b/a/e/a/mp1;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/np1;->c:Lc/d/b/a/e/a/dq1;

    iput-object p1, p0, Lc/d/b/a/e/a/np1;->d:Lc/d/b/a/e/a/sq;

    invoke-interface {p2}, Lc/d/b/a/e/a/dq1;->zza()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    iget-object p1, p0, Lc/d/b/a/e/a/np1;->c:Lc/d/b/a/e/a/dq1;

    invoke-interface {p1}, Lc/d/b/a/e/a/dq1;->zza()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    iget-object p1, p0, Lc/d/b/a/e/a/np1;->d:Lc/d/b/a/e/a/sq;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/sq;->a:Ljava/lang/String;

    sget-object p2, Lc/d/b/a/e/a/tq;->g:Ljava/util/Set;

    .line 2
    sget-object p2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p2, p2, Lc/d/b/a/a/v/u;->o:Lc/d/b/a/e/a/en;

    .line 3
    sget-object p2, Lc/d/b/a/e/a/w2;->s:Lc/d/b/a/e/a/o2;

    .line 4
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 5
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    const/4 p1, 0x0

    move v1, p1

    :goto_0
    add-int/lit8 v1, v1, 0x1

    const/16 v2, 0x14

    if-gt v1, v2, :cond_7

    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v2

    invoke-virtual {v2, p2}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {v2, p2}, Ljava/net/URLConnection;->setReadTimeout(I)V

    instance-of v3, v2, Ljava/net/HttpURLConnection;

    if-eqz v3, :cond_6

    check-cast v2, Ljava/net/HttpURLConnection;

    new-instance v3, Lc/d/b/a/e/a/pm;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, Lc/d/b/a/e/a/pm;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2, v4}, Lc/d/b/a/e/a/pm;->a(Ljava/net/HttpURLConnection;[B)V

    invoke-virtual {v2, p1}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v4

    invoke-virtual {v3, v2, v4}, Lc/d/b/a/e/a/pm;->b(Ljava/net/HttpURLConnection;I)V

    div-int/lit8 v4, v4, 0x64

    const/4 v3, 0x3

    if-ne v4, v3, :cond_5

    const-string v3, "Location"

    invoke-virtual {v2, v3}, Ljava/net/HttpURLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_4

    new-instance v4, Ljava/net/URL;

    invoke-direct {v4, v0, v3}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;)V

    invoke-virtual {v4}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    const-string v5, "http"

    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    const-string v5, "https"

    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    new-instance p1, Ljava/io/IOException;

    const-string p2, "Unsupported scheme: "

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, p2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object p2, v0

    :goto_1
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    const-string v0, "Redirecting to "

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v5

    if-eqz v5, :cond_2

    invoke-virtual {v0, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_2
    new-instance v3, Ljava/lang/String;

    invoke-direct {v3, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object v0, v3

    :goto_2
    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->disconnect()V

    move-object v0, v4

    goto/16 :goto_0

    :cond_3
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Protocol is null"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Missing Location header in redirect"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :cond_5
    iput-object v2, p0, Lc/d/b/a/e/a/np1;->e:Ljava/net/HttpURLConnection;

    return-object v2

    .line 7
    :cond_6
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Invalid protocol."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Too many redirects (20)"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final close()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/np1;->e:Ljava/net/HttpURLConnection;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_0
    return-void
.end method
