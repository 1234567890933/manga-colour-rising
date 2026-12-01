.class public final Lc/d/b/a/b/u;
.super Lc/d/b/a/b/t;
.source ""


# instance fields
.field public final d:[B


# direct methods
.method public constructor <init>([B)V
    .locals 2

    const/4 v0, 0x0

    const/16 v1, 0x19

    invoke-static {p1, v0, v1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v0

    invoke-direct {p0, v0}, Lc/d/b/a/b/t;-><init>([B)V

    iput-object p1, p0, Lc/d/b/a/b/u;->d:[B

    return-void
.end method


# virtual methods
.method public final h0()[B
    .locals 1

    iget-object v0, p0, Lc/d/b/a/b/u;->d:[B

    return-object v0
.end method
