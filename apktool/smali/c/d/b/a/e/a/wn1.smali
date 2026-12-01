.class public final synthetic Lc/d/b/a/e/a/wn1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/co1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/co1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/wn1;->a:Lc/d/b/a/e/a/co1;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/wn1;->a:Lc/d/b/a/e/a/co1;

    .line 1
    iget-object v2, v0, Lc/d/b/a/e/a/co1;->a:Landroid/content/Context;

    invoke-static {}, Lc/d/b/a/e/a/w01;->r0()Lc/d/b/a/e/a/xl0;

    move-result-object v0

    new-instance v7, Lc/d/b/a/a/u/a;

    const-wide/16 v3, 0x7530

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v1, v7

    .line 2
    invoke-direct/range {v1 .. v6}, Lc/d/b/a/a/u/a;-><init>(Landroid/content/Context;JZZ)V

    const/4 v1, 0x1

    .line 3
    invoke-virtual {v7, v1}, Lc/d/b/a/a/u/a;->h(Z)V

    .line 4
    invoke-virtual {v7}, Lc/d/b/a/a/u/a;->c()Lc/d/b/a/a/u/a$a;

    move-result-object v1

    .line 5
    iget-object v2, v1, Lc/d/b/a/a/u/a$a;->a:Ljava/lang/String;

    if-eqz v2, :cond_0

    const-string v3, "^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$"

    .line 6
    invoke-virtual {v2, v3}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-static {v2}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    move-result-object v2

    const/16 v3, 0x10

    new-array v3, v3, [B

    invoke-static {v3}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v4

    invoke-virtual {v2}, Ljava/util/UUID;->getMostSignificantBits()J

    move-result-wide v5

    invoke-virtual {v4, v5, v6}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    invoke-virtual {v2}, Ljava/util/UUID;->getLeastSignificantBits()J

    move-result-wide v5

    invoke-virtual {v4, v5, v6}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    const/16 v2, 0xb

    invoke-static {v3, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object v2

    :cond_0
    if-eqz v2, :cond_3

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/xl0;->m(Ljava/lang/String;)Lc/d/b/a/e/a/xl0;

    .line 7
    iget-boolean v1, v1, Lc/d/b/a/a/u/a$a;->b:Z

    .line 8
    iget-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v2, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/w01;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/w01;->i0(Lc/d/b/a/e/a/w01;Z)V

    .line 9
    sget-object v1, Lc/d/b/a/e/a/vr0;->h:Lc/d/b/a/e/a/vr0;

    .line 10
    iget-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_2

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v2, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/w01;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/w01;->h0(Lc/d/b/a/e/a/w01;Lc/d/b/a/e/a/vr0;)V

    .line 11
    :cond_3
    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/w01;

    return-object v0
.end method
