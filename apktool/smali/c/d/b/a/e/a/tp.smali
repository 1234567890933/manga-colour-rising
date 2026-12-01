.class public final synthetic Lc/d/b/a/e/a/tp;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ij2;


# instance fields
.field public final a:Lc/d/b/a/e/a/ij2;

.field public final b:[B


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ij2;[B)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/tp;->a:Lc/d/b/a/e/a/ij2;

    iput-object p2, p0, Lc/d/b/a/e/a/tp;->b:[B

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/jj2;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/tp;->a:Lc/d/b/a/e/a/ij2;

    iget-object v1, p0, Lc/d/b/a/e/a/tp;->b:[B

    invoke-interface {v0}, Lc/d/b/a/e/a/ij2;->zza()Lc/d/b/a/e/a/jj2;

    move-result-object v0

    new-instance v2, Lc/d/b/a/e/a/hj2;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/hj2;-><init>([B)V

    new-instance v3, Lc/d/b/a/e/a/zp;

    array-length v1, v1

    invoke-direct {v3, v2, v1, v0}, Lc/d/b/a/e/a/zp;-><init>(Lc/d/b/a/e/a/jj2;ILc/d/b/a/e/a/jj2;)V

    return-object v3
.end method
