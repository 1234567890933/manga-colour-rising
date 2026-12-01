.class public final Lc/d/b/a/e/a/fc2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# instance fields
.field public final h:Lc/d/b/a/e/a/kb2;

.field public i:J


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;ILc/d/b/a/e/a/kb2;)V
    .locals 7

    const-string v2, "X8RYSukUkiBBA37qo0y73zQXgnKdpbx8hnbQrO584FUp1d/0eyzlUR7R2ZVJY2yw"

    const-string v3, "FOxGvlJRk5yfyuD6ZKFJF4/qY6F6C/jDGa7kLWOWJOI="

    const/16 v6, 0x35

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    move v5, p3

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/lc2;-><init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xl0;II)V

    iput-object p4, p0, Lc/d/b/a/e/a/fc2;->h:Lc/d/b/a/e/a/kb2;

    if-eqz p4, :cond_0

    invoke-virtual {p4}, Lc/d/b/a/e/a/kb2;->c()J

    move-result-wide p1

    iput-wide p1, p0, Lc/d/b/a/e/a/fc2;->i:J

    :cond_0
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/fc2;->h:Lc/d/b/a/e/a/kb2;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    iget-wide v3, p0, Lc/d/b/a/e/a/fc2;->i:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    const/4 v4, 0x0

    aput-object v3, v2, v4

    const/4 v3, 0x0

    invoke-virtual {v1, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    .line 1
    iget-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v0, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/w01;

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/w01;->R(Lc/d/b/a/e/a/w01;J)V

    :cond_1
    return-void
.end method
