.class public abstract Lc/d/b/a/e/a/d92;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ty;


# static fields
.field public static final i:Lc/d/b/a/e/a/k92;


# instance fields
.field public final b:Ljava/lang/String;

.field public c:Z

.field public d:Z

.field public e:Ljava/nio/ByteBuffer;

.field public f:J

.field public g:J

.field public h:Lc/d/b/a/e/a/aq;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-class v0, Lc/d/b/a/e/a/d92;

    invoke-static {v0}, Lc/d/b/a/e/a/k92;->b(Ljava/lang/Class;)Lc/d/b/a/e/a/k92;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/d92;->i:Lc/d/b/a/e/a/k92;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lc/d/b/a/e/a/d92;->g:J

    iput-object p1, p0, Lc/d/b/a/e/a/d92;->b:Ljava/lang/String;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/d/b/a/e/a/d92;->d:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/d92;->c:Z

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/d92;->b:Ljava/lang/String;

    return-object v0
.end method

.method public final declared-synchronized b()V
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/d92;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_1

    :try_start_1
    sget-object v0, Lc/d/b/a/e/a/d92;->i:Lc/d/b/a/e/a/k92;

    const-string v1, "mem mapping "

    iget-object v2, p0, Lc/d/b/a/e/a/d92;->b:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/lang/String;

    invoke-direct {v2, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object v1, v2

    :goto_0
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/k92;->a(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/d92;->h:Lc/d/b/a/e/a/aq;

    iget-wide v1, p0, Lc/d/b/a/e/a/d92;->f:J

    iget-wide v3, p0, Lc/d/b/a/e/a/d92;->g:J

    invoke-virtual {v0, v1, v2, v3, v4}, Lc/d/b/a/e/a/aq;->f(JJ)Ljava/nio/ByteBuffer;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/d92;->e:Ljava/nio/ByteBuffer;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v0, 0x1

    :try_start_2
    iput-boolean v0, p0, Lc/d/b/a/e/a/d92;->d:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :catch_0
    move-exception v0

    :try_start_3
    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final c(Lc/d/b/a/e/a/aq;Ljava/nio/ByteBuffer;JLc/d/b/a/e/a/zv;)V
    .locals 2

    invoke-virtual {p1}, Lc/d/b/a/e/a/aq;->c()J

    move-result-wide v0

    iput-wide v0, p0, Lc/d/b/a/e/a/d92;->f:J

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->remaining()I

    iput-wide p3, p0, Lc/d/b/a/e/a/d92;->g:J

    iput-object p1, p0, Lc/d/b/a/e/a/d92;->h:Lc/d/b/a/e/a/aq;

    invoke-virtual {p1}, Lc/d/b/a/e/a/aq;->c()J

    move-result-wide v0

    add-long/2addr v0, p3

    invoke-virtual {p1, v0, v1}, Lc/d/b/a/e/a/aq;->d(J)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/a/d92;->d:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/d92;->c:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/d92;->f()V

    return-void
.end method

.method public final d(Lc/d/b/a/e/a/uz;)V
    .locals 0

    return-void
.end method

.method public abstract e(Ljava/nio/ByteBuffer;)V
.end method

.method public final declared-synchronized f()V
    .locals 4

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/d92;->b()V

    sget-object v0, Lc/d/b/a/e/a/d92;->i:Lc/d/b/a/e/a/k92;

    iget-object v1, p0, Lc/d/b/a/e/a/d92;->b:Ljava/lang/String;

    const-string v2, "parsing details of "

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/k92;->a(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/d92;->e:Ljava/nio/ByteBuffer;

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    iput-boolean v1, p0, Lc/d/b/a/e/a/d92;->c:Z

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/d92;->e(Ljava/nio/ByteBuffer;)V

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v1

    if-lez v1, :cond_1

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/d92;->e:Ljava/nio/ByteBuffer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
