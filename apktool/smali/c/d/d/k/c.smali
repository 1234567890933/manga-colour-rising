.class public Lc/d/d/k/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/k/d;


# static fields
.field public static final k:Ljava/lang/Object;

.field public static final l:Ljava/util/concurrent/ThreadFactory;


# instance fields
.field public final a:Lc/d/d/c;

.field public final b:Lc/d/d/k/k/c;

.field public final c:Lc/d/d/k/j/c;

.field public final d:Lc/d/d/k/i;

.field public final e:Lc/d/d/k/j/b;

.field public final f:Lc/d/d/k/g;

.field public final g:Ljava/lang/Object;

.field public final h:Ljava/util/concurrent/ExecutorService;

.field public i:Ljava/lang/String;

.field public final j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/d/k/h;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lc/d/d/k/c;->k:Ljava/lang/Object;

    new-instance v0, Lc/d/d/k/c$a;

    invoke-direct {v0}, Lc/d/d/k/c$a;-><init>()V

    sput-object v0, Lc/d/d/k/c;->l:Ljava/util/concurrent/ThreadFactory;

    return-void
.end method

.method public constructor <init>(Lc/d/d/c;Lc/d/d/m/f;Lc/d/d/i/c;)V
    .locals 10

    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v8, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v6, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {v6}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    sget-object v9, Lc/d/d/k/c;->l:Ljava/util/concurrent/ThreadFactory;

    const/4 v1, 0x0

    const/4 v2, 0x1

    const-wide/16 v3, 0x1e

    move-object v5, v8

    move-object v7, v9

    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    new-instance v0, Lc/d/d/k/k/c;

    .line 1
    invoke-virtual {p1}, Lc/d/d/c;->a()V

    iget-object v1, p1, Lc/d/d/c;->a:Landroid/content/Context;

    .line 2
    invoke-direct {v0, v1, p2, p3}, Lc/d/d/k/k/c;-><init>(Landroid/content/Context;Lc/d/d/m/f;Lc/d/d/i/c;)V

    new-instance p2, Lc/d/d/k/j/c;

    invoke-direct {p2, p1}, Lc/d/d/k/j/c;-><init>(Lc/d/d/c;)V

    new-instance p3, Lc/d/d/k/i;

    invoke-direct {p3}, Lc/d/d/k/i;-><init>()V

    new-instance v1, Lc/d/d/k/j/b;

    invoke-direct {v1, p1}, Lc/d/d/k/j/b;-><init>(Lc/d/d/c;)V

    new-instance v2, Lc/d/d/k/g;

    invoke-direct {v2}, Lc/d/d/k/g;-><init>()V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v3, Ljava/lang/Object;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v3, p0, Lc/d/d/k/c;->g:Ljava/lang/Object;

    const/4 v3, 0x0

    iput-object v3, p0, Lc/d/d/k/c;->i:Ljava/lang/String;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, p0, Lc/d/d/k/c;->j:Ljava/util/List;

    iput-object p1, p0, Lc/d/d/k/c;->a:Lc/d/d/c;

    iput-object v0, p0, Lc/d/d/k/c;->b:Lc/d/d/k/k/c;

    iput-object p2, p0, Lc/d/d/k/c;->c:Lc/d/d/k/j/c;

    iput-object p3, p0, Lc/d/d/k/c;->d:Lc/d/d/k/i;

    iput-object v1, p0, Lc/d/d/k/c;->e:Lc/d/d/k/j/b;

    iput-object v2, p0, Lc/d/d/k/c;->f:Lc/d/d/k/g;

    new-instance p1, Ljava/util/concurrent/ThreadPoolExecutor;

    new-instance v7, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {v7}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    const/4 v2, 0x0

    const/4 v3, 0x1

    const-wide/16 v4, 0x1e

    move-object v1, p1

    move-object v6, v8

    move-object v8, v9

    invoke-direct/range {v1 .. v8}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    iput-object p1, p0, Lc/d/d/k/c;->h:Ljava/util/concurrent/ExecutorService;

    return-void
.end method

.method public static e()Lc/d/d/k/c;
    .locals 3

    invoke-static {}, Lc/d/d/c;->b()Lc/d/d/c;

    move-result-object v0

    const/4 v1, 0x1

    const-string v2, "Null is not a valid value of FirebaseApp."

    .line 1
    invoke-static {v1, v2}, Lb/v/c;->c(ZLjava/lang/Object;)V

    const-class v1, Lc/d/d/k/d;

    .line 2
    invoke-virtual {v0}, Lc/d/d/c;->a()V

    iget-object v0, v0, Lc/d/d/c;->d:Lc/d/d/g/k;

    invoke-virtual {v0, v1}, Lc/d/d/g/a;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    .line 3
    check-cast v0, Lc/d/d/k/c;

    return-object v0
.end method


# virtual methods
.method public final a(Lc/d/d/k/j/d;)Lc/d/d/k/j/d;
    .locals 12

    iget-object v0, p0, Lc/d/d/k/c;->b:Lc/d/d/k/k/c;

    invoke-virtual {p0}, Lc/d/d/k/c;->b()Ljava/lang/String;

    move-result-object v1

    move-object v2, p1

    check-cast v2, Lc/d/d/k/j/a;

    .line 1
    iget-object v3, v2, Lc/d/d/k/j/a;->b:Ljava/lang/String;

    .line 2
    invoke-virtual {p0}, Lc/d/d/k/c;->f()Ljava/lang/String;

    move-result-object v4

    .line 3
    iget-object v2, v2, Lc/d/d/k/j/a;->e:Ljava/lang/String;

    .line 4
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v5, 0x2

    new-array v6, v5, [Ljava/lang/Object;

    const/4 v7, 0x0

    aput-object v4, v6, v7

    const/4 v8, 0x1

    aput-object v3, v6, v8

    const-string v3, "projects/%s/installations/%s/authTokens:generate"

    invoke-static {v3, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-instance v6, Ljava/net/URL;

    const/4 v9, 0x3

    new-array v9, v9, [Ljava/lang/Object;

    const-string v10, "firebaseinstallations.googleapis.com"

    aput-object v10, v9, v7

    const-string v10, "v1"

    aput-object v10, v9, v8

    aput-object v3, v9, v5

    const-string v3, "https://%s/%s/%s"

    invoke-static {v3, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v6, v3}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    :goto_0
    if-gt v7, v8, :cond_8

    invoke-virtual {v0, v6, v1}, Lc/d/d/k/k/c;->b(Ljava/net/URL;Ljava/lang/String;)Ljava/net/HttpURLConnection;

    move-result-object v3

    :try_start_0
    const-string v9, "POST"

    invoke-virtual {v3, v9}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const-string v9, "Authorization"

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "FIS_v2 "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v3, v9, v10}, Ljava/net/HttpURLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Lc/d/d/k/k/c;->g(Ljava/net/HttpURLConnection;)V

    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v9

    const/16 v10, 0xc8

    const/4 v11, 0x0

    if-ne v9, v10, :cond_0

    invoke-virtual {v0, v3}, Lc/d/d/k/k/c;->e(Ljava/net/HttpURLConnection;)Lc/d/d/k/k/e;

    move-result-object v0

    goto :goto_5

    :cond_0
    invoke-static {v3, v11, v1, v4}, Lc/d/d/k/k/c;->a(Ljava/net/HttpURLConnection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/16 v10, 0x191

    if-eq v9, v10, :cond_4

    const/16 v10, 0x194

    if-ne v9, v10, :cond_1

    goto :goto_3

    :cond_1
    const/16 v10, 0x1ad

    if-eq v9, v10, :cond_3

    const/16 v10, 0x1f4

    if-lt v9, v10, :cond_2

    const/16 v10, 0x258

    if-ge v9, v10, :cond_2

    goto :goto_2

    :cond_2
    const-string v0, "Firebase-Installations"

    const-string v1, "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase."

    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    invoke-static {}, Lc/d/d/k/k/e;->a()Lc/d/d/k/k/e$a;

    move-result-object v0

    sget-object v1, Lc/d/d/k/k/e$b;->c:Lc/d/d/k/k/e$b;

    check-cast v0, Lc/d/d/k/k/b$b;

    .line 7
    :goto_1
    iput-object v1, v0, Lc/d/d/k/k/b$b;->c:Lc/d/d/k/k/e$b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :cond_3
    :goto_2
    add-int/lit8 v7, v7, 0x1

    .line 8
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    goto :goto_0

    :cond_4
    :goto_3
    :try_start_1
    invoke-static {}, Lc/d/d/k/k/e;->a()Lc/d/d/k/k/e$a;

    move-result-object v0

    sget-object v1, Lc/d/d/k/k/e$b;->d:Lc/d/d/k/k/e$b;

    check-cast v0, Lc/d/d/k/k/b$b;

    goto :goto_1

    :goto_4
    invoke-virtual {v0}, Lc/d/d/k/k/b$b;->a()Lc/d/d/k/k/e;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_5
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 9
    check-cast v0, Lc/d/d/k/k/b;

    .line 10
    iget-object v1, v0, Lc/d/d/k/k/b;->c:Lc/d/d/k/k/e$b;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_7

    if-eq v1, v8, :cond_6

    if-ne v1, v5, :cond_5

    iput-object v11, p0, Lc/d/d/k/c;->i:Ljava/lang/String;

    .line 12
    invoke-virtual {p1}, Lc/d/d/k/j/d;->i()Lc/d/d/k/j/d$a;

    move-result-object p1

    sget-object v0, Lc/d/d/k/j/c$a;->c:Lc/d/d/k/j/c$a;

    invoke-virtual {p1, v0}, Lc/d/d/k/j/d$a;->b(Lc/d/d/k/j/c$a;)Lc/d/d/k/j/d$a;

    invoke-virtual {p1}, Lc/d/d/k/j/d$a;->a()Lc/d/d/k/j/d;

    move-result-object p1

    return-object p1

    .line 13
    :cond_5
    new-instance p1, Ljava/io/IOException;

    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    throw p1

    .line 14
    :cond_6
    invoke-virtual {p1}, Lc/d/d/k/j/d;->i()Lc/d/d/k/j/d$a;

    move-result-object p1

    check-cast p1, Lc/d/d/k/j/a$b;

    const-string v0, "BAD CONFIG"

    .line 15
    iput-object v0, p1, Lc/d/d/k/j/a$b;->g:Ljava/lang/String;

    .line 16
    sget-object v0, Lc/d/d/k/j/c$a;->f:Lc/d/d/k/j/c$a;

    invoke-virtual {p1, v0}, Lc/d/d/k/j/a$b;->b(Lc/d/d/k/j/c$a;)Lc/d/d/k/j/d$a;

    invoke-virtual {p1}, Lc/d/d/k/j/a$b;->a()Lc/d/d/k/j/d;

    move-result-object p1

    return-object p1

    .line 17
    :cond_7
    iget-object v1, v0, Lc/d/d/k/k/b;->a:Ljava/lang/String;

    .line 18
    iget-wide v2, v0, Lc/d/d/k/k/b;->b:J

    .line 19
    iget-object v0, p0, Lc/d/d/k/c;->d:Lc/d/d/k/i;

    invoke-virtual {v0}, Lc/d/d/k/i;->a()J

    move-result-wide v4

    .line 20
    invoke-virtual {p1}, Lc/d/d/k/j/d;->i()Lc/d/d/k/j/d$a;

    move-result-object p1

    check-cast p1, Lc/d/d/k/j/a$b;

    .line 21
    iput-object v1, p1, Lc/d/d/k/j/a$b;->c:Ljava/lang/String;

    .line 22
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p1, Lc/d/d/k/j/a$b;->e:Ljava/lang/Long;

    .line 23
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p1, Lc/d/d/k/j/a$b;->f:Ljava/lang/Long;

    .line 24
    invoke-virtual {p1}, Lc/d/d/k/j/a$b;->a()Lc/d/d/k/j/d;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    .line 25
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    throw p1

    :cond_8
    new-instance p1, Ljava/io/IOException;

    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    throw p1
.end method

.method public b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/d/k/c;->a:Lc/d/d/c;

    .line 1
    invoke-virtual {v0}, Lc/d/d/c;->a()V

    iget-object v0, v0, Lc/d/d/c;->c:Lc/d/d/e;

    .line 2
    iget-object v0, v0, Lc/d/d/e;->a:Ljava/lang/String;

    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/d/k/c;->a:Lc/d/d/c;

    .line 1
    invoke-virtual {v0}, Lc/d/d/c;->a()V

    iget-object v0, v0, Lc/d/d/c;->c:Lc/d/d/e;

    .line 2
    iget-object v0, v0, Lc/d/d/e;->b:Ljava/lang/String;

    return-object v0
.end method

.method public d()Lc/d/b/a/g/f;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/g/f<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc/d/d/k/c;->c()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb/v/c;->f(Ljava/lang/String;)Ljava/lang/String;

    invoke-virtual {p0}, Lc/d/d/k/c;->f()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb/v/c;->f(Ljava/lang/String;)Ljava/lang/String;

    invoke-virtual {p0}, Lc/d/d/k/c;->b()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb/v/c;->f(Ljava/lang/String;)Ljava/lang/String;

    invoke-virtual {p0}, Lc/d/d/k/c;->c()Ljava/lang/String;

    move-result-object v0

    .line 2
    sget-object v1, Lc/d/d/k/i;->b:Ljava/util/regex/Pattern;

    const-string v1, ":"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v1, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options."

    .line 3
    invoke-static {v0, v1}, Lb/v/c;->c(ZLjava/lang/Object;)V

    invoke-virtual {p0}, Lc/d/d/k/c;->b()Ljava/lang/String;

    move-result-object v0

    .line 4
    sget-object v1, Lc/d/d/k/i;->b:Ljava/util/regex/Pattern;

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    move-result v0

    const-string v1, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options."

    .line 5
    invoke-static {v0, v1}, Lb/v/c;->c(ZLjava/lang/Object;)V

    .line 6
    new-instance v0, Lc/d/b/a/g/t;

    invoke-direct {v0}, Lc/d/b/a/g/t;-><init>()V

    .line 7
    iget-object v1, p0, Lc/d/d/k/c;->i:Ljava/lang/String;

    if-eqz v1, :cond_0

    goto :goto_0

    .line 8
    :cond_0
    sget-object v1, Lc/d/d/k/c;->k:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lc/d/d/k/c;->a:Lc/d/d/c;

    .line 9
    invoke-virtual {v2}, Lc/d/d/c;->a()V

    iget-object v2, v2, Lc/d/d/c;->a:Landroid/content/Context;

    const-string v3, "generatefid.lock"

    .line 10
    invoke-static {v2, v3}, Lc/d/d/k/a;->a(Landroid/content/Context;Ljava/lang/String;)Lc/d/d/k/a;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    iget-object v3, p0, Lc/d/d/k/c;->c:Lc/d/d/k/j/c;

    invoke-virtual {v3}, Lc/d/d/k/j/c;->b()Lc/d/d/k/j/d;

    move-result-object v3

    invoke-virtual {v3}, Lc/d/d/k/j/d;->h()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {p0, v3}, Lc/d/d/k/c;->g(Lc/d/d/k/j/d;)Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lc/d/d/k/c;->c:Lc/d/d/k/j/c;

    .line 11
    invoke-virtual {v3}, Lc/d/d/k/j/d;->i()Lc/d/d/k/j/d$a;

    move-result-object v3

    check-cast v3, Lc/d/d/k/j/a$b;

    .line 12
    iput-object v4, v3, Lc/d/d/k/j/a$b;->a:Ljava/lang/String;

    .line 13
    sget-object v4, Lc/d/d/k/j/c$a;->d:Lc/d/d/k/j/c$a;

    invoke-virtual {v3, v4}, Lc/d/d/k/j/a$b;->b(Lc/d/d/k/j/c$a;)Lc/d/d/k/j/d$a;

    invoke-virtual {v3}, Lc/d/d/k/j/a$b;->a()Lc/d/d/k/j/d;

    move-result-object v3

    .line 14
    invoke-virtual {v5, v3}, Lc/d/d/k/j/c;->a(Lc/d/d/k/j/d;)Lc/d/d/k/j/d;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :cond_1
    if-eqz v2, :cond_2

    :try_start_2
    invoke-virtual {v2}, Lc/d/d/k/a;->b()V

    :cond_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 15
    iget-object v1, p0, Lc/d/d/k/c;->h:Ljava/util/concurrent/ExecutorService;

    .line 16
    new-instance v2, Lc/d/d/k/b;

    invoke-direct {v2, p0}, Lc/d/d/k/b;-><init>(Lc/d/d/k/c;)V

    .line 17
    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    check-cast v3, Lc/d/d/k/j/a;

    .line 18
    iget-object v1, v3, Lc/d/d/k/j/a;->b:Ljava/lang/String;

    .line 19
    :goto_0
    iget-object v2, v0, Lc/d/b/a/g/t;->a:Ljava/lang/Object;

    monitor-enter v2

    :try_start_3
    iget-boolean v3, v0, Lc/d/b/a/g/t;->c:Z

    if-eqz v3, :cond_3

    monitor-exit v2

    goto :goto_1

    :cond_3
    const/4 v3, 0x1

    iput-boolean v3, v0, Lc/d/b/a/g/t;->c:Z

    iput-object v1, v0, Lc/d/b/a/g/t;->e:Ljava/lang/Object;

    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    iget-object v1, v0, Lc/d/b/a/g/t;->b:Lc/d/b/a/g/q;

    invoke-virtual {v1, v0}, Lc/d/b/a/g/q;->a(Lc/d/b/a/g/f;)V

    :goto_1
    return-object v0

    :catchall_0
    move-exception v0

    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw v0

    :catchall_1
    move-exception v0

    if-eqz v2, :cond_4

    .line 20
    :try_start_5
    invoke-virtual {v2}, Lc/d/d/k/a;->b()V

    :cond_4
    throw v0

    :catchall_2
    move-exception v0

    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    throw v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/d/k/c;->a:Lc/d/d/c;

    .line 1
    invoke-virtual {v0}, Lc/d/d/c;->a()V

    iget-object v0, v0, Lc/d/d/c;->c:Lc/d/d/e;

    .line 2
    iget-object v0, v0, Lc/d/d/e;->g:Ljava/lang/String;

    return-object v0
.end method

.method public final g(Lc/d/d/k/j/d;)Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lc/d/d/k/c;->a:Lc/d/d/c;

    .line 1
    invoke-virtual {v0}, Lc/d/d/c;->a()V

    iget-object v0, v0, Lc/d/d/c;->b:Ljava/lang/String;

    const-string v1, "CHIME_ANDROID_SDK"

    .line 2
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/d/k/c;->a:Lc/d/d/c;

    invoke-virtual {v0}, Lc/d/d/c;->f()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 3
    :cond_0
    check-cast p1, Lc/d/d/k/j/a;

    .line 4
    iget-object p1, p1, Lc/d/d/k/j/a;->c:Lc/d/d/k/j/c$a;

    .line 5
    sget-object v0, Lc/d/d/k/j/c$a;->b:Lc/d/d/k/j/c$a;

    if-ne p1, v0, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_3

    .line 6
    :cond_2
    iget-object p1, p0, Lc/d/d/k/c;->f:Lc/d/d/k/g;

    invoke-virtual {p1}, Lc/d/d/k/g;->a()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_3
    iget-object p1, p0, Lc/d/d/k/c;->e:Lc/d/d/k/j/b;

    .line 7
    iget-object v0, p1, Lc/d/d/k/j/b;->a:Landroid/content/SharedPreferences;

    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p1, Lc/d/d/k/j/b;->a:Landroid/content/SharedPreferences;

    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v2, p1, Lc/d/d/k/j/b;->a:Landroid/content/SharedPreferences;

    const-string v3, "|S|id"

    const/4 v4, 0x0

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v2, :cond_4

    goto :goto_1

    .line 9
    :cond_4
    :try_start_2
    invoke-virtual {p1}, Lc/d/d/k/j/b;->a()Ljava/lang/String;

    move-result-object v2

    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 10
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_5

    iget-object p1, p0, Lc/d/d/k/c;->f:Lc/d/d/k/g;

    invoke-virtual {p1}, Lc/d/d/k/g;->a()Ljava/lang/String;

    move-result-object v2

    :cond_5
    return-object v2

    :catchall_0
    move-exception p1

    .line 11
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw p1

    :catchall_1
    move-exception p1

    .line 12
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw p1
.end method

.method public final h(Lc/d/d/k/j/d;)Lc/d/d/k/j/d;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    check-cast v0, Lc/d/d/k/j/a;

    .line 1
    iget-object v2, v0, Lc/d/d/k/j/a;->b:Ljava/lang/String;

    .line 2
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xb

    if-ne v2, v5, :cond_3

    iget-object v2, v1, Lc/d/d/k/c;->e:Lc/d/d/k/j/b;

    .line 3
    iget-object v5, v2, Lc/d/d/k/j/b;->a:Landroid/content/SharedPreferences;

    monitor-enter v5

    :try_start_0
    sget-object v6, Lc/d/d/k/j/b;->c:[Ljava/lang/String;

    array-length v7, v6

    move v8, v3

    :goto_0
    if-ge v8, v7, :cond_1

    aget-object v9, v6, v8

    iget-object v10, v2, Lc/d/d/k/j/b;->b:Ljava/lang/String;

    .line 4
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "|T|"

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "|"

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 5
    iget-object v10, v2, Lc/d/d/k/j/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v10, v9, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_2

    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_2

    const-string v2, "{"

    invoke-virtual {v9, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_0

    .line 6
    :try_start_1
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v6, "token"

    invoke-virtual {v2, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :cond_0
    move-object v4, v9

    .line 7
    :catch_0
    :cond_1
    :goto_1
    :try_start_2
    monitor-exit v5

    goto :goto_2

    :cond_2
    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    .line 8
    :cond_3
    :goto_2
    iget-object v2, v1, Lc/d/d/k/c;->b:Lc/d/d/k/k/c;

    invoke-virtual/range {p0 .. p0}, Lc/d/d/k/c;->b()Ljava/lang/String;

    move-result-object v5

    .line 9
    iget-object v0, v0, Lc/d/d/k/j/a;->b:Ljava/lang/String;

    .line 10
    invoke-virtual/range {p0 .. p0}, Lc/d/d/k/c;->f()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {p0 .. p0}, Lc/d/d/k/c;->c()Ljava/lang/String;

    move-result-object v7

    .line 11
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v8, 0x1

    new-array v9, v8, [Ljava/lang/Object;

    aput-object v6, v9, v3

    const-string v10, "projects/%s/installations"

    invoke-static {v10, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    new-instance v10, Ljava/net/URL;

    const/4 v11, 0x3

    new-array v11, v11, [Ljava/lang/Object;

    const-string v12, "firebaseinstallations.googleapis.com"

    aput-object v12, v11, v3

    const-string v12, "v1"

    aput-object v12, v11, v8

    const/4 v12, 0x2

    aput-object v9, v11, v12

    const-string v9, "https://%s/%s/%s"

    invoke-static {v9, v11}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v10, v9}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    :goto_3
    if-gt v3, v8, :cond_a

    invoke-virtual {v2, v10, v5}, Lc/d/d/k/k/c;->b(Ljava/net/URL;Ljava/lang/String;)Ljava/net/HttpURLConnection;

    move-result-object v9

    :try_start_3
    const-string v11, "POST"

    invoke-virtual {v9, v11}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    invoke-virtual {v9, v8}, Ljava/net/HttpURLConnection;->setDoOutput(Z)V

    if-eqz v4, :cond_4

    const-string v11, "x-goog-fis-android-iid-migration-auth"

    invoke-virtual {v9, v11, v4}, Ljava/net/HttpURLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    invoke-virtual {v2, v9, v0, v7}, Lc/d/d/k/k/c;->f(Ljava/net/HttpURLConnection;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v11

    const/16 v12, 0xc8

    if-ne v11, v12, :cond_5

    invoke-virtual {v2, v9}, Lc/d/d/k/k/c;->d(Ljava/net/HttpURLConnection;)Lc/d/d/k/k/d;

    move-result-object v0

    goto :goto_4

    :cond_5
    invoke-static {v9, v7, v5, v6}, Lc/d/d/k/k/c;->a(Ljava/net/HttpURLConnection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/16 v12, 0x1ad

    if-eq v11, v12, :cond_9

    const/16 v12, 0x1f4

    if-lt v11, v12, :cond_6

    const/16 v12, 0x258

    if-ge v11, v12, :cond_6

    goto :goto_5

    :cond_6
    const-string v0, "Firebase-Installations"

    const-string v2, "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase."

    .line 12
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v14, 0x0

    const/4 v13, 0x0

    const/4 v12, 0x0

    const/4 v11, 0x0

    .line 13
    sget-object v15, Lc/d/d/k/k/d$a;->c:Lc/d/d/k/k/d$a;

    .line 14
    new-instance v0, Lc/d/d/k/k/a;

    const/16 v16, 0x0

    move-object v10, v0

    invoke-direct/range {v10 .. v16}, Lc/d/d/k/k/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc/d/d/k/k/e;Lc/d/d/k/k/d$a;Lc/d/d/k/k/a$a;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 15
    :goto_4
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 16
    check-cast v0, Lc/d/d/k/k/a;

    .line 17
    iget-object v2, v0, Lc/d/d/k/k/a;->e:Lc/d/d/k/k/d$a;

    .line 18
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-eqz v2, :cond_8

    if-ne v2, v8, :cond_7

    const-string v0, "BAD CONFIG"

    .line 19
    invoke-virtual/range {p1 .. p1}, Lc/d/d/k/j/d;->i()Lc/d/d/k/j/d$a;

    move-result-object v2

    check-cast v2, Lc/d/d/k/j/a$b;

    .line 20
    iput-object v0, v2, Lc/d/d/k/j/a$b;->g:Ljava/lang/String;

    .line 21
    sget-object v0, Lc/d/d/k/j/c$a;->f:Lc/d/d/k/j/c$a;

    invoke-virtual {v2, v0}, Lc/d/d/k/j/a$b;->b(Lc/d/d/k/j/c$a;)Lc/d/d/k/j/d$a;

    invoke-virtual {v2}, Lc/d/d/k/j/a$b;->a()Lc/d/d/k/j/d;

    move-result-object v0

    return-object v0

    .line 22
    :cond_7
    new-instance v0, Ljava/io/IOException;

    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    throw v0

    .line 23
    :cond_8
    iget-object v2, v0, Lc/d/d/k/k/a;->b:Ljava/lang/String;

    .line 24
    iget-object v3, v0, Lc/d/d/k/k/a;->c:Ljava/lang/String;

    .line 25
    iget-object v4, v1, Lc/d/d/k/c;->d:Lc/d/d/k/i;

    invoke-virtual {v4}, Lc/d/d/k/i;->a()J

    move-result-wide v4

    .line 26
    iget-object v6, v0, Lc/d/d/k/k/a;->d:Lc/d/d/k/k/e;

    .line 27
    invoke-virtual {v6}, Lc/d/d/k/k/e;->c()Ljava/lang/String;

    move-result-object v6

    .line 28
    iget-object v0, v0, Lc/d/d/k/k/a;->d:Lc/d/d/k/k/e;

    .line 29
    invoke-virtual {v0}, Lc/d/d/k/k/e;->d()J

    move-result-wide v7

    .line 30
    invoke-virtual/range {p1 .. p1}, Lc/d/d/k/j/d;->i()Lc/d/d/k/j/d$a;

    move-result-object v0

    check-cast v0, Lc/d/d/k/j/a$b;

    .line 31
    iput-object v2, v0, Lc/d/d/k/j/a$b;->a:Ljava/lang/String;

    .line 32
    sget-object v2, Lc/d/d/k/j/c$a;->e:Lc/d/d/k/j/c$a;

    invoke-virtual {v0, v2}, Lc/d/d/k/j/a$b;->b(Lc/d/d/k/j/c$a;)Lc/d/d/k/j/d$a;

    .line 33
    iput-object v6, v0, Lc/d/d/k/j/a$b;->c:Ljava/lang/String;

    .line 34
    iput-object v3, v0, Lc/d/d/k/j/a$b;->d:Ljava/lang/String;

    .line 35
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v0, Lc/d/d/k/j/a$b;->e:Ljava/lang/Long;

    .line 36
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v0, Lc/d/d/k/j/a$b;->f:Ljava/lang/Long;

    .line 37
    invoke-virtual {v0}, Lc/d/d/k/j/a$b;->a()Lc/d/d/k/j/d;

    move-result-object v0

    return-object v0

    :cond_9
    :goto_5
    add-int/lit8 v3, v3, 0x1

    .line 38
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->disconnect()V

    goto/16 :goto_3

    :catchall_1
    move-exception v0

    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->disconnect()V

    throw v0

    :cond_a
    new-instance v0, Ljava/io/IOException;

    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    throw v0
.end method

.method public final i(Lc/d/d/k/j/d;Ljava/lang/Exception;)V
    .locals 3

    iget-object v0, p0, Lc/d/d/k/c;->g:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/d/k/c;->j:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/d/k/h;

    invoke-interface {v2, p1, p2}, Lc/d/d/k/h;->a(Lc/d/d/k/j/d;Ljava/lang/Exception;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
