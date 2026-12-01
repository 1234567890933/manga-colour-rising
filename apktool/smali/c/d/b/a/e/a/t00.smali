.class public final Lc/d/b/a/e/a/t00;
.super Lc/d/b/a/e/a/f92;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ty;


# instance fields
.field public final i:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lc/d/b/a/e/a/f92;-><init>()V

    const-string v0, "moov"

    iput-object v0, p0, Lc/d/b/a/e/a/t00;->i:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/t00;->i:Ljava/lang/String;

    return-object v0
.end method

.method public final c(Lc/d/b/a/e/a/aq;Ljava/nio/ByteBuffer;JLc/d/b/a/e/a/zv;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lc/d/b/a/e/a/aq;->c()J

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->remaining()I

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->remaining()I

    iput-object p1, p0, Lc/d/b/a/e/a/f92;->c:Lc/d/b/a/e/a/aq;

    invoke-virtual {p1}, Lc/d/b/a/e/a/aq;->c()J

    move-result-wide v0

    iput-wide v0, p0, Lc/d/b/a/e/a/f92;->e:J

    invoke-virtual {p1}, Lc/d/b/a/e/a/aq;->c()J

    move-result-wide v0

    add-long/2addr v0, p3

    invoke-virtual {p1, v0, v1}, Lc/d/b/a/e/a/aq;->d(J)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/aq;->c()J

    move-result-wide p1

    iput-wide p1, p0, Lc/d/b/a/e/a/f92;->f:J

    iput-object p5, p0, Lc/d/b/a/e/a/f92;->b:Lc/d/b/a/e/a/zv;

    return-void
.end method

.method public final d(Lc/d/b/a/e/a/uz;)V
    .locals 0

    return-void
.end method
